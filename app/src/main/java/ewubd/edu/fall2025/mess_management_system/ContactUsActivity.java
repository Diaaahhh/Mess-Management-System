package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactUsActivity extends AppCompatActivity {

    private TextView tvBack;
    private LinearLayout cardCall, cardWhatsapp, cardMail;

    // Contact details - update these as needed
    private static final String PHONE_NUMBER = "+8801234567890";
    private static final String WHATSAPP_NUMBER = "+8801234567890";
    private static final String EMAIL_ADDRESS = "support@bunkbite.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        cardCall = findViewById(R.id.card_call);
        cardWhatsapp = findViewById(R.id.card_whatsapp);
        cardMail = findViewById(R.id.card_mail);
    }

    private void setupListeners() {
        // Back button
        tvBack.setOnClickListener(v -> finish());

        // Call card
        cardCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + PHONE_NUMBER));
            startActivity(intent);
        });

        // WhatsApp card
        cardWhatsapp.setOnClickListener(v -> {
            try {
                String url = "https://api.whatsapp.com/send?phone=" + WHATSAPP_NUMBER;
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
            }
        });

        // Mail card
        cardMail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + EMAIL_ADDRESS));
            intent.putExtra(Intent.EXTRA_SUBJECT, "BunkBite Support");
            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}
