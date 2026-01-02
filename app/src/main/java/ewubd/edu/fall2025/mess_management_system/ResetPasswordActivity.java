package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    private EditText etNewPassword, etConfirmPassword;
    private ImageView ivToggleNewPassword, ivToggleConfirmPassword;
    private Button btnConfirm;
    private TextView tvBack, tvSignIn;
    private boolean isNewPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etNewPassword = findViewById(R.id.et_new_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        ivToggleNewPassword = findViewById(R.id.iv_toggle_new_password);
        ivToggleConfirmPassword = findViewById(R.id.iv_toggle_confirm_password);
        btnConfirm = findViewById(R.id.btn_confirm);
        tvBack = findViewById(R.id.tv_back);
        tvSignIn = findViewById(R.id.tv_sign_in);
    }

    private void setupListeners() {
        // Back button
        tvBack.setOnClickListener(v -> finish());

        // Toggle new password visibility
        ivToggleNewPassword.setOnClickListener(v -> {
            if (isNewPasswordVisible) {
                etNewPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                isNewPasswordVisible = false;
            } else {
                etNewPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                isNewPasswordVisible = true;
            }
            etNewPassword.setSelection(etNewPassword.getText().length());
        });

        // Toggle confirm password visibility
        ivToggleConfirmPassword.setOnClickListener(v -> {
            if (isConfirmPasswordVisible) {
                etConfirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                isConfirmPasswordVisible = false;
            } else {
                etConfirmPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                isConfirmPasswordVisible = true;
            }
            etConfirmPassword.setSelection(etConfirmPassword.getText().length());
        });

        // Confirm button
        btnConfirm.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (newPassword.isEmpty()) {
                Toast.makeText(this, "Please enter a new password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please confirm your password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Implement actual password reset logic
            Toast.makeText(this, "Password reset successfully!", Toast.LENGTH_SHORT).show();
            
            // Navigate to Sign In
            Intent intent = new Intent(ResetPasswordActivity.this, SignInActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // Sign In link
        tvSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(ResetPasswordActivity.this, SignInActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
