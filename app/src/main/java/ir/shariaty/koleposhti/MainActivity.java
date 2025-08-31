package ir.shariaty.koleposhti;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import ir.shariaty.koleposhti.fragments.TripsFragment;
import ir.shariaty.koleposhti.fragments.ChecklistFragment;
import ir.shariaty.koleposhti.fragments.JournalFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // وقتی اپ باز میشه، HomeFragment نمایش داده بشه
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new HomeFragment())
                .commit();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            if (item.getItemId() == R.id.nav_trips) {
                selected = new TripsFragment();
            } else if (item.getItemId() == R.id.nav_checklist) {
                selected = new ChecklistFragment();
            } else if (item.getItemId() == R.id.nav_journal) {
                selected = new JournalFragment();
            }

            if (selected != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, selected)
                        .commit();
            }
            return true;
        });
    }
}
