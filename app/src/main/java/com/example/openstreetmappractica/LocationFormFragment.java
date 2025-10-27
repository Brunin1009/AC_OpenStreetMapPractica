package com.example.openstreetmappractica;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

import org.osmdroid.util.GeoPoint;

public class LocationFormFragment extends Fragment {

    private TextInputEditText editTextLocationName;
    private TextView textViewCoordinates;
    private Button buttonRegisterLocation;
    private OnLocationRegisteredListener listener;
    private GeoPoint selectedLocation;

    public interface OnLocationRegisteredListener {
        void onLocationRegistered(String name, GeoPoint location);
    }

    public void setOnLocationRegisteredListener(OnLocationRegisteredListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_location_form, container, false);
        
        editTextLocationName = view.findViewById(R.id.editTextLocationName);
        textViewCoordinates = view.findViewById(R.id.textViewCoordinates);
        buttonRegisterLocation = view.findViewById(R.id.buttonRegisterLocation);

        buttonRegisterLocation.setOnClickListener(v -> registerLocation());

        return view;
    }

    public void updateSelectedLocation(GeoPoint location) {
        this.selectedLocation = location;
        if (location != null) {
            textViewCoordinates.setText(String.format("Coordenadas: %.6f, %.6f", 
                location.getLatitude(), location.getLongitude()));
            buttonRegisterLocation.setEnabled(true);
        } else {
            textViewCoordinates.setText("Coordenadas: No seleccionada");
            buttonRegisterLocation.setEnabled(false);
        }
    }

    private void registerLocation() {
        String locationName = editTextLocationName.getText().toString().trim();
        
        if (locationName.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingresa un nombre para la ubicación", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedLocation == null) {
            Toast.makeText(getContext(), "Por favor selecciona una ubicación en el mapa", Toast.LENGTH_SHORT).show();
            return;
        }

        if (listener != null) {
            listener.onLocationRegistered(locationName, selectedLocation);
        }

        // Limpiar formulario
        editTextLocationName.setText("");
        selectedLocation = null;
        textViewCoordinates.setText("Coordenadas: No seleccionada");
        buttonRegisterLocation.setEnabled(false);
        
        Toast.makeText(getContext(), "Ubicación registrada: " + locationName, Toast.LENGTH_SHORT).show();
    }
}
