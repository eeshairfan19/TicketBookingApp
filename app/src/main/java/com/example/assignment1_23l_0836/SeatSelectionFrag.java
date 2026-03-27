package com.example.assignment1_23l_0836;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class SeatSelectionFrag extends Fragment {

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b){
        View v=i.inflate(R.layout.fragment_seat_selection,c,false);

        Button b1=v.findViewById(R.id.b1);
        Button b2=v.findViewById(R.id.b2);

        if(MainActivity.isComingSoon){
            b1.setText("Coming Soon");
            b1.setEnabled(false);

            b2.setText("Watch Trailer");
            b2.setOnClickListener(x->startActivity(
                    new android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse("https://youtube.com")
                    )));
        } else {
            b1.setText("Snacks");
            b2.setText("Book");

            b1.setOnClickListener(x->
                    ((MainActivity)getActivity()).loadFragment(new SnacksFrag()));

            b2.setOnClickListener(x->{
                Toast.makeText(getContext(),"Booking Confirmed!",Toast.LENGTH_SHORT).show();
                ((MainActivity)getActivity()).loadFragment(new TicketSummaryFragment());
            });
        }
        return v;
    }
}