package ru.vuz.lab05resources;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String KEY_SELECTED_INDEX = "selectedBookIndex";

    private String[] bookTitles;
    private String[] bookAuthors;
    private String[] bookGenres;
    private String[] bookDescriptions;
    private int[] bookYears;
    private boolean[] bookAvailability;

    private int selectedBookIndex = 0;
    private TextView selectedBookTextView;
    private TextView resourceSummaryTextView;
    private ListView bookListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loadResources();

        selectedBookTextView = findViewById(R.id.first_activity_text_view);
        resourceSummaryTextView = findViewById(R.id.resource_summary_text_view);
        bookListView = findViewById(R.id.book_list_view);
        ImageView headerIconImageView = findViewById(R.id.header_icon_image_view);
        Button detailsButton = findViewById(R.id.details_button);
        Button resourceButton = findViewById(R.id.resources_button);
        Button onlineButton = findViewById(R.id.online_button);

        headerIconImageView.setImageResource(R.drawable.ic_library);
        bookListView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_activated_1, bookTitles));
        bookListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        bookListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedBookIndex = position;
            updateSelectedBook();
        });

        if (savedInstanceState != null) {
            selectedBookIndex = savedInstanceState.getInt(KEY_SELECTED_INDEX, 0);
        }

        selectedBookTextView.setOnClickListener(view -> moveToNextScreen());
        detailsButton.setOnClickListener(view -> moveToNextScreen());
        resourceButton.setOnClickListener(view -> startActivity(new Intent(this, ResourceInfoActivity.class)));
        onlineButton.setOnClickListener(view -> openBookInGoogleBooks());

        updateSelectedBook();
        resourceSummaryTextView.setText(getString(R.string.resource_summary));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_SELECTED_INDEX, selectedBookIndex);
    }

    private void loadResources() {
        bookTitles = getResources().getStringArray(R.array.book_titles);
        bookAuthors = getResources().getStringArray(R.array.book_authors);
        bookGenres = getResources().getStringArray(R.array.book_genres);
        bookDescriptions = getResources().getStringArray(R.array.book_descriptions);
        bookYears = getResources().getIntArray(R.array.book_years);
        bookAvailability = new boolean[] {true, true, false, true};
    }

    private void updateSelectedBook() {
        if (selectedBookIndex < 0 || selectedBookIndex >= bookTitles.length) {
            selectedBookIndex = 0;
        }
        bookListView.setItemChecked(selectedBookIndex, true);
        selectedBookTextView.setText(
                getString(
                        R.string.selected_book_template,
                        bookTitles[selectedBookIndex],
                        bookAuthors[selectedBookIndex],
                        bookGenres[selectedBookIndex]
                )
        );
    }

    private void moveToNextScreen() {
        Intent intent = new Intent(this, BookDetailsActivity.class);
        intent.putExtra(BookDetailsActivity.EXTRA_BOOK_TITLE, bookTitles[selectedBookIndex]);
        intent.putExtra(BookDetailsActivity.EXTRA_BOOK_AUTHOR, bookAuthors[selectedBookIndex]);
        intent.putExtra(BookDetailsActivity.EXTRA_BOOK_YEAR, bookYears[selectedBookIndex]);
        intent.putExtra(BookDetailsActivity.EXTRA_BOOK_AVAILABLE, bookAvailability[selectedBookIndex]);
        intent.putExtra(BookDetailsActivity.EXTRA_BOOK_DESCRIPTION, bookDescriptions[selectedBookIndex]);
        startActivity(intent);
    }

    private void openBookInGoogleBooks() {
        String query = bookTitles[selectedBookIndex] + " " + bookAuthors[selectedBookIndex];
        Uri uri = Uri.parse("https://books.google.com/books?q=" + Uri.encode(query));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        try {
            startActivity(Intent.createChooser(intent, getString(R.string.open_google_books)));
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, R.string.no_browser_found, Toast.LENGTH_SHORT).show();
        }
    }
}
