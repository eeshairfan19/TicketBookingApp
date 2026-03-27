package com.example.assignment1_23l_0836;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setupMovie(
                R.id.movie1Layout,
                R.id.title1,
                "Avengers: Endgame",
                "Action / Sci-Fi",
                R.drawable.avengers
        );

        setupMovie(
                R.id.movie2Layout,
                R.id.title2,
                "Interstellar",
                "Adventure / Drama",
                R.drawable.interstellar
        );

        setupMovie(
                R.id.movie3Layout,
                R.id.title3,
                "Joker",
                "Crime / Thriller",
                R.drawable.joker
        );
    }

    private void setupMovie(int layoutId, int titleId, String name, String genre, int imageRes) {

        View movieLayout = findViewById(layoutId);

        TextView title = movieLayout.findViewById(titleId);

        title.setText(name);

        movieLayout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, SeatSelectionActivity.class);
            intent.putExtra("movieName", name);
            intent.putExtra("moviePoster", imageRes);
            startActivity(intent);
        });
    }
}
