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

public class RegisterFragment extends Fragment {

    private TextInputEditText inputName, inputMobile, inputEmail, inputStudentName, inputRollNo, inputPassword, inputConfirmPassword;
    private MaterialButton btnSubmit;
    private TextView btnLoginLink;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).setBottomNavigationVisibility(false);
        }

        inputName = view.findViewById(R.id.input_reg_parent_name);
        inputMobile = view.findViewById(R.id.input_reg_mobile);
        inputEmail = view.findViewById(R.id.input_reg_email);
        inputStudentName = view.findViewById(R.id.input_reg_student_name);
        inputRollNo = view.findViewById(R.id.input_reg_roll_no);
        inputPassword = view.findViewById(R.id.input_reg_password);
        inputConfirmPassword = view.findViewById(R.id.input_reg_confirm_password);
        btnSubmit = view.findViewById(R.id.btn_register_submit);
        btnLoginLink = view.findViewById(R.id.btn_login_link);

        btnSubmit.setOnClickListener(v -> {
            if (validateForm()) {
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    Snackbar.make(view, getString(R.string.register_success), Snackbar.LENGTH_LONG).show();
                    activity.navigateTo(new LoginFragment(), false);
                }
            }
        });

        btnLoginLink.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) getActivity();
            if (activity != null) {
                activity.navigateTo(new LoginFragment(), false);
            }
        });
    }

    private boolean validateForm() {
        if (TextUtils.isEmpty(inputName.getText())) {
            inputName.setError("Parent name is required");
            return false;
        }
        if (TextUtils.isEmpty(inputMobile.getText())) {
            inputMobile.setError("Mobile number is required");
            return false;
        }
        if (TextUtils.isEmpty(inputEmail.getText())) {
            inputEmail.setError("Email address is required");
            return false;
        }
        if (TextUtils.isEmpty(inputStudentName.getText())) {
            inputStudentName.setError("Student name is required");
            return false;
        }
        if (TextUtils.isEmpty(inputRollNo.getText())) {
            inputRollNo.setError("Roll number is required");
            return false;
        }
        
        String pass = inputPassword.getText().toString();
        String confirm = inputConfirmPassword.getText().toString();

        if (TextUtils.isEmpty(pass)) {
            inputPassword.setError("Password is required");
            return false;
        }
        if (!pass.equals(confirm)) {
            inputConfirmPassword.setError("Passwords do not match");
            return false;
        }
        return true;
    }
}
