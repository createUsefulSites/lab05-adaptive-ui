package ru.vuz.lab05resources;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

public class ResourceInfoActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resource_info);

        TextView titleTextView = findViewById(R.id.resources_title_text_view);
        TextView descriptionTextView = findViewById(R.id.resources_description_text_view);
        ListView resourceListView = findViewById(R.id.resource_list_view);
        Button backButton = findViewById(R.id.resources_back_button);

        titleTextView.setText(R.string.resources_screen_title);
        descriptionTextView.setText(R.string.resources_screen_description);
        resourceListView.setAdapter(
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        getResources().getStringArray(R.array.resource_checklist)
                )
        );
        backButton.setOnClickListener(view -> finish());
    }
}
