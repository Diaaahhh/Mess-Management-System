package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    private Button btnUser;
    private Button btnAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        // Initialize UI components
        initViews();
        
        // Set up click listeners
        setupClickListeners();
    }

    private void initViews() {
        btnUser = findViewById(R.id.btn_user);
        btnAdmin = findViewById(R.id.btn_admin);
    }

    private void setupClickListeners() {
        btnUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle User button click
                navigateToUserLogin();
            }
        });

        btnAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle Admin button click
                navigateToAdminLogin();
            }
        });
    }

    private void navigateToUserLogin() {
        // Navigate to UserRegisterActivity with "user" role
        Intent intent = new Intent(RoleSelectionActivity.this, UserRegisterActivity.class);
        intent.putExtra("ROLE", "user");
        startActivity(intent);
    }

    private void navigateToAdminLogin() {
        // Navigate to UserRegisterActivity with "admin" role
        Intent intent = new Intent(RoleSelectionActivity.this, UserRegisterActivity.class);
        intent.putExtra("ROLE", "admin");
        startActivity(intent);
    }
}
