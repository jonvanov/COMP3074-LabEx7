package com.example.labex7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;


import java.util.ArrayList;


public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "library.db";
    private static final int DB_VERSION = 1;


    public DBHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE books (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, author TEXT, genre TEXT, year INTEGER)");
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS books");
        onCreate(db);
    }


    public void insertBook(String title, String author, String genre, int year) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", title);
        cv.put("author", author);
        cv.put("genre", genre);
        cv.put("year", year);
        db.insert("books", null, cv);
        db.close();
    }


    public void updateBook(int id, String title, String author, String genre, int year) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", title);
        cv.put("author", author);
        cv.put("genre", genre);
        cv.put("year", year);
        db.update("books", cv, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }


    public void deleteBook(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("books", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }


    // Returns strings like "1. Title - Author (2020)" for easy ListView display + id parsing
    public ArrayList<String> getAllBooks() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, title, author, year FROM books ORDER BY title", null);
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String title = c.getString(1);
                String author = c.getString(2);
                int year = c.getInt(3);
                list.add(id + ". " + title + " - " + author + " (" + year + ")");
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }
}