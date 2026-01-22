package com.sofirv.icontomenu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 1. Inflate Layout
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        // 2. UI References (Updated IDs to English)
        TextView txtTitle = view.findViewById(R.id.txtDetailTitle);

        // 3. Get Data from Arguments
        // Note: Keys must match those used in MainActivity ("TITLE", "DESCRIPTION", "IMAGE")
        Bundle args = getArguments();
        if (args != null) {
            String receivedTitle = args.getString("TITLE");

            // 4. Update UI
            try {
                assert receivedTitle != null;
                txtTitle.setText("You ordered a " + receivedTitle.toLowerCase());
            } catch (NullPointerException e) {
                System.err.println(e);
            }

        }

        return view;
    }
}
