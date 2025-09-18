package com.epicvista.wonders;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Quiz Activity for Wonder Atlas.
 * Presents a Wonders of the World quiz with random questions.
 */
public class QuizActivity extends AppCompatActivity {

    private TextView tvQuizProgress, tvQuizQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextQuiz;
    private LinearLayout layoutQuizOptions;

    public static class Question {
        String question;
        String[] options;
        int correctIndex;
        public Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    private List<Question> questions;
    private int currentQuestion = 0;
    private int selectedOption = -1;
    private int score = 0;
    private int displayedCorrectIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuizProgress = findViewById(R.id.tvQuizProgress);
        tvQuizQuestion = findViewById(R.id.tvQuizQuestion);
        layoutQuizOptions = findViewById(R.id.layoutQuizOptions);
        btnNextQuiz = findViewById(R.id.btnNextQuiz);

        cardOptions[0] = findViewById(R.id.cardOption1);
        cardOptions[1] = findViewById(R.id.cardOption2);
        cardOptions[2] = findViewById(R.id.cardOption3);
        cardOptions[3] = findViewById(R.id.cardOption4);

        tvOptions[0] = findViewById(R.id.tvOption1);
        tvOptions[1] = findViewById(R.id.tvOption2);
        tvOptions[2] = findViewById(R.id.tvOption3);
        tvOptions[3] = findViewById(R.id.tvOption4);

        startNewQuiz();

        for (int i = 0; i < 4; i++) {
            final int index = i;
            cardOptions[i].setOnClickListener(v -> selectOption(index));
        }

        btnNextQuiz.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) score++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResultDialog();
            }
        });

        showQuestion();
    }

    private void startNewQuiz() {
        List<Question> pool = getAllQuestions();
        Collections.shuffle(pool);
        questions = pool.subList(0, Math.min(pool.size(), 5));
        Collections.shuffle(questions);
        currentQuestion = 0;
        selectedOption = -1;
        score = 0;
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);

        tvQuizProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvQuizQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) {
                displayedCorrectIndex = i;
            }
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00")); // highlight selected
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResultDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Quiz Completed!")
                .setMessage("You scored " + score + " out of " + questions.size() + "!")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> {
                    startNewQuiz();
                    showQuestion();
                })
                .setNegativeButton("Cancel", (dialog, which) -> finish())
                .show();
    }

    // World Wonders quiz questions for Wonder Atlas
    private List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("Which wonder is located in Brazil?", new String[]{"Christ the Redeemer", "Great Wall of China", "Taj Mahal", "Petra"}, 0));
        list.add(new Question("What is the only Ancient Wonder of the World still largely intact?", new String[]{"Great Pyramid of Giza", "Colossus of Rhodes", "Hanging Gardens of Babylon", "Temple of Artemis"}, 0));
        list.add(new Question("Which modern wonder is found in India?", new String[]{"Taj Mahal", "Chichen Itza", "Christ the Redeemer", "Petra"}, 0));
        list.add(new Question("Which city is home to the Colosseum, a world wonder?", new String[]{"Rome", "Athens", "Istanbul", "Paris"}, 0));
        list.add(new Question("Where is Machu Picchu located?", new String[]{"Peru", "Mexico", "Brazil", "Egypt"}, 0));
        list.add(new Question("The ancient city of Petra is located in which country?", new String[]{"Jordan", "Greece", "Italy", "Turkey"}, 0));
        list.add(new Question("Which wonder is famous for its massive stone statues called Moai?", new String[]{"Easter Island", "Stonehenge", "Giza", "Machu Picchu"}, 0));
        list.add(new Question("Which wonder is the longest wall in the world?", new String[]{"Great Wall of China", "Berlin Wall", "Hadrian's Wall", "Western Wall"}, 0));
        list.add(new Question("Which wonder overlooks the city of Rio de Janeiro?", new String[]{"Christ the Redeemer", "Statue of Liberty", "Big Ben", "Sydney Opera House"}, 0));
        list.add(new Question("Which natural wonder is the world's largest coral reef system?", new String[]{"Great Barrier Reef", "Amazon Rainforest", "Sahara Desert", "Niagara Falls"}, 0));
        // Add more world wonders/geography/history questions as you like!
        list.add(new Question("Which ancient wonder was a giant statue that stood in the harbor of Rhodes?", new String[]{"Colossus of Rhodes", "Statue of Zeus", "Sphinx of Giza", "Christ the Redeemer"}, 0));
        list.add(new Question("Which wonder is a lost city carved into rose-red cliffs?", new String[]{"Petra", "Machu Picchu", "Angkor Wat", "Pompeii"}, 0));
        list.add(new Question("Chichen Itza, a wonder of the world, is located in which country?", new String[]{"Mexico", "Peru", "Greece", "Egypt"}, 0));
        list.add(new Question("Which ancient wonder was built as a tomb for Mausolus?", new String[]{"Mausoleum at Halicarnassus", "Hanging Gardens of Babylon", "Great Pyramid of Giza", "Temple of Artemis"}, 0));
        list.add(new Question("Which modern wonder is a massive amphitheater dating from Roman times?", new String[]{"Colosseum", "Stonehenge", "Chichen Itza", "Petra"}, 0));
        list.add(new Question("The Hanging Gardens are associated with which ancient city?", new String[]{"Babylon", "Athens", "Rome", "Alexandria"}, 0));
        list.add(new Question("Which wonder is an enormous mausoleum built by Shah Jahan?", new String[]{"Taj Mahal", "Petra", "Temple of Artemis", "Great Pyramid of Giza"}, 0));
        list.add(new Question("Which natural wonder is a massive waterfall on the border of Zambia and Zimbabwe?", new String[]{"Victoria Falls", "Niagara Falls", "Angel Falls", "Iguazu Falls"}, 0));
        list.add(new Question("Which wonder was built to protect China from invasions?", new String[]{"Great Wall of China", "Berlin Wall", "Hadrian's Wall", "Western Wall"}, 0));
        list.add(new Question("The Temple of Artemis was located in which ancient city?", new String[]{"Ephesus", "Babylon", "Rome", "Athens"}, 0));
        return list;
    }
}