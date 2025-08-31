package ir.shariaty.koleposhti;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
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

        btnSave.setOnClickListener(v -> {
            String noteText = etNote.getText().toString().trim();
            if (!noteText.isEmpty()) {
                // فعلاً فقط پیام می‌ده
                Toast.makeText(this, "یادداشت ذخیره شد", Toast.LENGTH_SHORT).show();
                finish(); // برمی‌گرده به صفحه Journal
            } else {
                Toast.makeText(this, "متن یادداشت خالی است", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
