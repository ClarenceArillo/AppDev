package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Lecture demo · Receiver.
 * Reads the extras from the explicit Intent, then hands work to other apps
 * with IMPLICIT Intents (map and share).
 */
public class EventDetailsActivity extends AppCompatActivity {

    // Lecture slide 16 · Shared keys, declared once so both sides use the exact same text.
    public static final String EXTRA_TITLE = "campus.event.TITLE";
    public static final String EXTRA_SEATS = "campus.event.SEATS";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Lecture slide 17 · Read and display the extras with the same keys and matching getters.
        Intent source = getIntent();
        String title = source.getStringExtra(EXTRA_TITLE);
        int seats = source.getIntExtra(EXTRA_SEATS, 0);   // 0 when missing (Self-Check Q4)

        TextView titleView = findViewById(R.id.eventTitle);
        TextView seatView = findViewById(R.id.eventSeats);
        titleView.setText(title == null ? getString(R.string.event_unavailable) : title);
        seatView.setText(getString(R.string.seat_count, seats));

        // Lecture slide 21 · Implicit Intent: describe the job, Android finds an app.
        findViewById(R.id.openMap).setOnClickListener(v -> {
            Uri venue = Uri.parse("geo:0,0?q=" + Uri.encode("National University Manila"));
            Intent map = new Intent(Intent.ACTION_VIEW, venue);
            try {
                startActivity(map);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.no_map_app, Toast.LENGTH_SHORT).show();
            }
        });

        // Bonus · Lecture slide 22 · Another implicit Intent: share text with any capable app.
        // Here the extra carries the content; the MIME type helps Android find matching apps.
        findViewById(R.id.shareEvent).setOnClickListener(v -> {
            String eventName = title == null ? getString(R.string.event_unavailable) : title;
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text, eventName));
            try {
                startActivity(Intent.createChooser(send, getString(R.string.share_chooser)));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.no_share_app, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
