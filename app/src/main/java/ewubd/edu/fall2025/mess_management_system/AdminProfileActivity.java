package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminProfileActivity extends AppCompatActivity {

    private TextView tvBack;
    private TextView tvNameDisplay;
    private EditText etMobile;
    private EditText etName;
    private EditText etEmail;
    private EditText etAddress;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_profile);

        initViews();
        loadProfileData();
        setupClickListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        tvNameDisplay = findViewById(R.id.tv_name_display);
        etMobile = findViewById(R.id.et_mobile);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etAddress = findViewById(R.id.et_address);
        btnSave = findViewById(R.id.btn_save);
    }

    private void loadProfileData() {
        // TODO: Load from database or SharedPreferences
        etMobile.setText("+1234");
        etName.setText("Sadia Alam Muna");
        etEmail.setText("muna@gmail.com");
        etAddress.setText("Uttara");
        tvNameDisplay.setText("Sadia Alam Muna");
    }

    private void setupClickListeners() {
        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfile();
            }
        });

        // Update name display when name field changes
        etName.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    tvNameDisplay.setText(etName.getText().toString());
                }
            }
        });
    }

    private void saveProfile() {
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

        // TODO: Save to database
        tvNameDisplay.setText(name);
        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();
    }
}
