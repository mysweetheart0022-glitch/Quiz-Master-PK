package com.quizmaster.pk;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private static final int TOTAL_QUESTIONS = 10;
    private static final long TIME_PER_QUESTION_MS = 15000;
    private static final long NEXT_DELAY_MS = 1200;

    private String category;
    private List<QuestionBank.Question> questions;
    private QuestionBank.Question current;
    private int index = 0;
    private int score = 0;
    private int correctCount = 0;

    private final Button[] buttons = new Button[4];
    private final List<Integer> order = new ArrayList<>();
    private TextView tvProgress;
    private TextView tvTimer;
    private TextView tvScore;
    private TextView tvQuestion;

    private CountDownTimer timer;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean answered = false;
    private boolean finished = false;

    private InterstitialAd interstitial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        category = getIntent().getStringExtra("category");
        if (category == null) {
            category = QuestionBank.GK;
        }
        setTitle(QuestionBank.getTitle(category));

        tvProgress = findViewById(R.id.tvProgress);
        tvTimer = findViewById(R.id.tvTimer);
        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        buttons[0] = findViewById(R.id.btnOpt0);
        buttons[1] = findViewById(R.id.btnOpt1);
        buttons[2] = findViewById(R.id.btnOpt2);
        buttons[3] = findViewById(R.id.btnOpt3);

        for (int i = 0; i < 4; i++) {
            final int pos = i;
            buttons[i].setOnClickListener(v -> onAnswer(pos));
        }

        questions = new ArrayList<>(QuestionBank.get(category));
        Collections.shuffle(questions);
        if (questions.size() > TOTAL_QUESTIONS) {
            questions = new ArrayList<>(questions.subList(0, TOTAL_QUESTIONS));
        }

        loadInterstitial();
        showQuestion();
    }

    // ---------- Ads ----------

    private void loadInterstitial() {
        InterstitialAd.load(this, getString(R.string.ad_interstitial_id),
                new AdRequest.Builder().build(),
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd ad) {
                        interstitial = ad;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError error) {
                        interstitial = null;
                    }
                });
    }

    // ---------- Quiz logic ----------

    private void showQuestion() {
        answered = false;
        current = questions.get(index);

        tvProgress.setText("Sawal " + (index + 1) + " / " + questions.size());
        tvScore.setText("Score: " + score);
        tvQuestion.setText(current.text);

        order.clear();
        for (int i = 0; i < 4; i++) {
            order.add(i);
        }
        Collections.shuffle(order);

        int defaultColor = ContextCompat.getColor(this, R.color.primary);
        for (int i = 0; i < 4; i++) {
            buttons[i].setText(current.options[order.get(i)]);
            buttons[i].setEnabled(true);
            buttons[i].setBackgroundTintList(ColorStateList.valueOf(defaultColor));
        }

        startTimer();
    }

    private void startTimer() {
        if (timer != null) {
            timer.cancel();
        }
        tvTimer.setText(String.valueOf(TIME_PER_QUESTION_MS / 1000));
        timer = new CountDownTimer(TIME_PER_QUESTION_MS, 250) {
            @Override
            public void onTick(long millisUntilFinished) {
                tvTimer.setText(String.valueOf((millisUntilFinished + 999) / 1000));
            }

            @Override
            public void onFinish() {
                tvTimer.setText("0");
                onAnswer(-1); // waqt khatam = galat
            }
        }.start();
    }

    private int correctPosition() {
        for (int i = 0; i < 4; i++) {
            if (order.get(i) == current.correct) {
                return i;
            }
        }
        return 0;
    }

    private void onAnswer(int pos) {
        if (answered || finished) {
            return;
        }
        answered = true;
        if (timer != null) {
            timer.cancel();
        }
        for (Button b : buttons) {
            b.setEnabled(false);
        }

        int green = ContextCompat.getColor(this, R.color.correct);
        int red = ContextCompat.getColor(this, R.color.wrong);
        int right = correctPosition();

        buttons[right].setBackgroundTintList(ColorStateList.valueOf(green));
        if (pos == right) {
            score += 10;
            correctCount++;
        } else if (pos >= 0) {
            buttons[pos].setBackgroundTintList(ColorStateList.valueOf(red));
        }
        tvScore.setText("Score: " + score);

        handler.postDelayed(this::nextQuestion, NEXT_DELAY_MS);
    }

    private void nextQuestion() {
        if (finished) {
            return;
        }
        index++;
        if (index >= questions.size()) {
            finishQuiz();
        } else {
            showQuestion();
        }
    }

    private void finishQuiz() {
        finished = true;

        SharedPreferences prefs = getSharedPreferences("quiz", MODE_PRIVATE);
        int best = prefs.getInt("best_" + category, 0);
        boolean newRecord = score > best;
        if (newRecord) {
            prefs.edit().putInt("best_" + category, score).apply();
            best = score;
        }

        final Intent result = new Intent(this, ResultActivity.class);
        result.putExtra("category", category);
        result.putExtra("score", score);
        result.putExtra("correct", correctCount);
        result.putExtra("total", questions.size());
        result.putExtra("best", best);
        result.putExtra("record", newRecord);

        if (interstitial != null) {
            interstitial.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    goToResult(result);
                }

                @Override
                public void onAdFailedToShowFullScreenContent(@NonNull com.google.android.gms.ads.AdError adError) {
                    goToResult(result);
                }
            });
            interstitial.show(this);
        } else {
            goToResult(result);
        }
    }

    private void goToResult(Intent result) {
        startActivity(result);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (timer != null) {
            timer.cancel();
        }
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
