package ir.shariaty.koleposhti;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ir.shariaty.koleposhti.model.Trip;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private final List<Trip> trips;
    private final Context context;

    public TripAdapter(Context context, List<Trip> trips) {
        this.context = context;
        this.trips = trips;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = trips.get(position);
        holder.tvDestination.setText(trip.getOrigin() + " → " + trip.getDestination());
        holder.tvDates.setText(trip.getStartDate() + " تا " + trip.getEndDate());
        holder.tvPeople.setText("نفرات: " + trip.getPeople());

        // کلیک طولانی برای ویرایش/حذف
        holder.itemView.setOnLongClickListener(v -> {
            showOptionsDialog(position);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    private void showOptionsDialog(int position) {
        CharSequence[] options = {"ویرایش", "حذف"};
        new AlertDialog.Builder(context)
                .setTitle("انتخاب کنید")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) { // ویرایش
                        editTrip(position);
                    } else if (which == 1) { // حذف
                        deleteTrip(position);
                    }
                })
                .show();
    }

    private void editTrip(int position) {
        Trip trip = trips.get(position);

        // دیالوگ ساده برای ویرایش
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_trip, null);

        EditText etOrigin = dialogView.findViewById(R.id.etOrigin);
        EditText etDestination = dialogView.findViewById(R.id.etDestination);
        EditText etStart = dialogView.findViewById(R.id.etStartDate);
        EditText etEnd = dialogView.findViewById(R.id.etEndDate);
        EditText etPeople = dialogView.findViewById(R.id.etPeople);

        // پر کردن داده‌های قبلی
        etOrigin.setText(trip.getOrigin());
        etDestination.setText(trip.getDestination());
        etStart.setText(trip.getStartDate());
        etEnd.setText(trip.getEndDate());
        etPeople.setText(String.valueOf(trip.getPeople()));

        new AlertDialog.Builder(context)
                .setTitle("ویرایش سفر")
                .setView(dialogView)
                .setPositiveButton("ذخیره", (d, w) -> {
                    trip.setOrigin(etOrigin.getText().toString());
                    trip.setDestination(etDestination.getText().toString());
                    trip.setStartDate(etStart.getText().toString());
                    trip.setEndDate(etEnd.getText().toString());
                    trip.setPeople(Integer.parseInt(etPeople.getText().toString()));

                    notifyItemChanged(position);
                    Toast.makeText(context, "سفر ویرایش شد", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("انصراف", null)
                .show();
    }

    private void deleteTrip(int position) {
        trips.remove(position);
        notifyItemRemoved(position);
        Toast.makeText(context, "سفر حذف شد", Toast.LENGTH_SHORT).show();
    }

    static class TripViewHolder extends RecyclerView.ViewHolder {
        TextView tvDestination, tvDates, tvPeople;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDestination = itemView.findViewById(R.id.tvDestination);
            tvDates = itemView.findViewById(R.id.tvDates);
            tvPeople = itemView.findViewById(R.id.tvPeople);
        }
    }
}
