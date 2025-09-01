package ir.shariaty.koleposhti.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import ir.shariaty.koleposhti.AddTripActivity;
import ir.shariaty.koleposhti.R;
import ir.shariaty.koleposhti.TripAdapter;
import ir.shariaty.koleposhti.model.Trip;

public class TripsFragment extends Fragment {

    private RecyclerView recyclerView;
    private TripAdapter adapter;
    private List<Trip> tripList;
    private FloatingActionButton fabAddTrip;

    private static final int REQUEST_ADD_TRIP = 100;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_trips, container, false);

        recyclerView = view.findViewById(R.id.recyclerTrips);
        fabAddTrip = view.findViewById(R.id.fabAddTrip);

        tripList = new ArrayList<>(); // لیست اولیه
        adapter = new TripAdapter(requireContext(), tripList);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        fabAddTrip.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), AddTripActivity.class);
            startActivityForResult(intent, REQUEST_ADD_TRIP);
        });

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ADD_TRIP && resultCode == requireActivity().RESULT_OK && data != null) {
            Trip trip = (Trip) data.getSerializableExtra("trip");
            if (trip != null) {
                tripList.add(trip);
                adapter.notifyItemInserted(tripList.size() - 1);
            }
        }
    }
}
