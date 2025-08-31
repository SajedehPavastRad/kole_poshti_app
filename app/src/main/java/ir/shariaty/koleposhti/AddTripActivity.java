package ir.shariaty.koleposhti;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import ir.shariaty.koleposhti.model.Trip;

public class AddTripActivity extends AppCompatActivity {

    private EditText etDestination, etStart, etEnd, etPeople;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        etDestination = findViewById(R.id.etDestination);
        etStart = findViewById(R.id.etStartDate);
        etEnd = findViewById(R.id.etEndDate);
        etPeople = findViewById(R.id.etPeople);
        btnSave = findViewById(R.id.btnSaveTrip);

        btnSave.setOnClickListener(v -> {
            Trip trip = new Trip(
                    etDestination.getText().toString(),
                    etStart.getText().toString(),
                    etEnd.getText().toString(),
                    Integer.parseInt(etPeople.getText().toString())
            );
            Toast.makeText(this, "سفر اضافه شد: " + trip.getDestination(), Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
