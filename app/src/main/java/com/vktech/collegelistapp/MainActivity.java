package com.vktech.collegelistapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText nameInput, locationInput;
    Button addButton;
    RecyclerView recyclerView;
    CollegeAdapter adapter;
    ArrayList<College> collegeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.editTextName);
        locationInput = findViewById(R.id.editTextLocation);
        addButton = findViewById(R.id.buttonAdd);
        recyclerView = findViewById(R.id.recyclerView);

        collegeList = new ArrayList<>();
        adapter = new CollegeAdapter(this, collegeList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString();
                String location = locationInput.getText().toString();

                if (!name.isEmpty() && !location.isEmpty()) {
                    collegeList.add(new College(name, location));
                    adapter.notifyDataSetChanged();
                    nameInput.setText("");
                    locationInput.setText("");
                }
            }
        });
    }
}