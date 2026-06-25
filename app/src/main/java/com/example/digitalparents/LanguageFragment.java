package com.example.digitalparents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class LanguageFragment extends Fragment {

    private MaterialCardView cardEn, cardMr;
    private ImageView checkEn, checkMr;
    private MaterialButton btnContinue;
    private String selectedLanguage = "en";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_language, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).setBottomNavigationVisibility(false);
        }

        cardEn = view.findViewById(R.id.card_lang_en);
        cardMr = view.findViewById(R.id.card_lang_mr);
        checkEn = view.findViewById(R.id.check_en);
        checkMr = view.findViewById(R.id.check_mr);
        btnContinue = view.findViewById(R.id.btn_lang_continue);

        // Retrieve current state
        selectedLanguage = AppState.getInstance().getLanguage();
        updateCardStates();

        cardEn.setOnClickListener(v -> {
            selectedLanguage = "en";
            updateCardStates();
        });

        cardMr.setOnClickListener(v -> {
            selectedLanguage = "mr";
            updateCardStates();
        });

        btnContinue.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) getActivity();
            if (activity != null) {
                AppState.getInstance().setLanguage(activity, selectedLanguage);
                // Recreate activity to apply locale changes globally, and tell it to open login
                activity.recreateWithDestination("login");
            }
        });
    }

    private void updateCardStates() {
        if ("en".equals(selectedLanguage)) {
            cardEn.setStrokeWidth(6);
            cardEn.setCardBackgroundColor(getResources().getColor(R.color.primary_container, null));
            checkEn.setVisibility(View.VISIBLE);

            cardMr.setStrokeWidth(0);
            cardMr.setCardBackgroundColor(getResources().getColor(R.color.surface, null));
            checkMr.setVisibility(View.INVISIBLE);
        } else {
            cardEn.setStrokeWidth(0);
            cardEn.setCardBackgroundColor(getResources().getColor(R.color.surface, null));
            checkEn.setVisibility(View.INVISIBLE);

            cardMr.setStrokeWidth(6);
            cardMr.setCardBackgroundColor(getResources().getColor(R.color.primary_container, null));
            checkMr.setVisibility(View.VISIBLE);
        }
    }
}
