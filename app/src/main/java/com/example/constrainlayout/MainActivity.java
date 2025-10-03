package com.example.constrainlayout;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        item item1 = new item("Buku", "buku mobile programming");
        item item2 = new item("Laptop", "laptop kuliah");
        item item3 = new item("Mouse", "Mouse kuliah");
        List<item> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);
        items.add(item3);

        itemAdapter itemAdapters = new itemAdapter(this, items);
        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(itemAdapters);
    }

}