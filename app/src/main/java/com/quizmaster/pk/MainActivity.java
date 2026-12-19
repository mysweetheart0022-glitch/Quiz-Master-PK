package com.quizmaster.pk;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity {

    private TextView tvBest;
    private AdView adView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBest = findViewById(R.id.tvBest);

        findViewById(R.id.btnGK).setOnClickListener(v -> start(QuestionBank.GK));
        findViewById(R.id.btnPak).setOnClickListener(v -> start(QuestionBank.PAKISTAN));
        findViewById(R.id.btnCricket).setOnClickListener(v -> start(QuestionBank.CRICKET));
        findViewById(R.id.btnIslam).setOnClickListener(v -> start(QuestionBank.ISLAM));

        // AdMob shuru karo aur banner load karo
        MobileAds.initialize(this, initializationStatus -> { });
        adView = findViewById(R.id.adView);
        adView.loadAd(new AdRequest.Builder().build());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adView != null) {
            adView.resume();
        }
        showBestScores();
    }

    @Override
    protected void onPause() {
        if (adView != null) {
            adView.pause();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (adView != null) {
            adView.destroy();
        }
        super.onDestroy();
    }

    private void start(String category) {
        Intent i = new Intent(this, QuizActivity.class);
        i.putExtra("category", category);
        startActivity(i);
    }

    private void showBestScores() {
        SharedPreferences prefs = getSharedPreferences("quiz", MODE_PRIVATE);
        String text = "Best score:\n"
                + QuestionBank.getTitle(QuestionBank.GK) + ": " + prefs.getInt("best_" + QuestionBank.GK, 0)
                + "   |   " + QuestionBank.getTitle(QuestionBank.PAKISTAN) + ": " + prefs.getInt("best_" + QuestionBank.PAKISTAN, 0)
                + "\n"
                + QuestionBank.getTitle(QuestionBank.CRICKET) + ": " + prefs.getInt("best_" + QuestionBank.CRICKET, 0)
                + "   |   " + QuestionBank.getTitle(QuestionBank.ISLAM) + ": " + prefs.getInt("best_" + QuestionBank.ISLAM, 0);
        tvBest.setText(text);
    }
}
