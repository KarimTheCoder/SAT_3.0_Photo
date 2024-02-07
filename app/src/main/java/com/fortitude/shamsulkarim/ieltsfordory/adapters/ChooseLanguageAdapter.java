package com.fortitude.shamsulkarim.ieltsfordory.adapters;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.fortitude.shamsulkarim.ieltsfordory.data.model.Language;
import com.fortitude.shamsulkarim.ieltsfordory.ui.MainActivity;
import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.muddzdev.styleabletoastlibrary.StyleableToast;

import java.util.List;

/**
 * Created by karim on 9/12/17.
 */

public class ChooseLanguageAdapter extends RecyclerView.Adapter<ChooseLanguageAdapter.LanguageViewHolder>{

    final List<Language> languages;
    final Language language = new Language(0,0,"");

    public ChooseLanguageAdapter() {
        languages = language.getLanguages();

    }

    @NonNull
    @Override
    public LanguageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.language_row,parent,false);

        return new LanguageViewHolder(view);
    }



    @Override
    public void onBindViewHolder(LanguageViewHolder holder, int position) {


        Language language = languages.get(position);

        holder.flag.setImageResource(language.getImage());
        holder.languageName.setText(language.getName());

    }

    @Override
    public int getItemCount() {
        return languages.size();
    }

    public class LanguageViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

        final ImageView flag;
        final TextView languageName;
        final SharedPreferences sp;
        final Context ctx;

        public LanguageViewHolder(View itemView) {
            super(itemView);
            ctx= itemView.getContext();
            sp = ctx.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);

            flag = itemView.findViewById(R.id.flag);
            languageName = itemView.findViewById(R.id.language_name);

            flag.setOnClickListener(this);
            languageName.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {


            if(v == flag  || v == languageName){

                sp.edit().putInt("language",getBindingAdapterPosition()).apply();

                StyleableToast.makeText(ctx, languages.get(getBindingAdapterPosition()).getName()+" selected", 10, R.style.favorite).show();

                Handler handler = new Handler();

                handler.postDelayed(() -> ctx.startActivity(new Intent(ctx, MainActivity.class)),200L);



            }



        }
    }
}
