package ir.shariaty.koleposhti;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import ir.shariaty.koleposhti.model.Trip;

public class AddTripActivity extends AppCompatActivity {

    private EditText etOrigin, etDestination, etStart, etEnd, etPeople;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        etOrigin = findViewById(R.id.etOrigin);
        etDestination = findViewById(R.id.etDestination);
        etStart = findViewById(R.id.etStartDate);
        etEnd = findViewById(R.id.etEndDate);
        etPeople = findViewById(R.id.etPeople);
        btnSave = findViewById(R.id.btnSaveTrip);

        // اگر در حالت ویرایش باشیم، داده‌های قبلی رو پر کن
        if (getIntent() != null && getIntent().hasExtra("destination")) {
            etOrigin.setText(getIntent().getStringExtra("origin"));
            etDestination.setText(getIntent().getStringExtra("destination"));
            etStart.setText(getIntent().getStringExtra("start"));
            etEnd.setText(getIntent().getStringExtra("end"));
            etPeople.setText(String.valueOf(getIntent().getIntExtra("people", 1)));
        }

        btnSave.setOnClickListener(v -> {
            Trip trip = new Trip(
                    etOrigin.getText().toString(),
                    etDestination.getText().toString(),
                    etStart.getText().toString(),
                    etEnd.getText().toString(),
                    Integer.parseInt(etPeople.getText().toString())
            );

            // برگردوندن نتیجه به TripsFragment
            Intent resultIntent = new Intent();
            resultIntent.putExtra("trip", trip);
            setResult(RESULT_OK, resultIntent);

            Toast.makeText(this,
                    "سفر اضافه شد: " + trip.getOrigin() + " → " + trip.getDestination(),
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}
