package com.example.assignment1_23l_0836;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import java.util.*;

public class ComingSoonFrag extends Fragment {

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b){
        View v=i.inflate(R.layout.fragment_list,c,false);

        RecyclerView rv=v.findViewById(R.id.rv);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Movie> list=new ArrayList<>();
        list.add(new Movie("Dune 2","Sci-Fi",R.drawable.Dune2,true));
        list.add(new Movie("Joker 2","Drama",R.drawable.Joker2,true));
        list.add(new Movie("Flash","Action",R.drawable.Flash,true));

        rv.setAdapter(new MovieAdapter(list,(MainActivity)getActivity()));

        return v;
    }
}