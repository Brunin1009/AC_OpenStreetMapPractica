package com.example.openstreetmappractica;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

import org.osmdroid.util.GeoPoint;

public class MainActivity extends AppCompatActivity implements 
        LocationFormFragment.OnLocationRegisteredListener,
        MapFragment.OnLocationSelectedListener,
        LocationsListFragment.OnLocationActionListener,
        LocationSearchFragment.OnLocationSearchListener {

    private LocationFormFragment locationFormFragment;
    private MapFragment mapFragment;
    private LocationsListFragment locationsListFragment;
    private LocationSearchFragment locationSearchFragment;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Solicitar permisos de ubicación
        requestLocationPermissions();

        // Crear e inicializar fragments
        initializeFragments();
    }

    private void requestLocationPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                               Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permisos de ubicación concedidos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Los permisos de ubicación son necesarios para usar el mapa", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void initializeFragments() {
        // Crear fragments
        locationFormFragment = new LocationFormFragment();
        mapFragment = new MapFragment();
        locationsListFragment = new LocationsListFragment();
        locationSearchFragment = new LocationSearchFragment();

        // Configurar listeners
        locationFormFragment.setOnLocationRegisteredListener(this);
        mapFragment.setOnLocationSelectedListener(this);
        locationsListFragment.setOnLocationActionListener(this);
        locationSearchFragment.setOnLocationSearchListener(this);

        // Agregar fragments al layout
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragmentLocationForm, locationFormFragment);
        transaction.replace(R.id.fragmentLocationSearch, locationSearchFragment);
        transaction.replace(R.id.fragmentLocationsList, locationsListFragment);
        transaction.replace(R.id.fragmentMap, mapFragment);
        transaction.commit();
    }

    @Override
    public void onLocationRegistered(String name, GeoPoint location) {
        // Crear objeto LocationData
        LocationData locationData = new LocationData(name, location);
        
        // Agregar al mapa
        if (mapFragment != null) {
            mapFragment.addRegisteredLocation(name, location);
        }
        
        // Agregar a la lista
        if (locationsListFragment != null) {
            locationsListFragment.addLocation(locationData);
        }
    }

    @Override
    public void onLocationSelected(GeoPoint location) {
        // Cuando se selecciona una ubicación en el mapa, actualizar el formulario
        if (locationFormFragment != null) {
            locationFormFragment.updateSelectedLocation(location);
        }
    }

    @Override
    public void onShowLocationOnMap(LocationData location) {
        // Mostrar ubicación en el mapa
        if (mapFragment != null) {
            mapFragment.showLocationOnMap(location);
        }
    }

    @Override
    public void onDeleteLocation(LocationData location) {
        // Eliminar ubicación del mapa
        if (mapFragment != null) {
            mapFragment.removeLocationFromMap(location);
        }
        
        // Eliminar de la lista
        if (locationsListFragment != null) {
            locationsListFragment.removeLocation(location);
        }
        
        Toast.makeText(this, "Ubicación eliminada: " + location.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onShowLocationOnMap(SearchLocation searchLocation) {
        // Mostrar ubicación buscada en el mapa
        if (mapFragment != null) {
            mapFragment.showLocationOnMap(convertSearchLocationToLocationData(searchLocation));
        }
    }

    @Override
    public void onRegisterLocation(SearchLocation searchLocation) {
        // Registrar ubicación buscada
        LocationData locationData = convertSearchLocationToLocationData(searchLocation);
        
        // Agregar al mapa
        if (mapFragment != null) {
            mapFragment.addRegisteredLocation(searchLocation.getName(), searchLocation.getLocation());
        }
        
        // Agregar a la lista
        if (locationsListFragment != null) {
            locationsListFragment.addLocation(locationData);
        }
        
        Toast.makeText(this, "Ubicación registrada: " + searchLocation.getName(), Toast.LENGTH_SHORT).show();
    }

    private LocationData convertSearchLocationToLocationData(SearchLocation searchLocation) {
        return new LocationData(searchLocation.getName(), searchLocation.getLocation());
    }
}