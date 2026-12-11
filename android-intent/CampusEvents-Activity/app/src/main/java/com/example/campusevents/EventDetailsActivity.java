 package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Receiver screen. Displays the extras sent by MainActivity and hands the venue
 * to a map app with an implicit Intent.
 *
 * Work through TODO 8 to TODO 11 in order.
 */
public class EventDetailsActivity extends AppCompatActivity {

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

        // TODO 8 (Part D · lab slide 12): get the Intent that started this screen with getIntent().
        //   Read the three extras with the same IntentKeys constants and the matching getters:
        //   String title, int seats, String venue.
        //   Use -1 as the default for seats. Why not 0? Your reflection asks you to explain it.
        Intent intent = getIntent();
        String title = intent.getStringExtra(IntentKeys.TITLE);
        int seats = intent.getIntExtra(IntentKeys.SEATS, -1);
        String venue = intent.getStringExtra(IntentKeys.VENUE);

        // TODO 9 (lab slide 12): find the TextViews eventTitle, seatCount, and venueText.
        //   Show each value, or a fallback when it is missing:
        //     title  → the title,           or "Untitled event"
        //     seats  → "Seats: " + seats,   or "Seats unavailable" when seats is below 0
        //     venue  → the venue,           or "Venue unavailable"
        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);

        eventTitle.setText(title != null && !title.isEmpty() ? title : "Untitled event");
        seatCount.setText(seats >= 0 ? "Seats: " + seats : "Seats unavailable");
        venueText.setText(venue != null && !venue.isEmpty() ? venue : "Venue unavailable");

        // TODO 10 (lab slide 12): enable the openMap button only when venue is not null
        //   and not blank. Use setEnabled(...).
        Button openMap = findViewById(R.id.openMap);
        boolean hasVenue = venue != null && !venue.trim().isEmpty();
        openMap.setEnabled(hasVenue);

        // TODO 11 (lab slide 13): add a click listener to openMap that builds an implicit Intent.
        //   Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
        //   Use Intent.ACTION_VIEW with that Uri and call startActivity() inside try/catch.
        //   On ActivityNotFoundException show Toast "No map app available." and stay on this screen.
        openMap.setOnClickListener(v -> {
            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.", Toast.LENGTH_SHORT).show();
            }
        });

    }
}
