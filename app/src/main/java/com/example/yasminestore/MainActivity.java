package com.example.yasminestore;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SearchView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    SearchView searchView;
    LaptopAdapter adapter;
    List<Laptop> laptops;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = (ListView) findViewById(R.id.listViewLaptops);
        searchView = (SearchView) findViewById(R.id.searchView);

        laptops = new ArrayList<>();
        laptops.add(new Laptop("XPS 15", "Dell", "Productivity laptop", R.drawable.dell, 1499.99, 4.5f));
        laptops.add(new Laptop("MacBook Pro", "Apple", "Powerful Mac laptop", R.drawable.macbook, 1999.99, 4.8f));

        adapter = new LaptopAdapter(MainActivity.this, laptops);
        listView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return true;
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Laptop selectedLaptop = (Laptop) adapter.getItem(position);

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Confirm");
                builder.setMessage("Do you want to view details for " + selectedLaptop.getName() + "?");

                builder.setPositiveButton("Yes", (dialog, which) -> {
                    Intent intent = new Intent(MainActivity.this, LaptopDetails.class);
                    intent.putExtra("laptop", selectedLaptop);
                    startActivity(intent);
                });

                builder.setNegativeButton("No", null);
                builder.show();
            }
        });
    }
}
