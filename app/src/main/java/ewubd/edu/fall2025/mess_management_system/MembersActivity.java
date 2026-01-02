package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MembersActivity extends AppCompatActivity {

    private TextView tvBack;
    private EditText etName, etEmail;
    private Spinner spinnerRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_members);

        initViews();
        setupSpinner();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        spinnerRole = findViewById(R.id.spinner_role);
    }

    private void setupSpinner() {
        String[] roles = {"Member", "Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        );
        spinnerRole.setAdapter(adapter);
    }

    private void setupListeners() {
        tvBack.setOnClickListener(v -> finish());
    }
}
