package com.fortitude.shamsulkarim.ieltsfordory.adapters;

import android.content.Context;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.data.model.Word;

import java.util.List;

/**
 * Created by karim on 3/16/17.
 */

public class DisplayLearnedWordsAdapter extends RecyclerView.Adapter<DisplayLearnedWordsAdapter.DisplayLearnedWordsViewHolder>{

    final List<Word> words;
    final Context ctx;
    final String color;

    public DisplayLearnedWordsAdapter(Context ctx, List<Word> words, String color){

        this.ctx = ctx;
        this.words = words;
        this.color = color;

    }

    @NonNull
    @Override
    public DisplayLearnedWordsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.display_learned_words_row,parent,false);

        return new DisplayLearnedWordsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DisplayLearnedWordsViewHolder holder, int position) {

        Word word = words.get(position);

        holder.background.setBackgroundColor(Color.parseColor(color));

        holder.word.setText(word.getWord());

    }

    @Override
    public int getItemCount() {
        return words.size();
    }

    static class DisplayLearnedWordsViewHolder extends RecyclerView.ViewHolder{

        final TextView word;
        final TextView translation;
        final ImageView background;

        public DisplayLearnedWordsViewHolder(View itemView) {
            super(itemView);

            background = itemView.findViewById(R.id.word_background_display_learned_words);
            word = itemView.findViewById(R.id.word_display_learned_words);
            translation = itemView.findViewById(R.id.translation_display_learned_words);
        }
    }
}
