package com.example.openstreetmappractica;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Overlay;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment implements LocationListener {

    private MapView mapView;
    private IMapController mapController;
    private OnLocationSelectedListener listener;
    private List<Marker> registeredMarkers;
    private Marker currentMarker;
    private Marker currentLocationMarker;
    private LocationManager locationManager;
    private boolean isLocationEnabled = false;
    private FloatingActionButton fabCurrentLocation;

    public interface OnLocationSelectedListener {
        void onLocationSelected(GeoPoint location);
    }

    public void setOnLocationSelectedListener(OnLocationSelectedListener listener) {
        this.listener = listener;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        registeredMarkers = new ArrayList<>();
        
        // Configurar OpenStreetMap correctamente
        Context ctx = getActivity().getApplicationContext();
        Configuration.getInstance().load(ctx, getActivity().getSharedPreferences("osmdroid", Context.MODE_PRIVATE));
        
        // Configurar el directorio de cache
        Configuration.getInstance().setUserAgentValue("OpenStreetMapPractica/1.0");
        Configuration.getInstance().setOsmdroidBasePath(ctx.getExternalFilesDir(null));
        Configuration.getInstance().setOsmdroidTileCache(ctx.getExternalFilesDir(null));
        
        // Configurar LocationManager
        locationManager = (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);
        
        mapView = view.findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(true);
        mapView.setClickable(true);
        
        fabCurrentLocation = view.findViewById(R.id.fabCurrentLocation);
        fabCurrentLocation.setOnClickListener(v -> centerOnCurrentLocation());
        
        mapController = mapView.getController();
        mapController.setZoom(15.0);
        
        // Configurar ubicación inicial
        GeoPoint startPoint = new GeoPoint(4.6097, -74.0817); // Bogotá como fallback
        mapController.setCenter(startPoint);
        
        // Intentar obtener ubicación actual
        requestLocationUpdates();

        // Configurar listener para toques en el mapa
        mapView.getOverlays().add(new Overlay() {
            @Override
            public boolean onSingleTapConfirmed(android.view.MotionEvent e, MapView mapView) {
                GeoPoint touchedPoint = (GeoPoint) mapView.getProjection().fromPixels(
                    (int) e.getX(), (int) e.getY());
                
                // Remover marcador anterior si existe
                if (currentMarker != null) {
                    mapView.getOverlays().remove(currentMarker);
                }
                
                // Crear nuevo marcador
                currentMarker = new Marker(mapView);
                currentMarker.setPosition(touchedPoint);
                currentMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                currentMarker.setTitle("Ubicación seleccionada");
                currentMarker.setSnippet("Toca aquí para registrar esta ubicación");
                
                mapView.getOverlays().add(currentMarker);
                mapView.invalidate();
                
                // Notificar al fragment padre
                if (listener != null) {
                    listener.onLocationSelected(touchedPoint);
                }
                
                return true;
            }
        });

        return view;
    }

    public void addRegisteredLocation(String name, GeoPoint location) {
        Marker marker = new Marker(mapView);
        marker.setPosition(location);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(name);
        marker.setSnippet("Ubicación registrada");
        
        // Usar un icono diferente para ubicaciones registradas
        marker.setIcon(getResources().getDrawable(android.R.drawable.ic_menu_mylocation));
        
        registeredMarkers.add(marker);
        mapView.getOverlays().add(marker);
        mapView.invalidate();
        
        Toast.makeText(getContext(), "Marcador agregado: " + name, Toast.LENGTH_SHORT).show();
    }

    public void showLocationOnMap(LocationData location) {
        // Centrar el mapa en la ubicación seleccionada
        mapController.animateTo(location.getLocation());
        mapController.setZoom(18.0);
        
        // Destacar el marcador correspondiente
        for (Marker marker : registeredMarkers) {
            if (marker.getPosition().equals(location.getLocation())) {
                marker.showInfoWindow();
                break;
            }
        }
    }

    public void removeLocationFromMap(LocationData location) {
        for (Marker marker : registeredMarkers) {
            if (marker.getPosition().equals(location.getLocation())) {
                mapView.getOverlays().remove(marker);
                registeredMarkers.remove(marker);
                mapView.invalidate();
                break;
            }
        }
    }

    private void requestLocationUpdates() {
        if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) 
                == PackageManager.PERMISSION_GRANTED) {
            
            try {
                // Intentar obtener ubicación GPS primero
                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
                    if (lastKnownLocation != null) {
                        onLocationChanged(lastKnownLocation);
                    }
                    locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 10, this);
                    isLocationEnabled = true;
                    return;
                }
                
                // Si GPS no está disponible, usar red
                if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
                    if (lastKnownLocation != null) {
                        onLocationChanged(lastKnownLocation);
                    }
                    locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 5000, 10, this);
                    isLocationEnabled = true;
                    return;
                }
            } catch (SecurityException e) {
                Toast.makeText(getContext(), "Error de permisos de ubicación", Toast.LENGTH_SHORT).show();
            }
        }
        
        Toast.makeText(getContext(), "Ubicación no disponible. Usando ubicación por defecto.", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLocationChanged(@NonNull Location location) {
        if (!isLocationEnabled) return;
        
        GeoPoint currentLocation = new GeoPoint(location.getLatitude(), location.getLongitude());
        
        // Centrar el mapa en la ubicación actual solo la primera vez
        if (currentLocationMarker == null) {
            mapController.setCenter(currentLocation);
            
            // Agregar marcador de ubicación actual
            currentLocationMarker = new Marker(mapView);
            currentLocationMarker.setPosition(currentLocation);
            currentLocationMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            currentLocationMarker.setTitle("Mi ubicación actual");
            currentLocationMarker.setSnippet("Ubicación detectada por GPS");
            currentLocationMarker.setIcon(getResources().getDrawable(android.R.drawable.ic_menu_mylocation));
            
            mapView.getOverlays().add(currentLocationMarker);
            mapView.invalidate();
            
            Toast.makeText(getContext(), "Ubicación actual detectada", Toast.LENGTH_SHORT).show();
        } else {
            // Actualizar marcador de ubicación actual
            currentLocationMarker.setPosition(currentLocation);
            mapView.invalidate();
        }
    }

    @Override
    public void onProviderEnabled(@NonNull String provider) {}

    @Override
    public void onProviderDisabled(@NonNull String provider) {}

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {}

    private void centerOnCurrentLocation() {
        if (currentLocationMarker != null) {
            mapController.animateTo(currentLocationMarker.getPosition());
            mapController.setZoom(18.0);
            Toast.makeText(getContext(), "Centrando en ubicación actual", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getContext(), "Ubicación actual no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (locationManager != null && isLocationEnabled) {
            locationManager.removeUpdates(this);
        }
        mapView.onDetach();
    }
}
