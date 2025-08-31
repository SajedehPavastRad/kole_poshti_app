package ir.shariaty.koleposhti;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName, etCity, etRegEmail, etRegPassword;
    private Button btnCreateAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etCity = findViewById(R.id.etCity);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        btnCreateAccount.setOnClickListener(v -> {
            String firstName = etFirstName.getText().toString().trim();
            String lastName = etLastName.getText().toString().trim();
            String city = etCity.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String password = etRegPassword.getText().toString().trim();

            if (firstName.isEmpty() || lastName.isEmpty() || city.isEmpty() ||
                    email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "لطفاً همه فیلدها را پر کنید", Toast.LENGTH_SHORT).show();
            } else {
                // ذخیره اطلاعات در SharedPreferences
                SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                prefs.edit()
                        .putString("firstName", firstName)
                        .putString("lastName", lastName)
                        .putString("city", city)
                        .putString("email", email)
                        .putString("password", password)
                        .apply();

                Toast.makeText(this, "حساب با موفقیت ساخته شد 🎉", Toast.LENGTH_SHORT).show();
                finish(); // برگشت به لاگین
            }
        });
    }
}
