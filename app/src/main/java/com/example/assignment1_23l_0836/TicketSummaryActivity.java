package com.example.assignment1_23l_0836;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TicketSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_summary);

        String movie = getIntent().getStringExtra("movieName");
        int seats = getIntent().getIntExtra("seatCount", 0);
        int ticket = getIntent().getIntExtra("ticketTotal", 0);
        int snacks = getIntent().getIntExtra("snacksTotal", 0);

        int finalTotal = ticket + snacks;

        TextView movieName = findViewById(R.id.movieNameText);
        TextView seatsText = findViewById(R.id.seatCountText);
        TextView ticketTotal = findViewById(R.id.ticketTotalText);
        TextView snackTotal = findViewById(R.id.snackTotalText);
        TextView grandTotal = findViewById(R.id.grandTotalText);

        movieName.setText("Movie: " + movie);
        seatsText.setText("Seats: " + seats);
        ticketTotal.setText("Tickets: Rs " + ticket);
        snackTotal.setText("Snacks: Rs " + snacks);
        grandTotal.setText("TOTAL: Rs " + finalTotal);
        Button btnShare = findViewById(R.id.btnShare);

        String summaryText =
                "Movie: " + movie + "\n" +
                        "Seats: " + seats + "\n" +
                        "Tickets: Rs " + ticket + "\n" +
                        "Snacks: Rs " + snacks + "\n" +
                        "TOTAL: Rs " + finalTotal;

        btnShare.setOnClickListener(v -> {
            share(summaryText);
        });
    }

    void share(String text) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(intent, "Share Ticket"));
    }
}
