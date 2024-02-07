package com.fortitude.shamsulkarim.ieltsfordory.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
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
 * Created by sk on 12/30/16.
 */

public class WordRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {
    ArrayList<Object> words;
    final ArrayList<Object> filterList;
    CustomFilter filter;
    final List<String> beginnerFav = new ArrayList<>();
    final Context context;
    final static int WORD_VIEW_TYPE = 0;
    final static int AD_VIEW_TYPE = 1;
    final SharedPreferences sp;
    final String[] languageName = {"","spanish","hindi","bengali"};
    final int languageId;
    int favoriteCount;
    boolean connected = false;
    final int favoriteLevel;

    final BeginnerWordDatabase beginnerDatabase;
    final IntermediatewordDatabase intermediatDatabase;
    final AdvancedWordDatabase advancedDatabase;

    public WordRecyclerViewAdapter(Context context, ArrayList<Object> words) {
        this.context = context;

        sp = context.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        favoriteLevel = sp.getInt("prevWordSelection",0);

        if(!sp.contains("favoriteCountProfile")){

            sp.edit().putInt("favoriteCountProfile",0).apply();


        }else {

            favoriteCount = sp.getInt("favoriteCountProfile",0);

        }

        languageId = sp.getInt("language",0);
        beginnerDatabase = new BeginnerWordDatabase(context);
        intermediatDatabase = new IntermediatewordDatabase(context);
        advancedDatabase = new AdvancedWordDatabase(context);
        favoriteWordChecker();
        this.words = words;
        this.filterList = words;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;

        switch (viewType){


            case WORD_VIEW_TYPE:
                if(languageId == 0){
                    view = LayoutInflater.from(parent.getContext()).inflate(R.layout.one_language,parent,false);
                }else {

                    view = LayoutInflater.from(parent.getContext()).inflate(R.layout.second_language,parent,false);
                }
                return new WordViewHolder(view);

            case AD_VIEW_TYPE:

                default:
                    View ad = LayoutInflater.from(parent.getContext()).inflate(R.layout.native_ad_layout,parent,false);
                    return new NativeExpressAdViewHolder(ad);

        }







    }



    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {


        int viewType = getItemViewType(position);

        switch (viewType){

            case WORD_VIEW_TYPE:
//
                Word word = (Word) words.get(position);
                WordViewHolder wordViewHolder = (WordViewHolder)holder;


                if(word.getFavNum() == 1){

                    wordViewHolder.favorite.setIconResource(R.drawable.favorite_icon_active);

                }else {

                    wordViewHolder.favorite.setIconResource(R.drawable.favorite_icon);

                }
//                //------------------------------------------------------------
//
                if(languageId>= 1){

                    wordViewHolder.translationView.setText(word.getTranslation());
                    wordViewHolder.secondTranslation.setText(word.getExtra());
                }else{

                    wordViewHolder.translationView.setText(word.getTranslation());
                }
                if(languageId == 1){


                    wordViewHolder.secondLanguage.setText(languageName[1]);
                }

                if(languageId == 2){


                    wordViewHolder.secondLanguage.setText(languageName[2]);
                }
                if(languageId == 3){


                    wordViewHolder.secondLanguage.setText(languageName[3]);
                }


                wordViewHolder.wordView.setText(word.getPronun());
                wordViewHolder.grammarView.setText(word.getGrammar());
                wordViewHolder.exampleView1.setText(word.getExample1());

                break;

            case AD_VIEW_TYPE:

                default:

        }





    }

    private void favoriteWordChecker(){



        beginnerFav.clear();


        if( favoriteLevel == 0){
            Cursor beginnerRes = beginnerDatabase.getData();


            while (beginnerRes.moveToNext()){

                beginnerFav.add(beginnerRes.getString(2));

            }
        }

        if( favoriteLevel == 1){

            Cursor beginnerRes = intermediatDatabase.getData();


            while (beginnerRes.moveToNext()){

                beginnerFav.add(beginnerRes.getString(2));

            }
        }

        if( favoriteLevel == 2){

                Cursor beginnerRes = advancedDatabase.getData();


                while (beginnerRes.moveToNext()){

                    beginnerFav.add(beginnerRes.getString(2));


            }
        }



    }


    public int getItemViewType(int position) {

//        if(connected){
//            return (position %12 == 0)? AD_VIEW_TYPE: WORD_VIEW_TYPE;
//        }else {



            return WORD_VIEW_TYPE;
//        }

    }

    @Override
    public int getItemCount() {
        return words.size();
    }

    @Override
    public Filter getFilter() {
        if(filter==null)
        {
            filter=new CustomFilter(filterList,this);
        }

        return filter;
    }

//------------------- INNER CLASS--------------------------------------------------------------

    class WordViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, TextToSpeech.OnInitListener{




       final TextView wordView;
        final TextView translationView;
        final TextView grammarView;
        final TextView exampleView1;
        final TextView secondTranslation;
        final TextView secondLanguage;
        final TextView englishLanguage;
        final FancyButton favorite;
        final FancyButton speaker;
        final TextToSpeech tts;
        final CardView cardView;


        public WordViewHolder(View itemView) {
            super(itemView);


            Typeface ABeeZee = Typeface.createFromAsset(itemView.getContext().getAssets(),"fonts/ABeeZee-Regular.ttf");
            Typeface ABeeZeeItalic  = Typeface.createFromAsset(itemView.getContext().getAssets(),"fonts/ABeeZee-Italic.ttf");

            englishLanguage = itemView.findViewById(R.id.card_language);
            wordView = itemView.findViewById(R.id.favorite_card_word);
            translationView = itemView.findViewById(R.id.favorite_card_translation);
            grammarView = itemView.findViewById(R.id.card_grammar);
            exampleView1 = itemView.findViewById(R.id.card_example1);
            secondTranslation = itemView.findViewById(R.id.card_translation_extra);
            secondLanguage = itemView.findViewById(R.id.card_language_extra);
            speaker = itemView.findViewById(R.id.favorite_speaker);
            cardView = itemView.findViewById(R.id.recycler_view_card);
            cardView.setPreventCornerOverlap(false);
            tts = new TextToSpeech(itemView.getContext(), this);

            if(languageId == 1){
                secondLanguage.setTypeface(ABeeZeeItalic);
                englishLanguage.setTypeface(ABeeZeeItalic);
                secondTranslation.setTypeface(ABeeZee);
            }



            favorite = itemView.findViewById(R.id.favorite);
            favorite.setIconResource(R.drawable.favorite_icon);
            favorite.setTag(null);

            favorite.setOnClickListener(this);
            speaker.setOnClickListener(this);

        }

        @Override
        public void onClick(View view) {

            int position = 1+getBindingAdapterPosition();
            Word word = (Word) words.get(getBindingAdapterPosition());
            int wordPos = 1+word.getNumber();
            int listPos = word.getNumber();

            if(view == speaker){


                String wordtext = ((Word) words.get(getBindingAdapterPosition())).getWord();
                tts.setLanguage(Locale.US);
                tts.speak(wordtext, TextToSpeech.QUEUE_ADD, null, null);
            }


            if(view.getId() == R.id.favorite){

                if(favorite.getTag() == null){

                    favoriteCount++;
                    sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();

                    beginnerFav.set(listPos,"True");

                    if(favoriteLevel == 0){
                        beginnerDatabase.updateFav(String.valueOf(wordPos),"True");
                    }
                    if( favoriteLevel == 1){
                        intermediatDatabase.updateFav(String.valueOf(wordPos),"True");
                    }
                    if( favoriteLevel == 2){
                        advancedDatabase.updateFav(String.valueOf(wordPos),"True");
                    }
                    favorite.setIconResource(R.drawable.favorite_icon_active);
                    favorite.setTag(R.drawable.favorite_icon_active);

                }
                else {

                    if(favoriteCount > 0){

                        favoriteCount--;
                        sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();

                    }
                    beginnerFav.set(listPos,"False");

                    if(favoriteLevel == 0){
                        beginnerDatabase.updateFav(String.valueOf(wordPos),"False");
                    }
                    if( favoriteLevel == 1){
                        intermediatDatabase.updateFav(String.valueOf(wordPos),"False");
                    }
                    if( favoriteLevel == 2){
                        advancedDatabase.updateFav(String.valueOf(wordPos),"False");
                    }
                    favorite.setIconResource(R.drawable.favorite_icon);
                    favorite.setTag(null);


                }




            }



        }

        @Override
        public void onInit(int status) {

        }
    }

    // Native Express ad ----------------------------------------------------------------------------


    public static class NativeExpressAdViewHolder extends RecyclerView.ViewHolder{


        public NativeExpressAdViewHolder(View itemView) {
            super(itemView);
        }
    }

}
