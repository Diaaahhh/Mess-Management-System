package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FeedbackFormActivity extends AppCompatActivity {

    private TextView tvBack;
    private EditText etTitle, etDescription;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback_form);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        etTitle = findViewById(R.id.et_title);
        etDescription = findViewById(R.id.et_description);
        btnSubmit = findViewById(R.id.btn_submit);
    }

    private void setupListeners() {
        tvBack.setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
                return;
            }

            if (description.isEmpty()) {
                Toast.makeText(this, "Please enter a description", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Submit feedback logic
            Toast.makeText(this, "Feedback submitted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
