package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NotificationsActivity extends AppCompatActivity {

    private TextView tvBack;
    private RecyclerView rvNotifications;
    private NotificationAdapter adapter;
    private List<Notification> notificationList;
    private KeyValueDB db;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        db = new KeyValueDB(this);
        
        Intent intent = getIntent();
        if (intent != null) {
            userEmail = intent.getStringExtra("EMAIL");
        }

        initViews();
        setupRecyclerView();
        
        if (userEmail != null) {
            loadNotifications();
        } else {
            Toast.makeText(this, "Admin email not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        rvNotifications = findViewById(R.id.rv_notifications);
        
        tvBack.setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        notificationList = new ArrayList<>();
        adapter = new NotificationAdapter(notificationList);
        rvNotifications.setLayoutManager(new LinearLayoutManager(this));
        rvNotifications.setAdapter(adapter);
    }

    private void loadNotifications() {
        notificationList.clear();
        
        // Format of notification key: notif_{admin_email}_{timestamp}
        String query = "SELECT * FROM key_value_pairs WHERE keyname LIKE 'notif_" + userEmail + "_%'";
        Cursor cursor = db.execute(query);
        
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String key = cursor.getString(0); // keyname
                String value = cursor.getString(1); // itemvalue
                
                // Value format: title;message;date;time;isRead
                String[] notifData = value.split(";");
                if (notifData.length >= 4) {
                    String title = notifData[0];
                    String message = notifData[1];
                    String date = notifData[2];
                    String time = notifData[3];
                    
                    notificationList.add(new Notification(title, message, date, time));
                }
            }
            cursor.close();
            
            // Sort by latest (keys have timestamp, so simpler to just sort local list by timestamp or query order)
            // Ideally we should modify the query to ORDER BY keyname DESC if timestamps are monotonic, 
            // but keyname is text. 
            // Let's just reverse the list here since SQL mostly returns insertion order (depending on implementation) 
            // or just rely on adding to top.
            // Actually, let's just populate.
        }
        
        adapter.notifyDataSetChanged();
        
        if (notificationList.isEmpty()) {
            Toast.makeText(this, "No notifications found", Toast.LENGTH_SHORT).show();
        }
    }
    
    // Notification Model
    private static class Notification {
        String title;
        String message;
        String date;
        String time;
        
        public Notification(String title, String message, String date, String time) {
            this.title = title;
            this.message = message;
            this.date = date;
            this.time = time;
        }
    }
    
    // Adapter
    private class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {
        private List<Notification> notifications;

        public NotificationAdapter(List<Notification> notifications) {
            this.notifications = notifications;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_notification, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Notification notification = notifications.get(position);
            holder.tvTitle.setText(notification.title);
            holder.tvMessage.setText(notification.message);
            holder.tvTime.setText(notification.time + " " + notification.date);
        }

        @Override
        public int getItemCount() {
            return notifications.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvTitle, tvMessage, tvTime;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvTitle = itemView.findViewById(R.id.tv_title);
                tvMessage = itemView.findViewById(R.id.tv_message);
                tvTime = itemView.findViewById(R.id.tv_time);
            }
        }
    }
}
