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

        Intent intent = getIntent();
        String title = intent != null ? intent.getStringExtra(IntentKeys.TITLE) : null;
        int seats = intent != null ? intent.getIntExtra(IntentKeys.SEATS, -1) : -1;
        String venue = intent != null ? intent.getStringExtra(IntentKeys.VENUE) : null;

        TextView eventTitleView = findViewById(R.id.eventTitle);
        TextView seatCountView = findViewById(R.id.seatCount);
        TextView venueTextView = findViewById(R.id.venueText);

        if (title != null && !title.isEmpty()) {
            eventTitleView.setText(title);
        } else {
            eventTitleView.setText("Untitled event");
        }

        if (seats >= 0) {
            seatCountView.setText("Seats: " + seats);
        } else {
            seatCountView.setText("Seats unavailable");
        }

        if (venue != null && !venue.isEmpty()) {
            venueTextView.setText(venue);
        } else {
            venueTextView.setText("Venue unavailable");
        }

        android.widget.Button openMapButton = findViewById(R.id.openMap);
        boolean hasVenue = venue != null && !venue.trim().isEmpty();
        openMapButton.setEnabled(hasVenue);

        openMapButton.setOnClickListener(v -> {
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
