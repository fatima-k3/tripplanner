package ir.shariaty.travelplanner;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import ir.shariaty.travelplanner.EssentialsFragment;
import ir.shariaty.travelplanner.HomeFragment;
import ir.shariaty.travelplanner.ProfileFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_nav_bar);


        String destination = getIntent().getStringExtra("destination");
        if (savedInstanceState == null) {
            if ("profileFragment".equals(destination)) {
                loadFragment(new ProfileFragment(), true);
                bottomNavigationView.setSelectedItemId(R.id.nav_profile);
            } else {
                loadFragment(new HomeFragment(), true);
                bottomNavigationView.setSelectedItemId(R.id.nav_home);
            }
        }

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    loadFragment(new HomeFragment(), false);
                } else if (itemId == R.id.nav_profile) {
                    loadFragment(new ProfileFragment(), false);
                } else if (itemId == R.id.nav_essentials) {
                    loadFragment(new EssentialsFragment(), false);
                }
                return true;
            }
        });
    }

    private void loadFragment(Fragment fragment, boolean isAppInitialized) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        if (isAppInitialized) {
            fragmentTransaction.add(R.id.frame_layout, fragment);
        } else {
            fragmentTransaction.replace(R.id.frame_layout, fragment);
        }


        if (!isAppInitialized) {
            fragmentTransaction.addToBackStack(null);
        }

        fragmentTransaction.commit();
    }
}