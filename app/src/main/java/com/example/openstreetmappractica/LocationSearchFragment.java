package com.example.openstreetmappractica;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textview.MaterialTextView;

import org.osmdroid.util.GeoPoint;

import java.util.ArrayList;
import java.util.List;

public class LocationSearchFragment extends Fragment {

    private TextInputEditText editTextSearchLocation;
    private MaterialButton buttonSearchLocation;
    private Spinner spinnerSearchResults;
    private MaterialButton buttonShowOnMap;
    private MaterialButton buttonRegisterLocation;
    private MaterialCardView cardLocationInfo;
    private MaterialTextView textViewLocationName;
    private MaterialTextView textViewLocationDetails;
    private MaterialTextView textViewLocationCoordinates;

    private List<SearchLocation> searchResults;
    private SearchLocation selectedLocation;
    private OnLocationSearchListener listener;

    public interface OnLocationSearchListener {
        void onShowLocationOnMap(SearchLocation location);
        void onRegisterLocation(SearchLocation location);
    }

    public void setOnLocationSearchListener(OnLocationSearchListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_location_search, container, false);
        
        initializeViews(view);
        setupListeners();
        setupSpinner();
        
        return view;
    }

    private void initializeViews(View view) {
        editTextSearchLocation = view.findViewById(R.id.editTextSearchLocation);
        buttonSearchLocation = view.findViewById(R.id.buttonSearchLocation);
        spinnerSearchResults = view.findViewById(R.id.spinnerSearchResults);
        buttonShowOnMap = view.findViewById(R.id.buttonShowOnMap);
        buttonRegisterLocation = view.findViewById(R.id.buttonRegisterLocation);
        cardLocationInfo = view.findViewById(R.id.cardLocationInfo);
        textViewLocationName = view.findViewById(R.id.textViewLocationName);
        textViewLocationDetails = view.findViewById(R.id.textViewLocationDetails);
        textViewLocationCoordinates = view.findViewById(R.id.textViewLocationCoordinates);
        
        searchResults = new ArrayList<>();
    }

    private void setupListeners() {
        buttonSearchLocation.setOnClickListener(v -> searchLocations());
        
        buttonShowOnMap.setOnClickListener(v -> {
            if (selectedLocation != null && listener != null) {
                listener.onShowLocationOnMap(selectedLocation);
            }
        });
        
        buttonRegisterLocation.setOnClickListener(v -> {
            if (selectedLocation != null && listener != null) {
                listener.onRegisterLocation(selectedLocation);
            }
        });

        // Búsqueda automática mientras se escribe
        editTextSearchLocation.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() >= 3) {
                    searchLocations();
                } else {
                    clearResults();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupSpinner() {
        spinnerSearchResults.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0 && position <= searchResults.size()) {
                    selectedLocation = searchResults.get(position - 1);
                    showLocationInfo(selectedLocation);
                    enableActionButtons(true);
                } else {
                    selectedLocation = null;
                    hideLocationInfo();
                    enableActionButtons(false);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedLocation = null;
                hideLocationInfo();
                enableActionButtons(false);
            }
        });
    }

    private void searchLocations() {
        String query = editTextSearchLocation.getText().toString().trim();
        if (query.length() < 3) {
            Toast.makeText(getContext(), "Ingresa al menos 3 caracteres para buscar", Toast.LENGTH_SHORT).show();
            return;
        }

        // Simular búsqueda con datos de ejemplo (en una app real usarías una API como Nominatim)
        searchResults.clear();
        searchResults.addAll(getMockSearchResults(query));
        
        updateSpinner();
        
        if (searchResults.isEmpty()) {
            Toast.makeText(getContext(), "No se encontraron ubicaciones", Toast.LENGTH_SHORT).show();
        }
    }

    private List<SearchLocation> getMockSearchResults(String query) {
        List<SearchLocation> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        
        // Datos de ejemplo para diferentes ciudades del mundo
        String[][] cities = {
            {"Bogotá", "Bogotá, Colombia", "Colombia", "Cundinamarca", "4.6097", "-74.0817", "city"},
            {"Madrid", "Madrid, España", "España", "Comunidad de Madrid", "40.4168", "-3.7038", "city"},
            {"París", "París, Francia", "Francia", "Île-de-France", "48.8566", "2.3522", "city"},
            {"Londres", "Londres, Reino Unido", "Reino Unido", "Inglaterra", "51.5074", "-0.1278", "city"},
            {"Nueva York", "Nueva York, Estados Unidos", "Estados Unidos", "Nueva York", "40.7128", "-74.0060", "city"},
            {"Tokio", "Tokio, Japón", "Japón", "Tokio", "35.6762", "139.6503", "city"},
            {"Sydney", "Sydney, Australia", "Australia", "Nueva Gales del Sur", "-33.8688", "151.2093", "city"},
            {"Roma", "Roma, Italia", "Italia", "Lacio", "41.9028", "12.4964", "city"},
            {"Berlín", "Berlín, Alemania", "Alemania", "Berlín", "52.5200", "13.4050", "city"},
            {"Moscú", "Moscú, Rusia", "Rusia", "Moscú", "55.7558", "37.6176", "city"},
            {"Barcelona", "Barcelona, España", "España", "Cataluña", "41.3851", "2.1734", "city"},
            {"México DF", "Ciudad de México, México", "México", "CDMX", "19.4326", "-99.1332", "city"},
            {"Buenos Aires", "Buenos Aires, Argentina", "Argentina", "Buenos Aires", "-34.6118", "-58.3960", "city"},
            {"São Paulo", "São Paulo, Brasil", "Brasil", "São Paulo", "-23.5505", "-46.6333", "city"},
            {"Lima", "Lima, Perú", "Perú", "Lima", "-12.0464", "-77.0428", "city"},
            {"Santiago", "Santiago, Chile", "Chile", "Región Metropolitana", "-33.4489", "-70.6693", "city"},
            {"Caracas", "Caracas, Venezuela", "Venezuela", "Distrito Capital", "10.4806", "-66.9036", "city"},
            {"Quito", "Quito, Ecuador", "Ecuador", "Pichincha", "-0.1807", "-78.4678", "city"},
            {"La Paz", "La Paz, Bolivia", "Bolivia", "La Paz", "-16.5000", "-68.1500", "city"},
            {"Montevideo", "Montevideo, Uruguay", "Uruguay", "Montevideo", "-34.9011", "-56.1645", "city"}
        };

        for (String[] city : cities) {
            if (city[0].toLowerCase().contains(lowerQuery) || 
                city[1].toLowerCase().contains(lowerQuery) ||
                city[2].toLowerCase().contains(lowerQuery)) {
                
                GeoPoint location = new GeoPoint(Double.parseDouble(city[4]), Double.parseDouble(city[5]));
                SearchLocation searchLocation = new SearchLocation(
                    city[0], city[1], city[2], city[3], location, city[6]
                );
                results.add(searchLocation);
            }
        }

        return results;
    }

    private void updateSpinner() {
        List<String> spinnerItems = new ArrayList<>();
        spinnerItems.add("Selecciona una ubicación...");
        
        for (SearchLocation location : searchResults) {
            spinnerItems.add(location.getDisplayName());
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), 
            android.R.layout.simple_spinner_item, spinnerItems);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSearchResults.setAdapter(adapter);
    }

    private void showLocationInfo(SearchLocation location) {
        textViewLocationName.setText(location.getName());
        textViewLocationDetails.setText(location.getFullDescription());
        textViewLocationCoordinates.setText(String.format("Lat: %.4f, Lng: %.4f", 
            location.getLocation().getLatitude(), location.getLocation().getLongitude()));
        
        cardLocationInfo.setVisibility(View.VISIBLE);
    }

    private void hideLocationInfo() {
        cardLocationInfo.setVisibility(View.GONE);
    }

    private void enableActionButtons(boolean enabled) {
        buttonShowOnMap.setEnabled(enabled);
        buttonRegisterLocation.setEnabled(enabled);
    }

    private void clearResults() {
        searchResults.clear();
        updateSpinner();
        selectedLocation = null;
        hideLocationInfo();
        enableActionButtons(false);
    }
}
