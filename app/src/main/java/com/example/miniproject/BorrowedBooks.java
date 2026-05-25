package com.example.miniproject;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class BorrowedBooks extends AppCompatActivity {

    private ListView borrowedBooksListView;
    private Button backButton;
    private DatabaseHelper db;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.borrowed_books);

        setTitle("Muscat Digital Library - My Books");
        db = new DatabaseHelper(this);
        userEmail = getIntent().getStringExtra("USER_EMAIL");

        borrowedBooksListView = findViewById(R.id.borrowedBooksListView);
        backButton = findViewById(R.id.backButton);

        loadBorrowedBooks();

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void loadBorrowedBooks() {
        ArrayList<BorrowedBookItem> items = new ArrayList<>();
        Cursor cursor = db.getBorrowedBooks(userEmail);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date today = new Date();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No borrowed books", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                String title = cursor.getString(0);
                String borrowDateStr = cursor.getString(1);
                
                String dueDateStr = "N/A";
                String lateFee = "0 OMR";
                
                try {
                    Date borrowDate = sdf.parse(borrowDateStr);
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(borrowDate);
                    cal.add(Calendar.DAY_OF_YEAR, 14);
                    Date dueDate = cal.getTime();
                    dueDateStr = sdf.format(dueDate);
                    
                    if (today.after(dueDate)) {
                        long fee = FeeCalculator.calculateLateFee(borrowDate, today);
                        lateFee = fee + " OMR";
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                items.add(new BorrowedBookItem(title, borrowDateStr, dueDateStr, lateFee));
            }
        }
        cursor.close();

        ArrayAdapter<BorrowedBookItem> adapter = new ArrayAdapter<BorrowedBookItem>(this, R.layout.item_book, items) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = getLayoutInflater().inflate(R.layout.item_book, parent, false);
                }
                
                BorrowedBookItem item = getItem(position);
                
                TextView title = convertView.findViewById(R.id.bookTitle);
                TextView borrowDate = convertView.findViewById(R.id.borrowDateText);
                TextView dueDate = convertView.findViewById(R.id.dueDateText);
                TextView lateFee = convertView.findViewById(R.id.lateFeeText);
                
                title.setText(item.title);
                borrowDate.setText("Borrowed: " + item.borrowDate);
                dueDate.setText("Due Date: " + item.dueDate);
                lateFee.setText("Late Fee: " + item.fee);
                
                return convertView;
            }
        };
        borrowedBooksListView.setAdapter(adapter);
    }

    private static class BorrowedBookItem {
        String title, borrowDate, dueDate, fee;
        BorrowedBookItem(String t, String bd, String dd, String f) {
            title = t; borrowDate = bd; dueDate = dd; fee = f;
        }
    }
}