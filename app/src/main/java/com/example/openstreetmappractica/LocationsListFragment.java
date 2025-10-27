package com.example.openstreetmappractica;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class LocationsListFragment extends Fragment implements LocationAdapter.OnLocationActionListener {

    private RecyclerView recyclerViewLocations;
    private LinearLayout layoutEmptyState;
    private TextView textViewLocationCount;
    private TextInputEditText editTextSearch;
    private LocationAdapter locationAdapter;
    private OnLocationActionListener listener;

    public interface OnLocationActionListener {
        void onShowLocationOnMap(LocationData location);
        void onDeleteLocation(LocationData location);
    }

    public void setOnLocationActionListener(OnLocationActionListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_locations_list, container, false);
        
        recyclerViewLocations = view.findViewById(R.id.recyclerViewLocations);
        layoutEmptyState = view.findViewById(R.id.layoutEmptyState);
        textViewLocationCount = view.findViewById(R.id.textViewLocationCount);
        editTextSearch = view.findViewById(R.id.editTextSearch);

        setupRecyclerView();
        setupSearch();

        return view;
    }

    private void setupRecyclerView() {
        locationAdapter = new LocationAdapter(this);
        recyclerViewLocations.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewLocations.setAdapter(locationAdapter);
    }

    private void setupSearch() {
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                locationAdapter.filterLocations(s.toString());
                updateEmptyState();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    public void addLocation(LocationData location) {
        locationAdapter.addLocation(location);
        updateLocationCount();
        updateEmptyState();
    }

    public void removeLocation(LocationData location) {
        locationAdapter.removeLocation(location);
        updateLocationCount();
        updateEmptyState();
    }

    private void updateLocationCount() {
        int count = locationAdapter.getAllLocations().size();
        textViewLocationCount.setText(count + " ubicación" + (count != 1 ? "es" : ""));
    }

    private void updateEmptyState() {
        boolean isEmpty = locationAdapter.getItemCount() == 0;
        layoutEmptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        recyclerViewLocations.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onShowOnMap(LocationData location) {
        if (listener != null) {
            listener.onShowLocationOnMap(location);
        }
    }

    @Override
    public void onDeleteLocation(LocationData location) {
        if (listener != null) {
            listener.onDeleteLocation(location);
        }
    }

    public List<LocationData> getAllLocations() {
        return locationAdapter.getAllLocations();
    }
}
