package com.example.assignment1_23l_0836;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import java.util.*;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {

    List<Movie> list;
    MainActivity activity;

    public MovieAdapter(List<Movie> list, MainActivity activity){
        this.list = list;
        this.activity = activity;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, genre;
        Button book;

        public ViewHolder(View v){
            super(v);
            img = v.findViewById(R.id.img);
            name = v.findViewById(R.id.name);
            genre = v.findViewById(R.id.genre);
            book = v.findViewById(R.id.book);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup p, int v){
        return new ViewHolder(LayoutInflater.from(p.getContext())
                .inflate(R.layout.item_movie,p,false));
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int i){
        Movie m = list.get(i);
        h.name.setText(m.name);
        h.genre.setText(m.genre);
        h.img.setImageResource(m.image);

        h.book.setOnClickListener(v -> {
            MainActivity.selectedMovieName = m.name;
            MainActivity.isComingSoon = m.isComingSoon;

            activity.loadFragment(new SeatSelectionFragment());
        });
    }

    @Override
    public int getItemCount(){ return list.size(); }
}