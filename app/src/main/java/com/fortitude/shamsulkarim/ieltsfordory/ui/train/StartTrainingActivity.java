package com.fortitude.shamsulkarim.ieltsfordory.ui.train;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.fortitude.shamsulkarim.ieltsfordory.BuildConfig;
import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.ui.NewSettingActivity;

import mehdi.sakout.fancybuttons.FancyButton;

public class StartTrainingActivity extends AppCompatActivity{

    private TextView learnedText,leftText;
    private RoundCornerProgressBar progressBar;
    private int learnedWordCount;
    private Toolbar toolbar;
    private FancyButton getPro;
    private CardView proCard;

    int i = 0;

    int totalMistakeCount;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setRequestedOrientation (ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_start_training);





        sp = this.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        String level = sp.getString("level","");
        learnedWordCount = sp.getInt(level,0);

        if(!sp.contains("totalWrongCount"+level)){

            sp.edit().putInt("totalWrongCount"+level,0).apply();

        }else {
            totalMistakeCount = sp.getInt("totalWrongCount"+level,0);

        }



        initialization();
        levelPicker(level);
        //increaseNum();







    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.start_training_menus, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();


        if (id == R.id.profile_menu_settings) {
            startActivity(new Intent(this, NewSettingActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



    public void onStartTraining(View view){
        Intent intent = new Intent(this, Train.class);
        this.startActivity(intent);
        this.finish();
    }

    private void initialization(){


        learnedText = findViewById(R.id.start_training_learned_word_text);
        leftText = findViewById(R.id.start_training_left_word_text);
        progressBar = findViewById(R.id.start_training_progress);
        toolbar = findViewById(R.id.start_training_toolbar);
        getPro = findViewById(R.id.download_pro);
        proCard = findViewById(R.id.pro_card);

        getPro.setOnClickListener(view -> {
            Uri appUrl = Uri.parse("https://play.google.com/store/apps/details?id=com.fortitude.apps.satpro");
            Intent rateApp = new Intent(Intent.ACTION_VIEW, appUrl);
            StartTrainingActivity.this.startActivity(rateApp);
        });

        nonProSetup();




        try{
            setSupportActionBar(toolbar);
        }catch (NullPointerException ignored){

        }
    }

    private void levelPicker(String level){

        int totalWordCount;
        if(level.equalsIgnoreCase("beginner") ){
            totalWordCount = getResources().getStringArray(R.array.beginner_words).length;
            toolbar.setTitle("Beginner");
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount -learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);


        }
        else if(level.equalsIgnoreCase("intermediate")){

            totalWordCount = getResources().getStringArray(R.array.intermediate_words).length;





            toolbar.setTitle("Intermediate");
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount -learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);


        }
       else if(level.equalsIgnoreCase("advance")){


            toolbar.setTitle("Advance");
            totalWordCount = getResources().getStringArray(R.array.advanced_words).length;
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount -learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);





        }
    }



    private void nonProSetup(){


        if(BuildConfig.FLAVOR.equalsIgnoreCase("pro")){
            proCard.setVisibility(View.INVISIBLE);
        }


    }


}
