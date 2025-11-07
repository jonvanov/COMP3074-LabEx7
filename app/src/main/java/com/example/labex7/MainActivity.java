package com.example.labex7;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {
    DBHelper dbHelper;
    ArrayAdapter<String> adapter;
    ArrayList<String> books;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        dbHelper = new DBHelper(this);
        Button btnAdd = findViewById(R.id.btnAdd);
        ListView listView = findViewById(R.id.listView);


        books = dbHelper.getAllBooks();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, books);
        listView.setAdapter(adapter);


        btnAdd.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, EditBookActivity.class)));


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
// Parse id from "<id>. Title - Author (Year)"
                String item = books.get(position);
                int bookId = Integer.parseInt(item.split("\\.")[0].trim());
                Intent intent = new Intent(MainActivity.this, EditBookActivity.class);
                intent.putExtra("book_id", bookId);
                startActivity(intent);
            }
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        books.clear();
        books.addAll(dbHelper.getAllBooks());
        adapter.notifyDataSetChanged();
    }
}