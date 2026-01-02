package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FeedbackActivity extends AppCompatActivity {

    private TextView tvBack;
    private FrameLayout fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        fabAdd = findViewById(R.id.fab_add);
    }

    private void setupListeners() {
        tvBack.setOnClickListener(v -> finish());

        fabAdd.setOnClickListener(v -> {
            // TODO: Open dialog to add new feedback
            Toast.makeText(this, "Add new feedback", Toast.LENGTH_SHORT).show();
        });
    }
}
