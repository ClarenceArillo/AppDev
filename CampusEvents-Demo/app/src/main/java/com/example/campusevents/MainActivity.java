package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Lecture demo · Sender.
 * Opens EventDetailsActivity with an EXPLICIT Intent and attaches two extras.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Lecture slide 13 · Explicit Intent: name the exact destination class.
        findViewById(R.id.openDetails).setOnClickListener(v -> {
            Intent intent = new Intent(this, EventDetailsActivity.class);

            // Lecture slide 16 · Extras: key-value pairs, added BEFORE startActivity().
            // Try in class (lecture slide 18): send "40" as a String, or move these lines
            // after startActivity(), and watch the details screen show 0 seats.
            intent.putExtra(EventDetailsActivity.EXTRA_TITLE, "Campus Tech Expo");
            intent.putExtra(EventDetailsActivity.EXTRA_SEATS, 25);

            startActivity(intent);
        });
    }
}
