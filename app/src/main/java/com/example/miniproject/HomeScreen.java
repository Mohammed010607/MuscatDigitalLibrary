package com.example.miniproject;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class HomeScreen extends AppCompatActivity {

    private ListView booksListView;
    private Button viewBorrowedButton, manageBooksButton, searchButton;
    private EditText searchEditText;
    private DatabaseHelper db;
    private ArrayList<String> bookList;
    private ArrayList<Integer> bookIds;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        setTitle("Muscat Digital Library - Home");
        db = new DatabaseHelper(this);
        userEmail = getIntent().getStringExtra("USER_EMAIL");

        booksListView = findViewById(R.id.booksListView);
        viewBorrowedButton = findViewById(R.id.viewBorrowedButton);
        manageBooksButton = findViewById(R.id.manageBooksButton);
        searchButton = findViewById(R.id.searchButton);
        searchEditText = findViewById(R.id.searchEditText);

        loadBooks("");

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadBooks(searchEditText.getText().toString());
            }
        });

        booksListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                int bookId = bookIds.get(position);
                String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                if (db.borrowBook(bookId, userEmail, date)) {
                    Toast.makeText(HomeScreen.this, "Book Borrowed!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        viewBorrowedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeScreen.this, BorrowedBooks.class);
                intent.putExtra("USER_EMAIL", userEmail);
                startActivity(intent);
            }
        });

        manageBooksButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeScreen.this, Main.class));
            }
        });
    }

    private void loadBooks(String query) {
        bookList = new ArrayList<>();
        bookIds = new ArrayList<>();
        Cursor cursor;
        if (query.isEmpty()) {
            cursor = db.getAllBooks();
        } else {
            cursor = db.searchBook(query);
        }

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No books found", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                bookIds.add(cursor.getInt(0));
                bookList.add(cursor.getString(1) + " by " + cursor.getString(2));
            }
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, bookList);
        booksListView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks("");
    }
}