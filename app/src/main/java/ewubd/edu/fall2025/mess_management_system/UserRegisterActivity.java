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

public class UserRegisterActivity extends AppCompatActivity {

    private EditText etUsername, etEmail, etPassword;
    private ImageView ivTogglePassword;
    private Button btnContinue;
    private TextView tvBack, tvSignIn;
    private ImageView ivGoogle, ivFacebook, ivApple;
    private boolean isPasswordVisible = false;
    
    private String userRole = "user"; // Default role
    private KeyValueDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_register);

        // Initialize database
        db = new KeyValueDB(this);
        
        // Get role from Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("ROLE")) {
            userRole = intent.getStringExtra("ROLE");
        }

        initViews();
        setupListeners();
    }

    private void initViews() {
        etUsername = findViewById(R.id.et_username);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        ivTogglePassword = findViewById(R.id.iv_toggle_password);
        btnContinue = findViewById(R.id.btn_continue);
        tvBack = findViewById(R.id.tv_back);
        tvSignIn = findViewById(R.id.tv_sign_in);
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

        // Continue button - Save to database
        btnContinue.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Key format: user_{email}
            String key = "user_" + email;
            
            // Check if email already exists in database
            String existingValue = db.getValueByKey(key);
            if (existingValue != null) {
                // User with same email already exists
                Toast.makeText(this, "Already existing an account with same email ID", Toast.LENGTH_LONG).show();
                return;
            }

            // Store user data in KeyValueDB
            // Value format: username;email;password;role
            String value = username + ";" + email + ";" + password + ";" + userRole;

            if (db.insertKeyValue(key, value)) {
                Toast.makeText(this, "Account created successfully!", Toast.LENGTH_LONG).show();
                
                // Navigate based on role
                if (userRole.equals("user")) {
                    Intent intent = new Intent(UserRegisterActivity.this, UserHomeActivity.class);
                    intent.putExtra("USERNAME", username);
                    intent.putExtra("EMAIL", email);
                    intent.putExtra("ROLE", userRole);
                    startActivity(intent);
                    finish();
                } else if (userRole.equals("admin")) {
                    Intent intent = new Intent(UserRegisterActivity.this, AdminHomeActivity.class);
                    intent.putExtra("USERNAME", username);
                    intent.putExtra("EMAIL", email);
                    intent.putExtra("ROLE", userRole);
                    startActivity(intent);
                    finish();
                }
            } else {
                Toast.makeText(this, "Something went wrong", Toast.LENGTH_LONG).show();
            }
        });

        // Sign in link
        tvSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(UserRegisterActivity.this, SignInActivity.class);
            startActivity(intent);
            finish();
        });

        // Social login buttons
        ivGoogle.setOnClickListener(v -> {
            Toast.makeText(this, "Google sign up coming soon", Toast.LENGTH_SHORT).show();
        });

        ivFacebook.setOnClickListener(v -> {
            Toast.makeText(this, "Facebook sign up coming soon", Toast.LENGTH_SHORT).show();
        });

        ivApple.setOnClickListener(v -> {
            Toast.makeText(this, "Apple sign up coming soon", Toast.LENGTH_SHORT).show();
        });
    }
}

