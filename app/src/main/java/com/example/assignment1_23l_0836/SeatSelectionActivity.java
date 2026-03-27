package com.example.assignment1_23l_0836;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.assignment1_23l_0836.R;
import com.example.assignment1_23l_0836.SnacksActivity;
import com.example.assignment1_23l_0836.TicketSummaryActivity;

import java.util.ArrayList;

public class SeatSelectionActivity extends AppCompatActivity {

    TextView movieTitle, seatCountText, totalPriceText;
    Button proceedSnacks, bookNow;

    int selectedSeats = 0;
    int seatPrice = 500;
    String movieName;

    ArrayList<Button> seats = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat_selection);

        movieName = getIntent().getStringExtra("movieName");

        movieTitle = findViewById(R.id.movieTitle);
        seatCountText = findViewById(R.id.seatCount);
        totalPriceText = findViewById(R.id.totalPrice);
        proceedSnacks = findViewById(R.id.btnProceed);
        bookNow = findViewById(R.id.btnBookSeats);

        movieTitle.setText(movieName);
        seats.add(findViewById(R.id.seatA1));
        seats.add(findViewById(R.id.seatA2));
        seats.add(findViewById(R.id.seatA3));
        seats.add(findViewById(R.id.seatA4));
        seats.add(findViewById(R.id.seatA5));
        seats.add(findViewById(R.id.seatA6));
        seats.add(findViewById(R.id.seatA7));
        seats.add(findViewById(R.id.seatA8));
        seats.add(findViewById(R.id.seatA9));
        seats.add(findViewById(R.id.seatA10));
        seats.add(findViewById(R.id.seatA11));
        seats.add(findViewById(R.id.seatA12));
        seats.add(findViewById(R.id.seatA13));

        for (Button seat : seats) {
            seat.setOnClickListener(v -> toggleSeat((Button) v));
        }

        proceedSnacks.setEnabled(false);

        bookNow.setOnClickListener(v -> goSummary(0));
        proceedSnacks.setOnClickListener(v -> goSnacks());
    }

    void toggleSeat(Button seat) {
        if (seat.isSelected()) {
            seat.setSelected(false);
            seat.setBackgroundColor(Color.GRAY);
            selectedSeats--;
        } else {
            seat.setSelected(true);
            seat.setBackgroundColor(Color.GREEN);
            selectedSeats++;
        }

        updateUI();
    }

    void updateUI() {
        seatCountText.setText("Seats: " + selectedSeats);
        totalPriceText.setText("Rs " + (selectedSeats * seatPrice));
        proceedSnacks.setEnabled(selectedSeats > 0);
    }

    void goSnacks() {
        Intent i = new Intent(this, SnacksActivity.class);
        i.putExtra("movieName", movieName);
        i.putExtra("seatCount", selectedSeats);
        i.putExtra("ticketTotal", selectedSeats * seatPrice);
        startActivity(i);
    }

    void goSummary(int snacksTotal) {
        Intent i = new Intent(this, TicketSummaryActivity.class);
        i.putExtra("movieName", movieName);
        i.putExtra("seatCount", selectedSeats);
        i.putExtra("ticketTotal", selectedSeats * seatPrice);
        i.putExtra("snacksTotal", snacksTotal);
        startActivity(i);
    }
}
