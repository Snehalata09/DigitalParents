package com.example.digitalparents;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void attachBaseContext(Context newBase) {
        // Initialize and load preferences before context is created
        AppState.getInstance().init(newBase);
        super.attachBaseContext(AppState.getInstance().applyLocale(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottom_navigation);

        setupBottomNavigation();

        // Apply edge-to-edge window padding insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // We set bottom padding to 0 if bottom nav is visible so bottom nav matches screen edge, 
            // or apply standard bar padding depending on visibility.
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        // Determine initial navigation path
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            if (intent != null && intent.hasExtra("start_dest")) {
                String dest = intent.getStringExtra("start_dest");
                if ("login".equals(dest)) {
                    navigateTo(new LoginFragment(), false);
                } else if ("dashboard".equals(dest)) {
                    navigateTo(new DashboardFragment(), false);
                } else if ("profile".equals(dest)) {
                    navigateTo(new ProfileFragment(), false);
                } else {
                    navigateTo(new SplashFragment(), false);
                }
            } else {
                navigateTo(new SplashFragment(), false);
            }
        }
    }

    private void setupBottomNavigation() {
        if (bottomNavigation == null) return;

        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selectedFragment = new DashboardFragment();
            } else if (itemId == R.id.nav_attendance) {
                selectedFragment = new AttendanceFragment();
            } else if (itemId == R.id.nav_result) {
                selectedFragment = new ResultFragment();
            } else if (itemId == R.id.nav_fees) {
                selectedFragment = new FeesFragment();
            } else if (itemId == R.id.nav_homework) {
                selectedFragment = new HomeworkFragment();
            } else if (itemId == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                navigateTo(selectedFragment, false);
                return true;
            }
            return false;
        });
    }

    public void navigateTo(Fragment fragment, boolean addToBackStack) {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        // High quality native fade transitions
        ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE);
        ft.replace(R.id.fragment_container, fragment);
        if (addToBackStack) {
            ft.addToBackStack(null);
        }
        ft.commit();
    }

    public void recreateWithDestination(String dest) {
        Intent intent = getIntent();
        intent.putExtra("start_dest", dest);
        finish();
        startActivity(intent);
        // Override transition to avoid blinking
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    public void setBottomNavigationVisibility(boolean visible) {
        if (bottomNavigation != null) {
            bottomNavigation.setVisibility(visible ? View.VISIBLE : View.GONE);
        }
    }

    public void setSelectedNavigationItem(int itemId) {
        if (bottomNavigation != null) {
            bottomNavigation.setOnItemSelectedListener(null);
            bottomNavigation.setSelectedItemId(itemId);
            setupBottomNavigation();
        }
    }
}