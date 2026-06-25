package com.example.digitalparents;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginFragment extends Fragment {

    private TextInputEditText inputParentId, inputPassword;
    private TextInputLayout layoutParentId, layoutPassword;
    private MaterialButton btnLogin;
    private TextView btnForgot, btnRegister;
    private View cardDemoCreds;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).setBottomNavigationVisibility(false);
        }

        inputParentId = view.findViewById(R.id.input_parent_id);
        inputPassword = view.findViewById(R.id.input_password);
        layoutParentId = view.findViewById(R.id.layout_parent_id);
        layoutPassword = view.findViewById(R.id.layout_password);
        btnLogin = view.findViewById(R.id.btn_login_submit);
        btnForgot = view.findViewById(R.id.btn_forgot_password);
        btnRegister = view.findViewById(R.id.btn_register_link);
        cardDemoCreds = view.findViewById(R.id.card_demo_creds);

        // Autofill interactive listener
        if (cardDemoCreds != null) {
            cardDemoCreds.setOnClickListener(v -> {
                inputParentId.setText("parent123");
                inputPassword.setText("123456");
                Snackbar.make(view, "Demo credentials autofilled!", Snackbar.LENGTH_SHORT).show();
            });
        }

        btnLogin.setOnClickListener(v -> {
            String parentId = inputParentId.getText().toString().trim();
            String password = inputPassword.getText().toString().trim();

            layoutParentId.setError(null);
            layoutPassword.setError(null);

            if (TextUtils.isEmpty(parentId)) {
                layoutParentId.setError(getString(R.string.login_parent_id) + " is required");
                return;
            }
            if (TextUtils.isEmpty(password)) {
                layoutPassword.setError(getString(R.string.login_password) + " is required");
                return;
            }

            // Demo Authentication
            if ("parent123".equals(parentId) && "123456".equals(password)) {
                AppState.getInstance().setLoggedIn(getContext(), true);
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    Snackbar.make(view, "Welcome, Amit Sharma!", Snackbar.LENGTH_SHORT).show();
                    activity.navigateTo(new DashboardFragment(), false);
                }
            } else {
                Snackbar.make(view, getString(R.string.login_error_invalid), Snackbar.LENGTH_LONG).show();
            }
        });

        btnForgot.setOnClickListener(v -> {
            Snackbar.make(view, "Password reset link sent to registered email.", Snackbar.LENGTH_LONG).show();
        });

        btnRegister.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) getActivity();
            if (activity != null) {
                activity.navigateTo(new RegisterFragment(), true);
            }
        });
    }
}
