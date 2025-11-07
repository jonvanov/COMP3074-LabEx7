package com.example.labex7;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class EditBookActivity extends AppCompatActivity {
    DBHelper dbHelper;
    EditText etTitle, etAuthor, etGenre, etYear;
    Button btnSave, btnDelete;
    int editingId = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_book);


        dbHelper = new DBHelper(this);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etGenre = findViewById(R.id.etGenre);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);


        editingId = getIntent().getIntExtra("book_id", -1);
        if (editingId != -1) {
            btnDelete.setVisibility(View.VISIBLE);
        }


        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            String genre = etGenre.getText().toString().trim();
            String yearStr = etYear.getText().toString().trim();
            if (title.isEmpty() || author.isEmpty() || genre.isEmpty() || yearStr.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            int year = Integer.parseInt(yearStr);


            if (editingId == -1) {
                dbHelper.insertBook(title, author, genre, year);
                Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.updateBook(editingId, title, author, genre, year);
                Toast.makeText(this, "Book updated", Toast.LENGTH_SHORT).show();
            }
            finish();
        });


        btnDelete.setOnClickListener(v -> {
            if (editingId != -1) {
                dbHelper.deleteBook(editingId);
                Toast.makeText(this, "Book deleted", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}