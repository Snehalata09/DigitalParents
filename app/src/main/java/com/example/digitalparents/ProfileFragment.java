package com.example.digitalparents;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.snackbar.Snackbar;

public class ProfileFragment extends Fragment {

    private ImageButton btnBack;
    private RelativeLayout layoutLangToggle;
    private MaterialSwitch switchTheme;
    private MaterialButton btnEdit, btnLogout;
    private SwipeRefreshLayout swipeRefresh;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.setBottomNavigationVisibility(true);
            mainActivity.setSelectedNavigationItem(R.id.nav_profile);
        }

        btnBack = view.findViewById(R.id.btn_prof_back);
        layoutLangToggle = view.findViewById(R.id.layout_prof_lang_toggle);
        switchTheme = view.findViewById(R.id.switch_prof_theme);
        btnEdit = view.findViewById(R.id.btn_prof_edit);
        btnLogout = view.findViewById(R.id.btn_prof_logout);
        swipeRefresh = view.findViewById(R.id.swipe_refresh_prof);

        // Sync dark mode switch state
        switchTheme.setChecked(AppState.getInstance().isDarkMode());

        btnBack.setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            } else if (mainActivity != null) {
                mainActivity.navigateTo(new DashboardFragment(), false);
            }
        });

        // Language Switcher inside profile settings
        layoutLangToggle.setOnClickListener(v -> {
            if (mainActivity != null) {
                String currentLang = AppState.getInstance().getLanguage();
                String nextLang = "en".equals(currentLang) ? "mr" : "en";
                AppState.getInstance().setLanguage(mainActivity, nextLang);
                mainActivity.recreateWithDestination("profile");
            }
        });

        // Dark/Light Theme Switching
        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (mainActivity != null) {
                AppState.getInstance().setDarkMode(mainActivity, isChecked);
            }
        });

        btnEdit.setOnClickListener(v -> {
            Snackbar.make(view, "Edit Profile feature is coming soon!", Snackbar.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            if (mainActivity != null) {
                AppState.getInstance().setLoggedIn(mainActivity, false);
                mainActivity.navigateTo(new LoginFragment(), false);
                Snackbar.make(mainActivity.findViewById(android.R.id.content), "Logged out successfully", Snackbar.LENGTH_SHORT).show();
            }
        });

        swipeRefresh.setOnRefreshListener(() -> {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                swipeRefresh.setRefreshing(false);
                Snackbar.make(view, "Profile updated", Snackbar.LENGTH_SHORT).show();
            }, 1000);
        });
    }
}
