package com.example.assignment1_23l_0836;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SnacksActivity extends AppCompatActivity {

    int popcorn = 0, nachos = 0, drink = 0, candy = 0;
    int pricePop = 300, priceNachos = 350, priceDrink = 200, priceCandy = 150;

    TextView totalText;

    String movieName;
    int seatCount, ticketTotal;

    TextView popcornQty, nachosQty, drinkQty, candyQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_snacks);

        movieName = getIntent().getStringExtra("movieName");
        seatCount = getIntent().getIntExtra("seatCount", 0);
        ticketTotal = getIntent().getIntExtra("ticketTotal", 0);

        totalText = findViewById(R.id.snackTotalText);
        popcornQty = findViewById(R.id.popcornQty);
        nachosQty = findViewById(R.id.nachosQty);
        drinkQty = findViewById(R.id.drinkQty);
        candyQty = findViewById(R.id.candyQty);
        setupPopCornButtons();
        setupNachosButtons();
        setupDrinkButtons();
        setupCandyButtons();
    }

    void setupPopCornButtons() {
        findViewById(R.id.popcornPlus).setOnClickListener(v -> change(() -> popcorn++, pricePop));
        findViewById(R.id.popcornMinus).setOnClickListener(v -> change(() -> { if(popcorn>0) popcorn--; }, pricePop));

        findViewById(R.id.btnConfirm).setOnClickListener(v -> confirm());
    }
    void setupNachosButtons() {
        findViewById(R.id.nachosPlus).setOnClickListener(v -> change(() -> nachos++, priceNachos));
        findViewById(R.id.nachosMinus).setOnClickListener(v -> change(() -> { if(nachos>0) nachos--; }, priceNachos));

        findViewById(R.id.btnConfirm).setOnClickListener(v -> confirm());
    }
    void setupDrinkButtons() {
        findViewById(R.id.drinkPlus).setOnClickListener(v -> change(() -> drink++, priceDrink));
        findViewById(R.id.drinkMinus).setOnClickListener(v -> change(() -> { if(drink>0) drink--; }, priceDrink));

        findViewById(R.id.btnConfirm).setOnClickListener(v -> confirm());
    }
    void setupCandyButtons() {
        findViewById(R.id.candyPlus).setOnClickListener(v -> change(() -> candy++, priceCandy));
        findViewById(R.id.candyMinus).setOnClickListener(v -> change(() -> { if(candy>0) candy--; }, priceCandy));

        findViewById(R.id.btnConfirm).setOnClickListener(v -> confirm());
    }
    void change(Runnable action, int price) {
        action.run();
        updateTotal();
    }

    void updateTotal() {
        int total = popcorn*pricePop + nachos*priceNachos +
                drink*priceDrink + candy*priceCandy;

        totalText.setText("Snacks: Rs " + total);


        popcornQty.setText(String.valueOf(popcorn));
        nachosQty.setText(String.valueOf(nachos));
        drinkQty.setText(String.valueOf(drink));
        candyQty.setText(String.valueOf(candy));
    }

    void confirm() {
        int snacksTotal = popcorn*pricePop + nachos*priceNachos +
                drink*priceDrink + candy*priceCandy;

        Intent i = new Intent(this, TicketSummaryActivity.class);
        i.putExtra("movieName", movieName);
        i.putExtra("seatCount", seatCount);
        i.putExtra("ticketTotal", ticketTotal);
        i.putExtra("snacksTotal", snacksTotal);
        startActivity(i);
    }
}
