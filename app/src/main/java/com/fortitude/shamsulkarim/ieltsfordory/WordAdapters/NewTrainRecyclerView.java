package com.fortitude.shamsulkarim.ieltsfordory.WordAdapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.speech.tts.TextToSpeech;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.anjlab.android.iab.v3.BillingProcessor;
import com.anjlab.android.iab.v3.TransactionDetails;
import com.fortitude.shamsulkarim.ieltsfordory.NewTrain;
import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.Word;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;


import java.util.Locale;

import mehdi.sakout.fancybuttons.FancyButton;

/**
 * Created by karim on 7/1/17.
 */

public class NewTrainRecyclerView extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements TextToSpeech.OnInitListener{

    private String[] examples  = new String[3];
    private Word word;
    private Bitmap bitmap;
    private Context ctx;
    private String[] imageQualityArray = {"High","Medium","Low"};
    private String[] imageFolderName = {"high","medium","low"};
    private final static int DEFINATION_VIEW = 0;
    private final static int EXAMPLE_VIEW = 1;
    private final static int SERVER_IMAGE_VIEW = 2;
    private final static int AD_LAYOUT = 3;
    private static int pos;
    private int languageId;
    private SharedPreferences sp;
    private boolean connected;
    private TextToSpeech tts;
    private String level;
    private int allowPhotoLimit = 0;
    private FirebaseStorage storage;
    private StorageReference storageRef;
    private int cb;
    private int imageQualityNum;
    private boolean advanceMode;
    private boolean advanceModePurchased;
    private static final int ADVANCE_MODE_LIMIT = 40;


    public NewTrainRecyclerView(Context context, Word word){


        tts = new TextToSpeech(context, this);
        storage = FirebaseStorage.getInstance();
        storageRef = storage.getReferenceFromUrl("gs://sat-vocabulary-f54ae.appspot.com");




            //Toast.makeText(context,""+isOnline(),Toast.LENGTH_LONG).show();




        this.word = word;
        this.ctx = context;
        sp = ctx.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        imageQualityNum = sp.getInt("imageQuality",1);
        advanceMode = sp.getBoolean("advanceMode",false);
        advanceModePurchased = sp.getBoolean("advanceModePurchased",false);
        allowPhotoLimit = sp.getInt("allowPhotoLimit",0);


        connected = isOnline();
//        if(!advanceModePurchased){
//
//            if( allowPhotoLimit >= ADVANCE_MODE_LIMIT){
//
//                advanceMode = false;
//                sp.edit().putBoolean("advanceMode",advanceMode).apply();
//
//            }
//
//        }else {

            advanceMode = true;
            sp.edit().putBoolean("advanceMode",advanceMode).apply();
//        }




        cb = sp.getInt("cb",0);
        languageId = sp.getInt("language",0);
        level = sp.getString("level","NOTHING");
        examples[0] = word.getExample1();
        examples[1] = word.getExample2();
        examples[2] = word.getExample3();

    }
    protected boolean isOnline() {

        try{

            ConnectivityManager cm = (ConnectivityManager)ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo netInfo = cm.getActiveNetworkInfo();
            if (netInfo != null && netInfo.isConnectedOrConnecting()) {
                return true;
            } else {
                return false;
            }

        }catch (NullPointerException e){

            Toast.makeText(ctx,"Network error "+e.toString(),Toast.LENGTH_SHORT).show();
        }

        return false;

    }



    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {


        View view;
        if(viewType == DEFINATION_VIEW){
            if(languageId >0 ){

                view = LayoutInflater.from(parent.getContext()).inflate(R.layout.train_defination_layout,parent,false);

            }
            else {
                view = LayoutInflater.from(parent.getContext()).inflate(R.layout.train_english_only,parent,false);
            }
            DefinationAdapter viewHolder = new DefinationAdapter(view);

            return viewHolder;
        }

        if( viewType == AD_LAYOUT){

            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ad_layout,parent,false);
            BannerAdLayout bannerAdLayout = new BannerAdLayout(view);
            return bannerAdLayout;

        }


        if(viewType == SERVER_IMAGE_VIEW){

            if(!advanceMode){
                view = LayoutInflater.from(parent.getContext()).inflate(R.layout.aip_layout,parent,false);

            }else {
                view = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_from_server,parent,false);
            }


            ImageViewHolder imageViewHolder = new ImageViewHolder(view);
            return imageViewHolder;


        }

        else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.train_examples,parent,false);
            ExampleAdapter exampleAdapter = new ExampleAdapter(view);
            return exampleAdapter;
        }



    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        int viewType = getItemViewType(position);
        pos = position;

        switch (viewType){


            case DEFINATION_VIEW:

                DefinationAdapter definationAdapter = (DefinationAdapter) holder;
                if(languageId >0){


                    definationAdapter.translation.setText(word.getTranslation());
                    definationAdapter.pronunciation.setText(word.getPronun());
                    definationAdapter.example1.setText(word.getExample1());
                    definationAdapter.example2.setText(word.getExample2());
                    definationAdapter.grammar.setText(word.getGrammar());
                    definationAdapter.spanish.setText(word.getExtra());
                }else {
                    definationAdapter.example1.setText(word.getExample1());
                    definationAdapter.example2.setText(word.getExample2());
                    definationAdapter.pronunciation.setText(word.getPronun());
                    definationAdapter.grammar.setText(word.getGrammar());
                    definationAdapter.translation.setText(word.getTranslation());
                }


                break;


            case SERVER_IMAGE_VIEW:

                if(advanceMode){



                int imageQualityNum = sp.getInt("imageQuality",1);

                String imageQualityString = imageFolderName[imageQualityNum];
                imageQualityString = imageQualityString.toLowerCase();

                final ImageViewHolder imageViewHolder = (ImageViewHolder) holder;


                if(connected){
//                    DownloadImage downloadImage = new DownloadImage(imageViewHolder.image,imageViewHolder.imageDownloadProgress,"aquatic");
//                    downloadImage.execute("aquatic");
                    String wordName = word.getWord().toLowerCase().trim();

                    imageViewHolder.imageState.setImageResource(R.drawable.waiting_for_image);
                    imageViewHolder.imageStateText.setText(R.string.waitingForImage);
                    imageViewHolder.imageText.setText(" ");

                    storageRef.child(imageQualityString+"/"+wordName+".png").getBytes(Long.MAX_VALUE).addOnSuccessListener(new OnSuccessListener<byte[]>() {


                        @Override
                        public void onSuccess(byte[] bytes) {
                            // Use the bytes to display the image
                            //String path= Environment.getExternalStorageDirectory()+"/"+editTextName.getText().toString();
                            bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                            imageViewHolder.image.setImageBitmap(bitmap);

                            imageViewHolder.imageState.setImageResource(0);
                            imageViewHolder.imageText.setText(examples[2]);
                            imageViewHolder.imageStateText.setText(" ");



//                imageView.setImageBitmap(Bitmap.createScaledBitmap(bmp, imageView.getWidth(),
//                        imageView.getHeight(), false));
                        }});


                }else {
                    imageViewHolder.imageText.setText(" ");
                    imageViewHolder.imageState.setImageResource(R.drawable.no_internet);
                    imageViewHolder.imageStateText.setText(R.string.noInternet);
                }

                }

                break;

            case EXAMPLE_VIEW:
                ExampleAdapter exampleAdapter = (ExampleAdapter)holder;

                exampleAdapter.example.setText(examples[position-1]);
        }

    }

    @Override
    public int getItemCount() {
        return 3;
    }

    @Override
    public int getItemViewType(int position) {

        if( position == 0){

            return DEFINATION_VIEW;
        }else if( position == 1) {

            return SERVER_IMAGE_VIEW;
        }
        else {

            return AD_LAYOUT;
        }
    }

    @Override
    public void onInit(int status) {

    }



    public class DefinationAdapter extends RecyclerView.ViewHolder implements View.OnClickListener{

        TextView translation, spanish,languageName, grammar, pronunciation, example1,example2;
        FancyButton speak;
        MediaPlayer audioPronunciation;

        //Typeface comfortaRegular;


        public DefinationAdapter(View itemView) {
            super(itemView);
            //comfortaRegular = Typeface.createFromAsset(itemView.getContext().getAssets(),"fonts/Comfortaa-Bold.ttf");

            translation = (TextView)itemView.findViewById(R.id.translation_train);
            spanish = (TextView)itemView.findViewById(R.id.spanish_translation_train);
            languageName = (TextView)itemView.findViewById(R.id.spanish);
            grammar = (TextView)itemView.findViewById(R.id.grammar_train);
            pronunciation = (TextView)itemView.findViewById(R.id.pronunciation_train);
            speak = (FancyButton)itemView.findViewById(R.id.train_speaker_icon);
            example1 = (TextView)itemView.findViewById(R.id.example1);
            example2 = (TextView)itemView.findViewById(R.id.example2);
            speak.setOnClickListener(this);


            if(languageId >0){
               // spanish.setTypeface(comfortaRegular);
            }

           // translation.setTypeface(comfortaRegular);

            if(languageId == 1){
                languageName.setText("Spanish");

            }
            if(languageId == 2){

                languageName.setText("Hindi");
            }
            if(languageId == 3){

                languageName.setText("Bangla");
            }

        }

        @Override
        public void onClick(View v) {

            if(v == speak){


               // audioPronunciation= MediaPlayer.create(v.getContext(), word.getAudioPronunciation(word.getWord().toLowerCase()));
                //audioPronunciation.start();

               tts.setLanguage(Locale.US);
               tts.speak(word.getWord(), TextToSpeech.QUEUE_ADD, null);
            }

        }
    }

    public class ExampleAdapter extends RecyclerView.ViewHolder{

        TextView example;
        //Typeface comfortaRegular;

        public ExampleAdapter(View itemView) {
            super(itemView);

           // comfortaRegular = Typeface.createFromAsset(itemView.getContext().getAssets(),"fonts/Comfortaa-Regular.ttf");
            example = (TextView)itemView.findViewById(R.id.train_example);
          //  example.setTypeface(comfortaRegular);


        }
    }

    public class ImageViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener,BillingProcessor.IBillingHandler{
        BillingProcessor bp;
        ImageView image, imageState, imageQualitySetting, advance_mode_enabled_image;
        TextView imageText,imageStateText, imageQualitySettingText, aip_title, aip_sustitle, advance_mode_enabled_text,advance_mode_enabled_subtext;
        FancyButton enableAdvanceMode;


        public ImageViewHolder(View itemView) {
            super(itemView);

            bp = new BillingProcessor(ctx, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA98YWVJsUyEuoQ0K1WBTH0V6LEzJBUGN7tHWmxjjt13Ds69rSMWTV3PUFTAhICPE5ASr2ytCraYvb/9u9VlmFbEcs1IKlqLRI09bz1vo3wjOHsqLIKDURFm3wZt5zfkuWZ7rCScPnZwkDw4/GgkNeCEO/BCBZ71EkxEYidp7O4rVYF2pHqB4+txCtcfz+Oj/sY9zVzj/S/hBNBUQ7vX7oyTHx1rm7fW7zEWAu4qWNPv31vU3kpZLW4iaL5bSNDUFUtJTmUU5aLESRmgZVv4/SxQCwLc9IdsoIQESg2aAmMe5n35WQi1HHagFmg0uFCvWUqMcxwV0hA2iIQRR1HW7ReQIDAQAB", this);

            image = (ImageView)itemView.findViewById(R.id.server_image);
            imageQualitySetting = (ImageView)itemView.findViewById(R.id.image_quality);
            imageQualitySettingText = (TextView)itemView.findViewById(R.id.image_quality_text);
            imageState = (ImageView)itemView.findViewById(R.id.server_image_state);
            imageText = (TextView)itemView.findViewById(R.id.image_text);
            imageStateText = (TextView) itemView.findViewById(R.id.state_text);



            if(!sp.contains("imageQuality")){
                sp.edit().putInt("imageQuality",1).apply();

            }




            if(!advanceMode ){
                enableAdvanceMode = itemView.findViewById(R.id.enable_advance_mode);
                advance_mode_enabled_image = itemView.findViewById(R.id.aip_advance_mode_enabled_image);
                advance_mode_enabled_text = itemView.findViewById(R.id.aip_advance_mode_enabled_text);
                advance_mode_enabled_subtext = itemView.findViewById(R.id.aip_advance_mode_enabled_subtext);
                aip_title = itemView.findViewById(R.id.aip_title);
                aip_sustitle = itemView.findViewById(R.id.aip_subtitle);
                enableAdvanceMode.setOnClickListener(this);


            }else {
                imageQualitySettingText.setText(imageQualityArray[imageQualityNum]);

                imageQualitySetting.setOnClickListener(this);
            }




        }


        @Override
        public void onClick(View v) {
            if(v == imageQualitySetting){

                if(!sp.contains("imageQuality")){
                    sp.edit().putInt("imageQuality",1).apply();

                }else {

                    int imageQualityNum = 1+sp.getInt("imageQuality",1);

                    if(imageQualityNum == 3){
                        imageQualityNum = 0;
                        sp.edit().putInt("imageQuality",imageQualityNum).apply();
                    }else {
                        sp.edit().putInt("imageQuality",imageQualityNum).apply();
                    }
                }

                int imageQualityNum = sp.getInt("imageQuality",1);

                imageQualitySettingText.setText(imageQualityArray[imageQualityNum]);

            }

            if( v == enableAdvanceMode){

                if( allowPhotoLimit >= ADVANCE_MODE_LIMIT){

                    Activity activity = (Activity) ctx;
                    bp.purchase(activity,"com.fortitude.shamsulkarim.toefl.adremove");

                }else {
                    advance_mode_enabled_text.setVisibility(View.VISIBLE);
                    advance_mode_enabled_subtext.setVisibility(View.VISIBLE);
                    advance_mode_enabled_image.setVisibility(View.VISIBLE);

                    aip_title.setVisibility(View.INVISIBLE);
                    aip_sustitle.setVisibility(View.INVISIBLE);
                    enableAdvanceMode.setVisibility(View.INVISIBLE);

                    sp.edit().putBoolean("advanceMode",true).apply();



                }



            }

        }

        @Override
        public void onProductPurchased(@NonNull String productId, @Nullable TransactionDetails details) {
            Toast.makeText(ctx,"Purchased",Toast.LENGTH_SHORT).show();
            sp.edit().putBoolean("advanceModePurchased",true).apply();
            advance_mode_enabled_text.setVisibility(View.VISIBLE);
            advance_mode_enabled_subtext.setVisibility(View.VISIBLE);
            advance_mode_enabled_image.setVisibility(View.VISIBLE);

            aip_title.setVisibility(View.INVISIBLE);
            aip_sustitle.setVisibility(View.INVISIBLE);
            enableAdvanceMode.setVisibility(View.INVISIBLE);
        }

        @Override
        public void onPurchaseHistoryRestored() {

        }

        @Override
        public void onBillingError(int errorCode, @Nullable Throwable error) {

        }

        @Override
        public void onBillingInitialized() {

        }
    }

    private class BannerAdLayout extends  RecyclerView.ViewHolder{

        private AdView mAdView;

        private Context context;
        private View view;

        public BannerAdLayout(View itemView) {
            super(itemView);
            context = itemView.getContext();
            view = itemView;

            if( cb != 1){

                showNativeAd();
            }

        }

        private void showNativeAd() {

        }

    }
}
