package com.example.digitalparents;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.snackbar.Snackbar;

public class AttendanceFragment extends Fragment {

    private ImageButton btnBack;
    private SwipeRefreshLayout swipeRefresh;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_attendance, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.setBottomNavigationVisibility(true);
            mainActivity.setSelectedNavigationItem(R.id.nav_attendance);
        }

        btnBack = view.findViewById(R.id.btn_att_back);
        swipeRefresh = view.findViewById(R.id.swipe_refresh_att);

        btnBack.setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            } else if (mainActivity != null) {
                mainActivity.navigateTo(new DashboardFragment(), false);
            }
        });

        swipeRefresh.setOnRefreshListener(() -> {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                swipeRefresh.setRefreshing(false);
                Snackbar.make(view, "Attendance logs refreshed", Snackbar.LENGTH_SHORT).show();
            }, 1000);
        });
    }
}
