package com.example.quitzzzz;

import static com.example.quitzzzz.R.id.correctAnswer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class QuizResults extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_results);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) final AppCompatButton startNewBtn = findViewById(R.id.startNewQuizBtn);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) final TextView correctAnswer = findViewById(R.id.correctAnswer);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) final TextView incorrectAnswer = findViewById(R.id.incorrectAnswer);

        final  int getCorrectAnswer = getIntent().getIntExtra("correct",0);
        final int getInCorrectAnswer = getIntent().getIntExtra("incorrect",0);

        correctAnswer.setText(String.valueOf(getCorrectAnswer));
        incorrectAnswer.setText(String.valueOf(getInCorrectAnswer));


       startNewBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(QuizResults.this,MainActivity.class));
                finish();

            }
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(QuizResults.this,MainActivity.class));
        finish();
    }
}