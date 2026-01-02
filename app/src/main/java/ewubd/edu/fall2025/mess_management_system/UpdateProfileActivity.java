package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateProfileActivity extends AppCompatActivity {

    private TextView tvBack, tvUsername;
    private EditText etMobile, etName, etEmail, etAddress;
    private Button btnUpdateProfile;
    private ImageView ivProfile;
    
    private String userEmail;
    private KeyValueDB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);

        // Initialize database
        db = new KeyValueDB(this);
        
        // Get user email from intent
        Intent intent = getIntent();
        if (intent != null) {
            userEmail = intent.getStringExtra("EMAIL");
        }

        initViews();
        loadUserData();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        tvUsername = findViewById(R.id.tv_username);
        etMobile = findViewById(R.id.et_mobile);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etAddress = findViewById(R.id.et_address);
        btnUpdateProfile = findViewById(R.id.btn_update_profile);
        ivProfile = findViewById(R.id.iv_profile);
    }
    
    private void loadUserData() {
        if (userEmail == null) return;
        
        String key = "user_" + userEmail;
        String storedValue = db.getValueByKey(key);
        
        if (storedValue != null) {
            // Parse stored value: format is "username;email;password;role" or
            // "username;email;password;role;mobile;address" if profile was updated before
            String[] userData = storedValue.split(";");
            if (userData.length >= 4) {
                String username = userData[0];
                String email = userData[1];
                
                // Set current values
                tvUsername.setText(username);
                etName.setText(username);
                etEmail.setText(email);
                
                // Set mobile and address if available
                if (userData.length >= 5 && !userData[4].isEmpty()) {
                    etMobile.setText(userData[4]);
                }
                if (userData.length >= 6 && !userData[5].isEmpty()) {
                    etAddress.setText(userData[5]);
                }
            }
        }
    }

    private void setupListeners() {
        tvBack.setOnClickListener(v -> finish());

        btnUpdateProfile.setOnClickListener(v -> {
            String mobile = etMobile.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String address = etAddress.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show();
                return;
            }

            // Update user data in database
            updateUserData(name, mobile, address);
        });
    }
    
    private void updateUserData(String newName, String mobile, String address) {
        if (userEmail == null) {
            Toast.makeText(this, "Error: User email not found", Toast.LENGTH_SHORT).show();
            return;
        }
        
        String key = "user_" + userEmail;
        String storedValue = db.getValueByKey(key);
        
        if (storedValue != null) {
            // Parse existing data
            String[] userData = storedValue.split(";");
            if (userData.length >= 4) {
                String password = userData[2];
                String role = userData[3];
                
                // Create new value with updated data
                // Format: "username;email;password;role;mobile;address"
                String newValue = newName + ";" + userEmail + ";" + password + ";" + role + ";" + mobile + ";" + address;
                
                // Update in database
                if (db.updateValueByKey(key, newValue)) {
                    Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
                    
                    // Update the username TextView in this activity
                    tvUsername.setText(newName);
                    
                    // Return result to UserHomeActivity
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("UPDATED_NAME", newName);
                    resultIntent.putExtra("UPDATED_PHONE", mobile);
                    setResult(RESULT_OK, resultIntent);
                    finish();
                } else {
                    Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show();
                }
            }
        } else {
            Toast.makeText(this, "User data not found", Toast.LENGTH_SHORT).show();
        }
    }
}
