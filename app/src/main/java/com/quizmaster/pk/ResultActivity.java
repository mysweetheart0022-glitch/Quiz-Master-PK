package com.quizmaster.pk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        setTitle("Natija");

        final String category = getIntent().getStringExtra("category");
        int score = getIntent().getIntExtra("score", 0);
        int correct = getIntent().getIntExtra("correct", 0);
        int total = getIntent().getIntExtra("total", 10);
        int best = getIntent().getIntExtra("best", 0);
        boolean record = getIntent().getBooleanExtra("record", false);

        String message;
        if (correct >= 9) {
            message = "Zabardast! \uD83C\uDFC6";
        } else if (correct >= 6) {
            message = "Shabash!";
        } else if (correct >= 3) {
            message = "Theek hai, aur koshish karo";
        } else {
            message = "Dobara koshish karo";
        }

        ((TextView) findViewById(R.id.tvMessage)).setText(message);
        ((TextView) findViewById(R.id.tvScore)).setText(score + " / " + (total * 10));

        String details = "Sahi jawab: " + correct + " / " + total
                + "\nBest score (" + QuestionBank.getTitle(category) + "): " + best;
        if (record) {
            details += "\nNaya record!";
        }
        ((TextView) findViewById(R.id.tvDetails)).setText(details);

        findViewById(R.id.btnAgain).setOnClickListener(v -> {
            Intent i = new Intent(this, QuizActivity.class);
            i.putExtra("category", category);
            startActivity(i);
            finish();
        });

        findViewById(R.id.btnMenu).setOnClickListener(v -> finish());
    }
}
