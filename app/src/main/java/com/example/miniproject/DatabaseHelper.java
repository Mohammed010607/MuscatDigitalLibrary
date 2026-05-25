package com.example.miniproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "MuscatLibrary.db";
    public static final String TABLE_BOOKS = "books";
    public static final String COL_BOOK_ID = "ID";
    public static final String COL_BOOK_TITLE = "TITLE";
    public static final String COL_BOOK_AUTHOR = "AUTHOR";
    public static final String COL_BOOK_PUBLISHER = "PUBLISHER";
    public static final String COL_BOOK_YEAR = "YEAR";
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "ID";
    public static final String COL_USER_EMAIL = "EMAIL";
    public static final String COL_USER_PASSWORD = "PASSWORD";
    public static final String TABLE_TRANSACTIONS = "transactions";
    public static final String COL_TRANS_ID = "ID";
    public static final String COL_TRANS_BOOK_ID = "BOOK_ID";
    public static final String COL_TRANS_USER_EMAIL = "USER_EMAIL";
    public static final String COL_TRANS_DATE = "BORROW_DATE";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table " + TABLE_BOOKS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, TITLE TEXT, AUTHOR TEXT, PUBLISHER TEXT, YEAR TEXT)");
        db.execSQL("create table " + TABLE_USERS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, EMAIL TEXT, PASSWORD TEXT)");
        db.execSQL("create table " + TABLE_TRANSACTIONS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, BOOK_ID INTEGER, USER_EMAIL TEXT, BORROW_DATE TEXT)");
        
        db.execSQL("INSERT INTO " + TABLE_BOOKS + " (TITLE, AUTHOR, PUBLISHER, YEAR) VALUES ('Atomic Habits', 'James Clear', 'Avery', '2018')");
        db.execSQL("INSERT INTO " + TABLE_BOOKS + " (TITLE, AUTHOR, PUBLISHER, YEAR) VALUES ('1984', 'George Orwell', 'Secker & Warburg', '1949')");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSACTIONS);
        onCreate(db);
    }

    public boolean insertBook(String title, String author, String publisher, String year) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_BOOK_TITLE, title);
        contentValues.put(COL_BOOK_AUTHOR, author);
        contentValues.put(COL_BOOK_PUBLISHER, publisher);
        contentValues.put(COL_BOOK_YEAR, year);
        long result = db.insert(TABLE_BOOKS, null, contentValues);
        return result != -1;
    }
    public boolean updateBook(String id, String title, String author, String publisher, String year) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_BOOK_TITLE, title);
        contentValues.put(COL_BOOK_AUTHOR, author);
        contentValues.put(COL_BOOK_PUBLISHER, publisher);
        contentValues.put(COL_BOOK_YEAR, year);
        int result = db.update(TABLE_BOOKS, contentValues, "ID=?", new String[]{id});
        return result > 0;
    }
    public Integer deleteBook(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_BOOKS, "ID=?", new String[]{id});
    }

    public Cursor getAllBooks() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("select * from " + TABLE_BOOKS, null);
    }

    public Cursor searchBook(String title) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("select * from " + TABLE_BOOKS + " WHERE TITLE LIKE ?", new String[]{"%" + title + "%"});
    }
    public boolean borrowBook(int bookId, String userEmail, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_TRANS_BOOK_ID, bookId);
        contentValues.put(COL_TRANS_USER_EMAIL, userEmail);
        contentValues.put(COL_TRANS_DATE, date);
        long result = db.insert(TABLE_TRANSACTIONS, null, contentValues);
        return result != -1;
    }

    public Cursor getBorrowedBooks(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT b.TITLE, t.BORROW_DATE FROM " + TABLE_BOOKS + " b " +
                       "JOIN " + TABLE_TRANSACTIONS + " t ON b.ID = t.BOOK_ID " +
                       "WHERE t.USER_EMAIL = ?";
        return db.rawQuery(query, new String[]{userEmail});
    }
}