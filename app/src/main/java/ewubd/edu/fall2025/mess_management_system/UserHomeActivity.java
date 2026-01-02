package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class UserHomeActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private ImageView ivMenu, ivProfile;
    private LinearLayout cardProfile, cardTodaysMenu, cardAbsentee, cardFeedback;
    private TextView tvBack, tvUsername, tvPhone;
    
    // Navigation drawer items
    private LinearLayout navProfile, navMonthlyReport, navBudgetFlow, navLogout, navContactUs;
    
    private String userEmail;
    private KeyValueDB db;
    
    // Activity result launcher for profile update
    private final ActivityResultLauncher<Intent> profileUpdateLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    // Get updated data from result
                    String updatedName = result.getData().getStringExtra("UPDATED_NAME");
                    String updatedPhone = result.getData().getStringExtra("UPDATED_PHONE");
                    
                    // Update UI with new data
                    if (updatedName != null && !updatedName.isEmpty()) {
                        tvUsername.setText(updatedName);
                    }
                    if (updatedPhone != null && !updatedPhone.isEmpty()) {
                        tvPhone.setText(updatedPhone);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);

        // Initialize database
        db = new KeyValueDB(this);
        
        // Get user email from intent
        Intent intent = getIntent();
        if (intent != null) {
            userEmail = intent.getStringExtra("EMAIL");
            String username = intent.getStringExtra("USERNAME");
            
            // Load user data from database if email is available
            if (userEmail != null) {
                loadUserData();
            }
        }

        initViews();
        setupListeners();
    }
    
    private void loadUserData() {
        String key = "user_" + userEmail;
        String storedValue = db.getValueByKey(key);
        
        if (storedValue != null) {
            // Parse stored value: format is "username;email;password;role" or 
            // "username;email;password;role;mobile;address" if profile was updated
            String[] userData = storedValue.split(";");
            if (userData.length >= 4) {
                // Set username
                if (tvUsername != null) {
                    tvUsername.setText(userData[0]);
                }
                // Set phone if available
                if (userData.length >= 5 && tvPhone != null && !userData[4].isEmpty()) {
                    tvPhone.setText(userData[4]);
                }
            }
        }
    }

    private void initViews() {
        drawerLayout = findViewById(R.id.drawer_layout);
        ivMenu = findViewById(R.id.iv_menu);
        ivProfile = findViewById(R.id.iv_profile);
        cardProfile = findViewById(R.id.card_profile);
        cardTodaysMenu = findViewById(R.id.card_todays_menu);
        cardAbsentee = findViewById(R.id.card_absentee);
        cardFeedback = findViewById(R.id.card_feedback);
        tvBack = findViewById(R.id.tv_back);
        tvUsername = findViewById(R.id.tv_username);
        tvPhone = findViewById(R.id.tv_phone);
        
        // Navigation drawer items
        navProfile = findViewById(R.id.nav_profile);
        navMonthlyReport = findViewById(R.id.nav_monthly_report);
        navBudgetFlow = findViewById(R.id.nav_budget_flow);
        navLogout = findViewById(R.id.nav_logout);
        navContactUs = findViewById(R.id.nav_contact_us);
        
        // Load initial user data from database
        if (userEmail != null) {
            loadUserData();
        }
    }

    private void setupListeners() {
        // Menu button - open navigation drawer
        ivMenu.setOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });
        
        // Profile image click - navigate to UpdateProfileActivity
        ivProfile.setOnClickListener(v -> {
            navigateToUpdateProfile();
        });

        // Profile card click - also navigate to UpdateProfileActivity
        cardProfile.setOnClickListener(v -> {
            navigateToUpdateProfile();
        });

        // Today's Menu card
        cardTodaysMenu.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, MealsActivity.class);
            intent.putExtra("USERNAME", tvUsername.getText().toString());
            intent.putExtra("EMAIL", userEmail);
            startActivity(intent);
        });

        // Absentee Mark card
        cardAbsentee.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, AbsenteeActivity.class);
            intent.putExtra("USERNAME", tvUsername.getText().toString());
            intent.putExtra("EMAIL", userEmail);
            startActivity(intent);
        });

        // Feedback card
        cardFeedback.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, FeedbackActivity.class);
            startActivity(intent);
        });

        // Back button
        tvBack.setOnClickListener(v -> finish());
        
        // Navigation drawer item listeners
        if (navProfile != null) {
            navProfile.setOnClickListener(v -> {
                drawerLayout.closeDrawer(GravityCompat.START);
                navigateToUpdateProfile();
            });
        }
        
        if (navMonthlyReport != null) {
            navMonthlyReport.setOnClickListener(v -> {
                drawerLayout.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(UserHomeActivity.this, ReportsActivity.class);
                startActivity(intent);
            });
        }
        
        if (navBudgetFlow != null) {
            navBudgetFlow.setOnClickListener(v -> {
                drawerLayout.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(UserHomeActivity.this, ExpensesActivity.class);
                startActivity(intent);
            });
        }
        
        if (navLogout != null) {
            navLogout.setOnClickListener(v -> {
                drawerLayout.closeDrawer(GravityCompat.START);
                // Navigate to SignInActivity and clear the back stack
                Intent intent = new Intent(UserHomeActivity.this, SignInActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
        
        if (navContactUs != null) {
            navContactUs.setOnClickListener(v -> {
                drawerLayout.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(UserHomeActivity.this, ContactUsActivity.class);
                startActivity(intent);
            });
        }
    }
    
    private void navigateToUpdateProfile() {
        Intent intent = new Intent(UserHomeActivity.this, UpdateProfileActivity.class);
        intent.putExtra("EMAIL", userEmail);
        profileUpdateLauncher.launch(intent);
    }
    
    @Override
    public void onBackPressed() {
        // Close drawer if open, otherwise perform default back action
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
