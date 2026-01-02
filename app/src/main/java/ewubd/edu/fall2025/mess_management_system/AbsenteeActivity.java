package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AbsenteeActivity extends AppCompatActivity {

    private TextView tvBack, tvDate;
    private CheckBox cbBreakfast, cbLunch, cbDinner;
    private Button btnConfirm;
    
    private KeyValueDB db;
    private String username, userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_absentee);

        db = new KeyValueDB(this);
        
        // Get user data from intent
        Intent intent = getIntent();
        if (intent != null) {
            username = intent.getStringExtra("USERNAME");
            userEmail = intent.getStringExtra("EMAIL");
        }
        
        if (username == null) username = "User";

        initViews();
        setCurrentDate();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        tvDate = findViewById(R.id.tv_date);
        cbBreakfast = findViewById(R.id.cb_breakfast);
        cbLunch = findViewById(R.id.cb_lunch);
        cbDinner = findViewById(R.id.cb_dinner);
        btnConfirm = findViewById(R.id.btn_confirm);
    }

    private void setCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String currentDate = sdf.format(new Date());
        tvDate.setText(currentDate);
    }

    private void setupListeners() {
        tvBack.setOnClickListener(v -> finish());

        btnConfirm.setOnClickListener(v -> {
            List<String> mealsSkipped = new ArrayList<>();
            if (cbBreakfast.isChecked()) mealsSkipped.add("breakfast");
            if (cbLunch.isChecked()) mealsSkipped.add("lunch");
            if (cbDinner.isChecked()) mealsSkipped.add("dinner");

            if (mealsSkipped.isEmpty()) {
                Toast.makeText(this, "Please select at least one meal to skip", Toast.LENGTH_SHORT).show();
                return;
            }

            // Construct notification message
            StringBuilder message = new StringBuilder(username + " is not having ");
            
            if (mealsSkipped.size() == 1) {
                message.append(mealsSkipped.get(0));
            } else if (mealsSkipped.size() == 2) {
                message.append(mealsSkipped.get(0)).append(" and ").append(mealsSkipped.get(1));
            } else {
                message.append(mealsSkipped.get(0)).append(", ").append(mealsSkipped.get(1)).append(" and ").append(mealsSkipped.get(2));
            }
            message.append(" today");

            sendNotificationToAdmins(message.toString());
        });
    }

    private void sendNotificationToAdmins(String message) {
        // Find all admins
        // Query database for all users (keys starting with "user_")
        // Since we can't search keys efficiently with LIKE in KeyValueDB helper methods directly without exposed SQL,
        // we'll use the execute method to find admins based on value content.
        // Value format: username;email;password;role
        
        Cursor cursor = db.execute("SELECT * FROM key_value_pairs WHERE itemvalue LIKE '%;admin%'");
        
        int adminCount = 0;
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String key = cursor.getString(0);
                String value = cursor.getString(1);
                
                // Double check role parsing to be safe
                String[] userData = value.split(";");
                if (userData.length >= 4 && userData[3].equals("admin")) {
                    String adminEmail = userData[1];
                    String title = "Absentee Alert";
                    long timestamp = System.currentTimeMillis();
                    
                    SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    SimpleDateFormat sdfTime = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                    String date = sdfDate.format(new Date());
                    String time = sdfTime.format(new Date());
                    
                    // Store notification
                    // Key: notif_{admin_email}_{timestamp}
                    // Value: title;message;date;time;isRead
                    String notifKey = "notif_" + adminEmail + "_" + timestamp;
                    String notifValue = title + ";" + message + ";" + date + ";" + time + ";false";
                    
                    db.insertKeyValue(notifKey, notifValue);
                    adminCount++;
                }
            }
            cursor.close();
        }

        if (adminCount > 0) {
            Toast.makeText(this, "Notification sent to admin", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "No admins found to notify", Toast.LENGTH_SHORT).show();
        }
    }
}
