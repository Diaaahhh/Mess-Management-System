package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminHomeActivity extends AppCompatActivity {

    private ImageView ivNotification;
    private LinearLayout layoutProfileCard;
    private TextView tvProfileName;
    private TextView tvProfilePhone;
    private TextView tvProfileEmail;
    private LinearLayout btnDashboard;
    private LinearLayout btnMeals;
    private LinearLayout btnExpenses;
    private LinearLayout btnMembers;
    private LinearLayout btnReports;
    private LinearLayout btnLogout;

    private String adminEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        initViews();
        loadProfileData();
        setupClickListeners();
    }

    private void initViews() {
        ivNotification = findViewById(R.id.iv_notification);
        layoutProfileCard = findViewById(R.id.layout_profile_card);
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvProfilePhone = findViewById(R.id.tv_profile_phone);
        tvProfileEmail = findViewById(R.id.tv_profile_email);
        btnDashboard = findViewById(R.id.btn_dashboard);
        btnMeals = findViewById(R.id.btn_meals);
        btnExpenses = findViewById(R.id.btn_expenses);
        btnMembers = findViewById(R.id.btn_members);
        btnReports = findViewById(R.id.btn_reports);
        btnLogout = findViewById(R.id.btn_logout);
    }

    private void loadProfileData() {
        Intent intent = getIntent();
        if (intent != null) {
            String username = intent.getStringExtra("USERNAME");
            adminEmail = intent.getStringExtra("EMAIL");
            
            if (username != null) tvProfileName.setText(username);
            if (adminEmail != null) tvProfileEmail.setText(adminEmail);
            
            // Phone is not currently passed in intent, keeping placeholder or could load from DB
            tvProfilePhone.setText("+8801xxxxxxxxx");
        } else {
            // Fallback
            tvProfileName.setText("Admin User");
            tvProfileEmail.setText("admin@example.com");
        }
    }

    private void setupClickListeners() {
        ivNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminHomeActivity.this, NotificationsActivity.class);
                intent.putExtra("EMAIL", adminEmail);
                startActivity(intent);
            }
        });

        layoutProfileCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminHomeActivity.this, AdminProfileActivity.class);
                startActivity(intent);
            }
        });

        btnDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminHomeActivity.this, DashboardActivity.class);
                startActivity(intent);
            }
        });

        btnMeals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminHomeActivity.this, MealsActivity.class);
                startActivity(intent);
            }
        });

        btnExpenses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminHomeActivity.this, ExpensesActivity.class);
                startActivity(intent);
            }
        });

        btnMembers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Navigate to Members activity
                Toast.makeText(AdminHomeActivity.this, "Members", Toast.LENGTH_SHORT).show();
            }
        });

        btnReports.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Navigate to Reports activity
                Toast.makeText(AdminHomeActivity.this, "Reports", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
    }

    private void logout() {
        // TODO: Clear session/SharedPreferences
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(AdminHomeActivity.this, RoleSelectionActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
