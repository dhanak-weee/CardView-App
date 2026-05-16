package com.example.cardviewapp;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.ViewHolder> {

    List<CardModel> list;
    Context context;

    public CardAdapter(Context context, List<CardModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.card_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CardModel model = list.get(position);

        // Set title and description
        holder.title.setText(model.title);
        holder.desc.setText(model.description);

        // Set icon
        holder.icon.setImageResource(model.iconRes);

        // Set gradient background
        GradientDrawable gradient = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{model.cardColor, model.cardColorDark}
        );
        gradient.setCornerRadius(50f);
        holder.bg.setBackground(gradient);

        // Add tags/chips dynamically
        holder.tagsLayout.removeAllViews();
        for (String tag : model.tags) {
            TextView chip = new TextView(context);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMarginEnd(8);
            chip.setLayoutParams(params);
            chip.setText(tag);
            chip.setTextSize(10f);
            chip.setTextColor(0xFFFFFFFF);
            chip.setPadding(16, 4, 16, 4);
            chip.setBackground(createChipBackground());
            holder.tagsLayout.addView(chip);
        }
    }

    // Creates rounded chip background
    private GradientDrawable createChipBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setCornerRadius(40f);
        drawable.setColor(0x33FFFFFF);
        return drawable;
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView icon;
        LinearLayout bg, tagsLayout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title      = itemView.findViewById(R.id.cardTitle);
            desc       = itemView.findViewById(R.id.cardDesc);
            icon       = itemView.findViewById(R.id.cardIcon);
            bg         = itemView.findViewById(R.id.cardBg);
            tagsLayout = itemView.findViewById(R.id.tagsLayout);
        }
    }
}