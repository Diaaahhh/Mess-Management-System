package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private ImageView ivTogglePassword;
    private Button btnLogin;
    private TextView tvBack, tvForgetPassword, tvSignUp;
    private ImageView ivGoogle, ivFacebook, ivApple;
    private boolean isPasswordVisible = false;
    
    private KeyValueDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        // Initialize database
        db = new KeyValueDB(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        ivTogglePassword = findViewById(R.id.iv_toggle_password);
        btnLogin = findViewById(R.id.btn_login);
        tvBack = findViewById(R.id.tv_back);
        tvForgetPassword = findViewById(R.id.tv_forget_password);
        tvSignUp = findViewById(R.id.tv_sign_up);
        ivGoogle = findViewById(R.id.iv_google);
        ivFacebook = findViewById(R.id.iv_facebook);
        ivApple = findViewById(R.id.iv_apple);
    }

    private void setupListeners() {
        // Back button
        tvBack.setOnClickListener(v -> finish());

        // Toggle password visibility
        ivTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                isPasswordVisible = false;
            } else {
                etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                isPasswordVisible = true;
            }
            // Move cursor to the end
            etPassword.setSelection(etPassword.getText().length());
        });

        // Login button
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.isEmpty()) {
                Toast.makeText(this, "Please enter your password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Look up user in database using email as key
            String key = "user_" + email;
            String storedValue = db.getValueByKey(key);
            
            // Check if user exists in database
            if (storedValue == null) {
                // Email not found in database
                Toast.makeText(this, "Wrong credentials", Toast.LENGTH_LONG).show();
                return;
            }
            
            // Parse stored value: format is "username;email;password;role"
            String[] userData = storedValue.split(";");
            if (userData.length < 4) {
                // Invalid data format
                Toast.makeText(this, "Wrong credentials", Toast.LENGTH_LONG).show();
                return;
            }
            
            String storedUsername = userData[0];
            String storedEmail = userData[1];
            String storedPassword = userData[2];
            String storedRole = userData[3];
            
            // Compare passwords
            if (!password.equals(storedPassword)) {
                // Password doesn't match
                Toast.makeText(this, "Wrong credentials", Toast.LENGTH_LONG).show();
                return;
            }
            
            // Login successful - check role and navigate accordingly
            Toast.makeText(this, "Login successful", Toast.LENGTH_LONG).show();
            
            if (storedRole.equals("user")) {
                // Navigate to UserHomeActivity for users with role "user"
                Intent intent = new Intent(SignInActivity.this, UserHomeActivity.class);
                intent.putExtra("USERNAME", storedUsername);
                intent.putExtra("EMAIL", storedEmail);
                intent.putExtra("ROLE", storedRole);
                startActivity(intent);
                finish();
            } else if (storedRole.equals("admin")) {
                // Navigate to AdminHomeActivity for users with role "admin"
                Intent intent = new Intent(SignInActivity.this, AdminHomeActivity.class);
                intent.putExtra("USERNAME", storedUsername);
                intent.putExtra("EMAIL", storedEmail);
                intent.putExtra("ROLE", storedRole);
                startActivity(intent);
                finish();
            }
        });

        // Forget password
        tvForgetPassword.setOnClickListener(v -> {
            Toast.makeText(this, "Password recovery coming soon", Toast.LENGTH_SHORT).show();
        });

        // Sign up link
        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(SignInActivity.this, AdminRegisterActivity.class);
            startActivity(intent);
        });

        // Social login buttons
        ivGoogle.setOnClickListener(v -> {
            Toast.makeText(this, "Google sign in coming soon", Toast.LENGTH_SHORT).show();
        });

        ivFacebook.setOnClickListener(v -> {
            Toast.makeText(this, "Facebook sign in coming soon", Toast.LENGTH_SHORT).show();
        });

        ivApple.setOnClickListener(v -> {
            Toast.makeText(this, "Apple sign in coming soon", Toast.LENGTH_SHORT).show();
        });
    }
}
