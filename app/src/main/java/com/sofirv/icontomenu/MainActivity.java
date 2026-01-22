package com.sofirv.icontomenu;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements AddMenuItemDialog.AddMenuItemListener {

    private ArrayList<MenuItem> trainingList;
    private MenuItemAdapter adapter;
    private int selectedPosition = -1;

    // Keys for saving state
    private static final String KEY_LIST = "KEY_LIST";
    private static final String KEY_POSITION = "KEY_POSITION";

    // Keys for Fragment arguments
    public static final String KEY_TITLE = "TITLE";
    public static final String KEY_DESC = "DESCRIPTION";
    public static final String KEY_IMG = "IMAGE";

    // Array of available image resources for new entries
    private final int[] availableImages = {
            R.drawable.tiramisu,
            R.drawable.chocolate_cake,
            R.drawable.ice_cream,
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. DATA RECOVERY LOGIC ---
        if (savedInstanceState != null) {
            // Restore list and position after rotation
            trainingList = (ArrayList<MenuItem>) savedInstanceState.getSerializable(KEY_LIST);
            selectedPosition = savedInstanceState.getInt(KEY_POSITION, -1);
        } else {
            // First time load: Initialize base data
            trainingList = new ArrayList<>();
            trainingList.add(new MenuItem("Tiramisu", "Coffee tiramisu", R.drawable.tiramisu));
            trainingList.add(new MenuItem("Chocolate cake", "Fluffy chocolate cake", R.drawable.chocolate_cake));
            trainingList.add(new MenuItem("Ice cream", "Delicious ice cream", R.drawable.ice_cream));
        }

        // --- ADAPTER SETUP ---
        adapter = new MenuItemAdapter(this, trainingList);
        ListView listView = findViewById(R.id.listView); // Renamed ID in XML (pending)
        listView.setAdapter(adapter);

        // --- LISTENERS ---
        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            showDetail(position);
        });

        Button btnAction = findViewById(R.id.btnAction); // Renamed ID in XML (pending)
        if (btnAction != null) {
            btnAction.setOnClickListener(v -> {
                AddMenuItemDialog dialog = new AddMenuItemDialog();
                dialog.show(getSupportFragmentManager(), "AddDialog");
            });
        }

        // --- 2. RESTORE FRAGMENT IF NEEDED ---
        // If an item was selected, reload the fragment immediately (handles rotation)
        if (selectedPosition != -1) {
            if (selectedPosition < trainingList.size()) {
                showDetail(selectedPosition);
            }
        }
    }

    // --- 3. SAVE STATE BEFORE ROTATION ---
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        // Save the current selection and the full list (including new user entries)
        outState.putInt(KEY_POSITION, selectedPosition);
        outState.putSerializable(KEY_LIST, trainingList);
    }

    /**
     * Helper method to handle Fragment transactions.
     * Detects if we are in Landscape or Portrait mode based on container existence.
     */
    private void showDetail(int position) {
        MenuItem selectedMenuItem = trainingList.get(position);

        // Prepare Fragment
        DetailFragment fragment = new DetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_TITLE, selectedMenuItem.getTitle());
        bundle.putString(KEY_DESC, selectedMenuItem.getDescription());
        bundle.putInt(KEY_IMG, selectedMenuItem.getImageResId());
        fragment.setArguments(bundle);

        // Check for Landscape Container
        View landContainer = findViewById(R.id.detailContainerLand); // Renamed ID in XML (pending)

        if (landContainer != null) {
            // Landscape Mode: Update side fragment
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.detailContainerLand, fragment)
                    .commit();
        } else {
            // Portrait Mode: Replace main screen
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mainContainer, fragment) // Renamed ID in XML (pending)
                    .addToBackStack(null)
                    .commit();
        }
    }

    // --- INTERFACE IMPLEMENTATION ---
    @Override
    public void onMenuItemAdded(String title, String description) {
        // Pick random image
        int randomIndex = new Random().nextInt(availableImages.length);
        int randomImage = availableImages[randomIndex];

        // Create and add new object
        MenuItem newMenuItem = new MenuItem(title, description, randomImage);
        trainingList.add(newMenuItem);
        adapter.notifyDataSetChanged();
    }
}