package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReportsActivity extends AppCompatActivity {

    private TextView tvBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        tvBack = findViewById(R.id.tv_back);
        tvBack.setOnClickListener(v -> finish());
    }
}
