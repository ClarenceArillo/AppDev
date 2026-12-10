package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Sender screen. Reads the event title and seat count, validates them,
 * and opens EventDetailsActivity with an explicit Intent.
 *
 * Work through TODO 3 to TODO 7 in order. Run the app after each one.
 */
public class MainActivity extends AppCompatActivity {

    /** Fixed venue for this lab. Send it as the third extra in TODO 6. */
    static final String VENUE_NAME = "National University Manila";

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

        // TODO 3 (Part C · lab slide 10): get the two input fields from the layout.
        //   Declare EditText eventInput using findViewById(R.id.eventInput).
        //   Declare EditText seatInput using findViewById(R.id.seatInput).
        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);


        findViewById(R.id.openDetails).setOnClickListener(v -> {
            // TODO 4 (lab slide 10): read the title from eventInput and trim the spaces.
            //   If it is empty, call eventInput.setError("Enter an event title") and return.
            String title = eventInput.getText().toString().trim();
            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            }

            // TODO 5 (lab slide 11): read seatInput, trim it, and parse it with Integer.parseInt().
            //   Treat a negative number as invalid too.
            //   On any invalid value, call seatInput.setError("Enter a whole number of 0 or more")
            //   and return. Hint: parseInt throws NumberFormatException for blank text and for
            //   numbers larger than 2147483647. Zero seats is valid.
            int seats;
            try {
                seats = Integer.parseInt(seatInput.getText().toString().trim());
                if (seats < 0) {
                    seatInput.setError("Enter a whole number of 0 or more");
                    return;
                }
            } catch (NumberFormatException e) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }

            // TODO 6 (lab slide 11): create an explicit Intent from this Activity to
            //   EventDetailsActivity.class. Add three extras using your IntentKeys constants:
            //   the title as a String, the seats as an int, and VENUE_NAME as a String.
            Intent intent = new Intent(this, EventDetailsActivity.class);
            intent.putExtra(IntentKeys.TITLE, title);
            intent.putExtra(IntentKeys.SEATS, seats);
            intent.putExtra(IntentKeys.VENUE, VENUE_NAME);

            // TODO 7 (lab slide 11): call startActivity() with your Intent.
            //   Then delete the placeholder Toast below.
            startActivity(intent);
        });
    }
}
