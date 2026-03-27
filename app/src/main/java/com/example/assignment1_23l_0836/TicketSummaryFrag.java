package com.example.assignment1_23l_0836;

import android.content.*;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class TicketSummaryFragment extends Fragment {

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b){
        View v=i.inflate(R.layout.fragment_ticket,c,false);

        TextView t=v.findViewById(R.id.txt);

        String data="Movie: "+MainActivity.movieName+
                "\nSeats: "+MainActivity.seats+
                "\nTotal: "+MainActivity.total;

        t.setText(data);

        SharedPreferences sp=getActivity().getSharedPreferences("sp",0);
        sp.edit().putString("data",data).apply();

        return v;
    }
}