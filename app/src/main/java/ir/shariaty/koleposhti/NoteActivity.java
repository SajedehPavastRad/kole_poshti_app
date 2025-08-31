package ir.shariaty.koleposhti;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class NoteActivity extends AppCompatActivity {

    private EditText etNote;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        etNote = findViewById(R.id.etNote);
        btnSave = findViewById(R.id.btnSave);

        // اگر ویرایش است، متن قبلی را نمایش بده
        String existingText = getIntent().getStringExtra("noteText");
        if (existingText != null) {
            etNote.setText(existingText);
        }

        btnSave.setOnClickListener(v -> {
            String noteText = etNote.getText().toString().trim();
            if (!noteText.isEmpty()) {
                String jalaliDateTime = getJalaliDateTimeNow(); // تاریخ ثابت

                Intent intent = new Intent();
                intent.putExtra("noteText", noteText);
                intent.putExtra("noteDate", jalaliDateTime);
                intent.putExtra("position", getIntent().getIntExtra("position", -1));
                setResult(RESULT_OK, intent);
                finish();
            } else {
                etNote.setError("متن یادداشت را وارد کنید");
            }
        });
    }

    // --- تاریخ ثابت ---
    private String getJalaliDateTimeNow() {
        return "یکشنبه، ۹ شهریور ۱۴۰۴";
    }
}
