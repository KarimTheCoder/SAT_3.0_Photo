package com.fortitude.shamsulkarim.ieltsfordory.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.speech.tts.TextToSpeech;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.data.model.Word;
import com.fortitude.shamsulkarim.ieltsfordory.data.databases.AdvancedWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.data.databases.BeginnerWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.data.databases.IntermediatewordDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import mehdi.sakout.fancybuttons.FancyButton;

/**
 * Created by sk on 1/1/17.
 */

public class FavoriteRecyclerViewAdapter extends RecyclerView.Adapter<FavoriteRecyclerViewAdapter.WordViewHolder>  implements Filterable {


    final List<Boolean> isFav = new ArrayList<>();
    List<Word> words;
    final List<Word> filterList;
    CustomFilterFavorite filter;
    final Context context;
    final AdvancedWordDatabase aDb;
    final BeginnerWordDatabase bDb;
    final IntermediatewordDatabase iDb;
    final SharedPreferences sp;
    final int languageId;
    int favoriteCount;
    final String[] languageName = {"","spanish","hindi","bengali"};


    public FavoriteRecyclerViewAdapter(Context context, List<Word> words) {
        this.context = context;

        this.words = words;
        this.filterList = words;

        sp = context.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        if(!sp.contains("favoriteCountProfile")){

            sp.edit().putInt("favoriteCountProfile",0).apply();


        }else {

            favoriteCount = sp.getInt("favoriteCountProfile",0);

        }

        languageId =sp.getInt("language",0);
        aDb = new AdvancedWordDatabase(context);
        bDb = new BeginnerWordDatabase(context);
        iDb = new IntermediatewordDatabase(context);


        addFav();
    }



    private void addFav(){

        for(int i = 0; i < words.size(); i++){

            isFav.add(true);



        }



    }


    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if(languageId >= 1){

            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_view_favorite_two_language,parent,false);

        }else {

            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_view_favorite_one_language,parent,false);
        }


        return new WordViewHolder(view);
    }




    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {

        Word word = words.get(position);

        if(isFav.get(position)){


            holder.favorite.setIconResource(R.drawable.favorite_icon_active);
        }else {
         holder.favorite.setIconResource(R.drawable.favorite_icon);


        }

        if(languageId == 1){


            holder.secondLanguageName.setText(languageName[1]);
        }

        if(languageId == 2){


            holder.secondLanguageName.setText(languageName[2]);
        }

        if(languageId == 3){


            holder.secondLanguageName.setText(languageName[3]);
        }




        if(languageId >= 1){

            holder.translationView.setText(word.getTranslation());
            holder.secondTranslation.setText(word.getExtra());


        }else {

            holder.translationView.setText(word.getTranslation());
        }

        holder.wordView.setText(word.getPronun());

        holder.grammarView.setText(word.getGrammar());
        holder.exampleView1.setText(word.getExample1());
        holder.exampleView2.setText(word.getExample2());
        holder.exampleView3.setText(word.getExample3());


    }


    @Override
    public int getItemCount() {
        return words.size();
    }

    @Override
    public Filter getFilter() {
        if(filter==null)
        {
            filter=new CustomFilterFavorite(filterList,this);
        }

        return filter;
    }


    class WordViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, TextToSpeech.OnInitListener{

        final TextView wordView;
        final TextView translationView;
        final TextView grammarView;
        final TextView exampleView1;
        final TextView exampleView2;
        final TextView exampleView3;
        final TextView secondLanguageName;
        final TextView secondTranslation;
        final FancyButton favorite;
        final FancyButton speaker;
        final TextToSpeech tts;
        final CardView cardView;


        public WordViewHolder(View itemView) {
            super(itemView);
            tts = new TextToSpeech(itemView.getContext(), this);

            //englishLanguage = (TextView)itemView.findViewById(R.id.favorite_second_language);
            secondLanguageName = itemView.findViewById(R.id.favorite_second_language2);
            secondTranslation = itemView.findViewById(R.id.favorite_second_translation);
            wordView = itemView.findViewById(R.id.favorite_card_word);
            translationView = itemView.findViewById(R.id.favorite_card_translation);
            grammarView = itemView.findViewById(R.id.favorite_card_grammar);

            exampleView1 = itemView.findViewById(R.id.favorite_card_example1);
            exampleView2 = itemView.findViewById(R.id.favorite_card_example2);
            exampleView3 = itemView.findViewById(R.id.favorite_card_example3);
            speaker = itemView.findViewById(R.id.favorite_speaker);
            cardView = itemView.findViewById(R.id.recycler_view_card);
            cardView.setPreventCornerOverlap(false);

            favorite = itemView.findViewById(R.id.favorite_favorite);
            favorite.setOnClickListener(this);
            speaker.setOnClickListener(this);

        }

        @Override
        public void onClick(View view) {




           // Toast.makeText(view.getContext(),"level: "+words.get(getAdapterPosition()).level+ "DatabasePosition: "+words.get(getAdapterPosition()).databasePosition,Toast.LENGTH_SHORT).show();

            if( view == speaker){

                String word = words.get(getBindingAdapterPosition()).getWord();
                tts.setLanguage(Locale.US);
                tts.speak(word, TextToSpeech.QUEUE_ADD, null, null);


            }

            if(view.getId() == R.id.favorite_favorite){


                if(favorite.getTag() == null){

                    favorite.setIconResource(R.drawable.ic_favorite);
                    favorite.setTag(R.drawable.ic_favorite);
                    isFav.set(getBindingAdapterPosition(),false);


                    if(favoriteCount > 0){

                        favoriteCount--;
                        sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();

                    }

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("beginner")){

                        bDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"False");

                    }

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("intermediate")){
                        iDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"False");

                    }

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("advance")){

                        aDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"False");


                    }





                }else {
                    favoriteCount++;
                    sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();


                    isFav.set(getBindingAdapterPosition(),true);
                    favorite.setIconResource(R.drawable.favorite_card_view);
                    favorite.setTag(null);

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("beginner")){

                        bDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"True");
                    }

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("interediate")){
                        iDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"True");

                    }

                    if(words.get(getBindingAdapterPosition()).level.equalsIgnoreCase("advance")){

                        aDb.updateFav(String.valueOf(words.get(getBindingAdapterPosition()).databasePosition),"True");


                    }

                }




            }
        }

        @Override
        public void onInit(int status) {

        }
    }





}
