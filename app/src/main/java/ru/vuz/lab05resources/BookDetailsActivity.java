package ru.vuz.lab05resources;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class BookDetailsActivity extends Activity {
    public static final String EXTRA_BOOK_TITLE = "ru.vuz.lab05resources.EXTRA_BOOK_TITLE";
    public static final String EXTRA_BOOK_AUTHOR = "ru.vuz.lab05resources.EXTRA_BOOK_AUTHOR";
    public static final String EXTRA_BOOK_YEAR = "ru.vuz.lab05resources.EXTRA_BOOK_YEAR";
    public static final String EXTRA_BOOK_AVAILABLE = "ru.vuz.lab05resources.EXTRA_BOOK_AVAILABLE";
    public static final String EXTRA_BOOK_DESCRIPTION = "ru.vuz.lab05resources.EXTRA_BOOK_DESCRIPTION";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        String title = getIntent().getStringExtra(EXTRA_BOOK_TITLE);
        String author = getIntent().getStringExtra(EXTRA_BOOK_AUTHOR);
        String description = getIntent().getStringExtra(EXTRA_BOOK_DESCRIPTION);
        int year = getIntent().getIntExtra(EXTRA_BOOK_YEAR, 0);
        boolean available = getIntent().getBooleanExtra(EXTRA_BOOK_AVAILABLE, false);

        ImageView bookIconImageView = findViewById(R.id.book_icon_image_view);
        TextView detailsTextView = findViewById(R.id.second_activity_text_view);
        TextView descriptionTextView = findViewById(R.id.book_description_text_view);
        Button backButton = findViewById(R.id.back_button);

        bookIconImageView.setImageResource(R.drawable.ic_book_stack);
        detailsTextView.setText(
                getString(
                        R.string.details_template,
                        title,
                        author,
                        year,
                        available ? getString(R.string.book_available) : getString(R.string.book_unavailable)
                )
        );
        descriptionTextView.setText(description);
        backButton.setOnClickListener(view -> finish());
    }
}
