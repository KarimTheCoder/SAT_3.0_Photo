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

import com.fortitude.shamsulkarim.ieltsfordory.data.databases.IntermediatewordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.data.model.Word;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import mehdi.sakout.fancybuttons.FancyButton;

/**
 * Created by sk on 1/3/17.
 */

public class IntermediateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    private final List<String> isFav = new ArrayList<>();
    public ArrayList<Object> words;
    public final ArrayList<Object> filterList;
    CustomFilterIntermediate filter;
    final Context context;
    final IntermediatewordDatabase db;
    final static int WORD_VIEW_TYPE = 0;
    final static int AD_VIEW_TYPE = 1;
    final SharedPreferences sp;
    boolean connected;
    final String[] languageName = {"","spanish","hindi","bengali"};
    final int languageId;
    int favoriteCount;



    public IntermediateAdapter(Context context, ArrayList<Object> words) {
        this.context = context;
        this.words = words;
        this.filterList = words;
        sp = context.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);

        if(!sp.contains("favoriteCountProfile")){

            sp.edit().putInt("favoriteCountProfile",0).apply();


        }else {

            favoriteCount = sp.getInt("favoriteCountProfile",0);

        }

        languageId = sp.getInt("language",0);



        db = new IntermediatewordDatabase(context);
        favoriteWordChecker();
    }



    private void favoriteWordChecker(){

        isFav.clear();
        Cursor res = db.getData();


        while (res.moveToNext()){

            isFav.add(res.getString(2));

        }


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




    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        int viewType = getItemViewType(position);



        switch (viewType){

            case WORD_VIEW_TYPE:

                Word word = (Word) words.get(position);
                WordViewHolder wordViewHolder = (WordViewHolder)holder;


                if(word.getFavNum() == 1){

                    wordViewHolder.favorite.setIconResource(R.drawable.favorite_card_view);

                }else {

                    wordViewHolder.favorite.setIconResource(R.drawable.ic_favorite);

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

                if(languageId>= 1){

                    wordViewHolder.translationView.setText(word.getTranslation());
                    wordViewHolder.secondTranslation.setText(word.getExtra());
                }else{

                    wordViewHolder.translationView.setText(word.getTranslation());
                }





                wordViewHolder.translationView.setText(word.getTranslation());


                wordViewHolder.wordView.setText(word.getWord());

                wordViewHolder.grammarView.setText(word.getGrammar());
                wordViewHolder.pronunciationView.setText(word.getPronun());
                wordViewHolder.exampleView1.setText(word.getExample1());
                break;


            case AD_VIEW_TYPE:

                default:

                NativeExpressAdViewHolder nativeExpressHolder =
                        (NativeExpressAdViewHolder) holder;
                ViewGroup adCardView = (ViewGroup) nativeExpressHolder.itemView;

                if (adCardView.getChildCount() > 0) {
                    adCardView.removeAllViews();
                }


        }




    }


    public int getItemViewType(int position) {

        if(connected){
            return (position %12 == 0)? AD_VIEW_TYPE: WORD_VIEW_TYPE;
        }else {


            return WORD_VIEW_TYPE;
        }

    }
    @Override
    public int getItemCount() {
        return words.size();
    }

    @Override
    public Filter getFilter() {
        if(filter==null)
        {
            filter=new CustomFilterIntermediate(filterList,this);
        }

        return filter;
    }


    class WordViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, TextToSpeech.OnInitListener{

        final TextView wordView;
        final TextView translationView;
        final TextView grammarView;
        TextView pronunciationView;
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
            cardView = itemView.findViewById(R.id.recycler_view_card);
            cardView.setPreventCornerOverlap(false);

            secondLanguage = itemView.findViewById(R.id.card_language_extra);
            secondTranslation = itemView.findViewById(R.id.card_translation_extra);
            speaker = itemView.findViewById(R.id.favorite_speaker);
            tts = new TextToSpeech(itemView.getContext(), this);

            wordView.setTypeface(ABeeZee);
            translationView.setTypeface(ABeeZee);
            grammarView.setTypeface(ABeeZee);
            pronunciationView.setTypeface(ABeeZee);
            exampleView1.setTypeface(ABeeZee);

            if(languageId == 1){
                secondLanguage.setTypeface(ABeeZeeItalic);
                englishLanguage.setTypeface(ABeeZeeItalic);
                secondTranslation.setTypeface(ABeeZee);
            }

            favorite = itemView.findViewById(R.id.favorite);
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

                String wordtext = wordView.getText().toString();
                tts.setLanguage(Locale.US);
                tts.speak(wordtext, TextToSpeech.QUEUE_ADD, null,null);
            }



            if(view.getId() == R.id.favorite){

                if(favorite.getTag() == null){

                    isFav.set(listPos,"True");
                    db.updateFav(String.valueOf(wordPos),"True");
                    favorite.setIconResource(R.drawable.favorite_card_view);
                    favorite.setTag(R.drawable.favorite_card_view);
                    favoriteCount++;
                    sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();
                }
                else {

                    if(favoriteCount > 0){

                        favoriteCount--;
                        sp.edit().putInt("favoriteCountProfile",favoriteCount).apply();

                    }
                    isFav.set(listPos,"False");

                    db.updateFav(String.valueOf(wordPos),"False");
                    favorite.setIconResource(R.drawable.ic_favorite);
                    favorite.setTag(null);


                }




            }




        }

        @Override
        public void onInit(int status) {

        }
    }


    public static class NativeExpressAdViewHolder extends RecyclerView.ViewHolder{


        public NativeExpressAdViewHolder(View itemView) {
            super(itemView);
        }
    }


}
