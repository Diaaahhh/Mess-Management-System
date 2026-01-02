package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        btnNext = findViewById(R.id.btn_next);

        btnNext.setOnClickListener(v -> {
            // Navigate to Role Selection
            Intent intent = new Intent(OnboardingActivity.this, RoleSelectionActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
