package ewubd.edu.fall2025.mess_management_system;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SundayMenuActivity extends AppCompatActivity {

    private TextView tvBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sunday_menu);

        tvBack = findViewById(R.id.tv_back);
        tvBack.setOnClickListener(v -> finish());
    }
}
