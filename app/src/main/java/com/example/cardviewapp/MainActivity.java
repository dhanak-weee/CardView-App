package com.example.cardviewapp;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rv;
    CardAdapter adapter;
    List<CardModel> allCards = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // Add all cards
        allCards.add(new CardModel(
                "Android",
                "From Android Development",
                android.R.drawable.ic_menu_compass,
                Color.parseColor("#43A047"),
                Color.parseColor("#1B5E20"),
                new String[]{"Mobile", "SDK"}));

        allCards.add(new CardModel(
                "Java",
                "Core Programming Language",
                android.R.drawable.ic_menu_edit,
                Color.parseColor("#E53935"),
                Color.parseColor("#B71C1C"),
                new String[]{"OOP", "Backend"}));

        allCards.add(new CardModel(
                "CardView",
                "Modern UI Design",
                android.R.drawable.ic_menu_gallery,
                Color.parseColor("#1565C0"),
                Color.parseColor("#0D47A1"),
                new String[]{"UI", "Material"}));

        allCards.add(new CardModel(
                "RecyclerView",
                "Efficient List Rendering",
                android.R.drawable.ic_menu_agenda,
                Color.parseColor("#F57C00"),
                Color.parseColor("#E65100"),
                new String[]{"Adapter", "ViewHolder"}));

        allCards.add(new CardModel(
                "Kotlin",
                "Modern Android Language",
                android.R.drawable.ic_menu_send,
                Color.parseColor("#8E24AA"),
                Color.parseColor("#4A148C"),
                new String[]{"Concise", "Safe"}));

        allCards.add(new CardModel(
                "Firebase",
                "Backend as a Service",
                android.R.drawable.ic_menu_upload,
                Color.parseColor("#F4511E"),
                Color.parseColor("#BF360C"),
                new String[]{"Database", "Auth"}));

        // Set adapter
        adapter = new CardAdapter(this, new ArrayList<>(allCards));
        rv.setAdapter(adapter);

        // Search functionality
        EditText searchBar = findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                filterCards(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    // Filter cards based on search text
    private void filterCards(String query) {
        List<CardModel> filtered = new ArrayList<>();
        for (CardModel card : allCards) {
            if (card.title.toLowerCase()
                    .contains(query.toLowerCase())) {
                filtered.add(card);
            }
        }
        adapter = new CardAdapter(this, filtered);}
    }