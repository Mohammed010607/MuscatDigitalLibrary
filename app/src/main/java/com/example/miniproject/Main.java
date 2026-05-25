package com.example.miniproject;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    DatabaseHelper db;
    EditText titleEdit, authorEdit, publisherEdit, bookIdEdit, yearEdit;
    Button insertBtn, updateBtn, deleteBtn, viewAllBtn, clearBtn, backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        setTitle("Muscat Digital Library - Management");
        db = new DatabaseHelper(this);

        bookIdEdit = findViewById(R.id.bookIdEdit);
        titleEdit = findViewById(R.id.titleEdit);
        authorEdit = findViewById(R.id.authorEdit);
        publisherEdit = findViewById(R.id.publisherEdit);
        yearEdit = findViewById(R.id.yearEdit);

        setFieldsEnabled(false);

        insertBtn = findViewById(R.id.insertBtn);
        updateBtn = findViewById(R.id.updateBtn);
        deleteBtn = findViewById(R.id.deleteBtn);
        viewAllBtn = findViewById(R.id.viewAllBtn);
        clearBtn = findViewById(R.id.clearBtn);
        backBtn = findViewById(R.id.backBtn);

        insertBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isInserted = db.insertBook(titleEdit.getText().toString(),
                        authorEdit.getText().toString(),
                        publisherEdit.getText().toString(),
                        yearEdit.getText().toString());
                if(isInserted)
                    Toast.makeText(Main.this, "Book Inserted", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(Main.this, "Insertion Failed", Toast.LENGTH_LONG).show();
            }
        });

        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isUpdate = db.updateBook(bookIdEdit.getText().toString(),
                        titleEdit.getText().toString(),
                        authorEdit.getText().toString(),
                        publisherEdit.getText().toString(),
                        yearEdit.getText().toString());
                if(isUpdate)
                    Toast.makeText(Main.this, "Book Updated", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(Main.this, "Update Failed", Toast.LENGTH_LONG).show();
            }
        });

        deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Integer deletedRows = db.deleteBook(bookIdEdit.getText().toString());
                if(deletedRows > 0)
                    Toast.makeText(Main.this, "Book Deleted", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(Main.this, "Deletion Failed", Toast.LENGTH_LONG).show();
            }});

        viewAllBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor res = db.getAllBooks();
                if(res.getCount() == 0) {
                    showMessage("Error", "No books found");
                    return;
                }

                StringBuilder buffer = new StringBuilder();
                while (res.moveToNext()) {
                    buffer.append("ID: ").append(res.getString(0)).append("\n");
                    buffer.append("Title: ").append(res.getString(1)).append("\n");
                    buffer.append("Author: ").append(res.getString(2)).append("\n");
                    buffer.append("Publisher: ").append(res.getString(3)).append("\n");
                    buffer.append("Year: ").append(res.getString(4)).append("\n\n");
                }
                showMessage("Book List", buffer.toString());
            }
        });

        clearBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setFieldsEnabled(true);
                bookIdEdit.setText("");
                titleEdit.setText("");
                authorEdit.setText("");
                publisherEdit.setText("");yearEdit.setText("");
            }
        });

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }});
    }
    private void setFieldsEnabled(boolean enabled) {
        bookIdEdit.setEnabled(enabled);
        titleEdit.setEnabled(enabled);
        authorEdit.setEnabled(enabled);
        publisherEdit.setEnabled(enabled);
        yearEdit.setEnabled(enabled);
    }
    public void showMessage(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }
}