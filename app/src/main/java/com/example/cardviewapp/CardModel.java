package com.example.cardviewapp;

public class CardModel {

    String title, description;
    int iconRes, cardColor, cardColorDark;
    String[] tags;

    public CardModel(String title, String description,
                     int iconRes, int cardColor,
                     int cardColorDark, String[] tags) {
        this.title = title;
        this.description = description;
        this.iconRes = iconRes;
        this.cardColor = cardColor;
        this.cardColorDark = cardColorDark;
        this.tags = tags;
    }
}