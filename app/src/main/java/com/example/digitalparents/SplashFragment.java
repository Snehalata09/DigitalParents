package com.example.digitalparents;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SplashFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_splash, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Hide navigation bar on splash screen
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).setBottomNavigationVisibility(false);
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (!isAdded()) return;

            MainActivity mainActivity = (MainActivity) getActivity();
            if (mainActivity != null) {
                // If language isn't set/saved yet (e.g. first run), show Language Selection
                AppState state = AppState.getInstance();
                if (state.isLoggedIn()) {
                    mainActivity.navigateTo(new DashboardFragment(), false);
                } else {
                    mainActivity.navigateTo(new LanguageFragment(), false);
                }
            }
        }, 2000);
    }
}
