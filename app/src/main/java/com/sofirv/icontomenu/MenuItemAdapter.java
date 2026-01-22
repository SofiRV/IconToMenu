package com.sofirv.icontomenu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MenuItemAdapter extends ArrayAdapter<MenuItem> {

    public MenuItemAdapter(Context context, ArrayList<MenuItem> trainings) {
        super(context, 0, trainings);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // 1. Get current data object
        MenuItem currentMenuItem = getItem(position);

        // 2. Inflate view if necessary
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_menu_item, parent, false);
        }

        // 3. Bind UI elements (Updated IDs to English)
        ImageView imgIcon = convertView.findViewById(R.id.imgItemIcon);
        TextView txtDescription = convertView.findViewById(R.id.txtItemDescription);

        // 4. Populate data
        if (currentMenuItem != null) {
            txtDescription.setText(currentMenuItem.getDescription());
            imgIcon.setImageResource(currentMenuItem.getImageResId());
        }

        return convertView;
    }
}