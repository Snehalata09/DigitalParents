package com.example.digitalparents;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.snackbar.Snackbar;

public class DashboardFragment extends Fragment {

    private SwipeRefreshLayout swipeRefresh;
    private TextView txtLanguageToggle, txtAnnouncementTicker;
    private ImageView btnProfile;
    private View btnQuickAtt, btnQuickRes, btnQuickFees, btnQuickHw;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Show bottom navigation bar on home/dashboard
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.setBottomNavigationVisibility(true);
            mainActivity.setSelectedNavigationItem(R.id.nav_home);
        }

        swipeRefresh = view.findViewById(R.id.swipe_refresh_dash);
        txtLanguageToggle = view.findViewById(R.id.btn_dash_lang_toggle);
        txtAnnouncementTicker = view.findViewById(R.id.txt_ticker_announcement);
        btnProfile = view.findViewById(R.id.btn_dash_profile);


        btnQuickAtt = view.findViewById(R.id.btn_quick_attendance);
        btnQuickRes = view.findViewById(R.id.btn_quick_result);
        btnQuickFees = view.findViewById(R.id.btn_quick_fees);
        btnQuickHw = view.findViewById(R.id.btn_quick_homework);

        // Enable marquee scrolling on announcement ticker
        txtAnnouncementTicker.setSelected(true);

        // Language toggle display setup
        String currentLang = AppState.getInstance().getLanguage();
        txtLanguageToggle.setText("en".equals(currentLang) ? "EN | मराठी" : "मराठी | EN");

        txtLanguageToggle.setOnClickListener(v -> {
            if (mainActivity != null) {
                String nextLang = "en".equals(currentLang) ? "mr" : "en";
                AppState.getInstance().setLanguage(mainActivity, nextLang);
                mainActivity.recreateWithDestination("dashboard");
            }
        });

        // Pull To Refresh
        swipeRefresh.setOnRefreshListener(() -> {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                swipeRefresh.setRefreshing(false);
                Snackbar.make(view, "Dashboard updated", Snackbar.LENGTH_SHORT).show();
            }, 1000);
        });

        // Navigation bindings
        View.OnClickListener toAttendance = v -> {
            if (mainActivity != null) mainActivity.navigateTo(new AttendanceFragment(), true);
        };
        btnQuickAtt.setOnClickListener(toAttendance);
        btnQuickRes.setOnClickListener(v -> {
            if (mainActivity != null) mainActivity.navigateTo(new ResultFragment(), true);
        });
        btnQuickFees.setOnClickListener(v -> {
            if (mainActivity != null) mainActivity.navigateTo(new FeesFragment(), true);
        });
        btnQuickHw.setOnClickListener(v -> {
            if (mainActivity != null) mainActivity.navigateTo(new HomeworkFragment(), true);
        });


        btnProfile.setOnClickListener(v -> {
            if (mainActivity != null) mainActivity.navigateTo(new ProfileFragment(), true);
        });
    }
}
