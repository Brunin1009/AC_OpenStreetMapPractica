package com.example.openstreetmappractica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.LocationViewHolder> {

    private List<LocationData> locations;
    private List<LocationData> filteredLocations;
    private OnLocationActionListener listener;

    public interface OnLocationActionListener {
        void onShowOnMap(LocationData location);
        void onDeleteLocation(LocationData location);
    }

    public LocationAdapter(OnLocationActionListener listener) {
        this.listener = listener;
        this.locations = new ArrayList<>();
        this.filteredLocations = new ArrayList<>();
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_location, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        LocationData location = filteredLocations.get(position);
        holder.bind(location);
    }

    @Override
    public int getItemCount() {
        return filteredLocations.size();
    }

    public void addLocation(LocationData location) {
        locations.add(location);
        filteredLocations.add(location);
        notifyItemInserted(filteredLocations.size() - 1);
    }

    public void removeLocation(LocationData location) {
        int index = filteredLocations.indexOf(location);
        if (index != -1) {
            filteredLocations.remove(index);
            locations.remove(location);
            notifyItemRemoved(index);
        }
    }

    public void filterLocations(String query) {
        filteredLocations.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredLocations.addAll(locations);
        } else {
            String lowerQuery = query.toLowerCase();
            for (LocationData location : locations) {
                if (location.getName().toLowerCase().contains(lowerQuery)) {
                    filteredLocations.add(location);
                }
            }
        }
        notifyDataSetChanged();
    }

    public List<LocationData> getAllLocations() {
        return new ArrayList<>(locations);
    }

    class LocationViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewLocationName;
        private TextView textViewLocationCoordinates;
        private TextView textViewLocationDate;
        private MaterialButton buttonShowOnMap;
        private MaterialButton buttonDelete;

        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewLocationName = itemView.findViewById(R.id.textViewLocationName);
            textViewLocationCoordinates = itemView.findViewById(R.id.textViewLocationCoordinates);
            textViewLocationDate = itemView.findViewById(R.id.textViewLocationDate);
            buttonShowOnMap = itemView.findViewById(R.id.buttonShowOnMap);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);

            buttonShowOnMap.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onShowOnMap(filteredLocations.get(position));
                }
            });

            buttonDelete.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onDeleteLocation(filteredLocations.get(position));
                }
            });
        }

        public void bind(LocationData location) {
            textViewLocationName.setText(location.getName());
            textViewLocationCoordinates.setText(String.format(Locale.getDefault(),
                "Lat: %.6f, Lng: %.6f", 
                location.getLocation().getLatitude(), 
                location.getLocation().getLongitude()));
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            textViewLocationDate.setText("Registrado: " + sdf.format(new Date(location.getTimestamp())));
        }
    }
}
