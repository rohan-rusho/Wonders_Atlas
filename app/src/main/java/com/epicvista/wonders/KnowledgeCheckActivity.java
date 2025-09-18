package com.epicvista.wonders;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnowledgeCheckActivity extends AppCompatActivity {
    private TextView tvKnowledgeProgress, tvKnowledgeQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextKnowledge;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int selectedOption = -1;
    private int displayedCorrectIndex = -1;
    private String topic = "";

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knowledge_check);

        tvKnowledgeProgress = findViewById(R.id.tvKnowledgeProgress);
        tvKnowledgeQuestion = findViewById(R.id.tvKnowledgeQuestion);

        cardOptions[0] = findViewById(R.id.cardKOption1);
        cardOptions[1] = findViewById(R.id.cardKOption2);
        cardOptions[2] = findViewById(R.id.cardKOption3);
        cardOptions[3] = findViewById(R.id.cardKOption4);

        tvOptions[0] = findViewById(R.id.tvKOption1);
        tvOptions[1] = findViewById(R.id.tvKOption2);
        tvOptions[2] = findViewById(R.id.tvKOption3);
        tvOptions[3] = findViewById(R.id.tvKOption4);

        btnNextKnowledge = findViewById(R.id.btnNextKnowledge);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "ancient"; // fallback topic

        questions = getQuestionsForWondersTopic(topic);
        Collections.shuffle(questions);
        if (questions.size() > 4) questions = questions.subList(0, 4);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            cardOptions[i].setOnClickListener(v -> selectOption(idx));
        }

        btnNextKnowledge.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) correctAnswers++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResult();
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        tvKnowledgeProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvKnowledgeQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) displayedCorrectIndex = i;
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00"));
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResult() {
        int percent = (int) (correctAnswers * 100.0 / questions.size());
        String topicLabel = topic.substring(0,1).toUpperCase() + topic.substring(1);
        new AlertDialog.Builder(this)
                .setTitle("Result")
                .setMessage("You scored " + correctAnswers + "/" + questions.size() + "\n"
                        + "Your knowledge is " + percent + "% on " + topicLabel + ".")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }

    private List<Question> getQuestionsForWondersTopic(String topic) {
        List<Question> list = new ArrayList<>();

        // Ancient Wonders
        if ("ancient".equalsIgnoreCase(topic)) {
            list.add(new Question("Which is the only Ancient Wonder still mostly intact?",
                    new String[]{"Great Pyramid of Giza", "Hanging Gardens of Babylon", "Colossus of Rhodes", "Temple of Artemis"}, 0));
            list.add(new Question("The Hanging Gardens were said to be in which ancient city?",
                    new String[]{"Babylon", "Alexandria", "Athens", "Rome"}, 0));
            list.add(new Question("Which Ancient Wonder was a lighthouse?",
                    new String[]{"Lighthouse of Alexandria", "Colossus of Rhodes", "Mausoleum at Halicarnassus", "Statue of Zeus"}, 0));
            list.add(new Question("Which Ancient Wonder was built as a tomb for Mausolus?",
                    new String[]{"Mausoleum at Halicarnassus", "Temple of Artemis", "Statue of Zeus", "Colossus of Rhodes"}, 0));
            list.add(new Question("The Statue of Zeus was located in which city?",
                    new String[]{"Olympia", "Ephesus", "Rhodes", "Babylon"}, 0));
        }

        // Modern Wonders
        else if ("modern".equalsIgnoreCase(topic)) {
            list.add(new Question("Which modern wonder is located in Brazil?",
                    new String[]{"Christ the Redeemer", "Petra", "Great Wall of China", "Chichen Itza"}, 0));
            list.add(new Question("Which modern wonder is found in India?",
                    new String[]{"Taj Mahal", "Petra", "Chichen Itza", "Colosseum"}, 0));
            list.add(new Question("Which wonder is an ancient Mayan city in Mexico?",
                    new String[]{"Chichen Itza", "Machu Picchu", "Petra", "Colosseum"}, 0));
            list.add(new Question("Which modern wonder is a Roman amphitheater?",
                    new String[]{"Colosseum", "Taj Mahal", "Petra", "Great Wall of China"}, 0));
            list.add(new Question("Which wonder runs thousands of miles across northern China?",
                    new String[]{"Great Wall of China", "Petra", "Machu Picchu", "Christ the Redeemer"}, 0));
        }

        // Natural Wonders
        else if ("natural".equalsIgnoreCase(topic)) {
            list.add(new Question("Which is the world's largest coral reef system?",
                    new String[]{"Great Barrier Reef", "Amazon Rainforest", "Sahara Desert", "Victoria Falls"}, 0));
            list.add(new Question("Where would you see the Northern Lights?",
                    new String[]{"Aurora Borealis", "Grand Canyon", "Mount Everest", "Niagara Falls"}, 0));
            list.add(new Question("Which waterfall is on the border of Zambia and Zimbabwe?",
                    new String[]{"Victoria Falls", "Niagara Falls", "Iguazu Falls", "Angel Falls"}, 0));
            list.add(new Question("Which is the highest mountain in the world?",
                    new String[]{"Mount Everest", "K2", "Kangchenjunga", "Matterhorn"}, 0));
            list.add(new Question("Which American canyon is famous for its vast scale?",
                    new String[]{"Grand Canyon", "Bryce Canyon", "Yosemite Valley", "Monument Valley"}, 0));
        }

        // Hidden Gems
        else if ("hidden".equalsIgnoreCase(topic)) {
            list.add(new Question("Which Turkish site is known for its white travertine terraces?",
                    new String[]{"Pamukkale", "Cappadocia", "Hagia Sophia", "Ephesus"}, 0));
            list.add(new Question("Which 'alien' island is famed for unique dragon blood trees?",
                    new String[]{"Socotra", "Galápagos", "Komodo", "Borneo"}, 0));
            list.add(new Question("Antelope Canyon is found in which country?",
                    new String[]{"USA", "Canada", "Australia", "Mexico"}, 0));
            list.add(new Question("Jiuzhaigou Valley, famed for its colorful lakes, is in?",
                    new String[]{"China", "Japan", "Vietnam", "South Korea"}, 0));
            list.add(new Question("Which Greek site is known for its monasteries on rock pillars?",
                    new String[]{"Meteora", "Delphi", "Santorini", "Olympia"}, 0));
        }

        // My Wonders (user's own list, fallback to a generic set)
        else if ("mywonders".equalsIgnoreCase(topic)) {
            list.add(new Question("What's your favorite world wonder?", new String[]{"Taj Mahal", "Great Wall of China", "Petra", "Your own choice"}, 3));
            list.add(new Question("Which place would you most like to visit?", new String[]{"Machu Picchu", "Grand Canyon", "Aurora Borealis", "Your own dream"}, 3));
            list.add(new Question("Which wonder inspires you the most?", new String[]{"Christ the Redeemer", "Colosseum", "Great Barrier Reef", "Your own pick"}, 3));
            list.add(new Question("Which wonder have you visited?", new String[]{"None yet", "One", "Several", "Many"}, 0));
            list.add(new Question("What makes a wonder special to you?", new String[]{"History", "Beauty", "Mystery", "Personal meaning"}, 3));
        }

        // Fallback: general world wonders
        if (list.isEmpty()) {
            list.add(new Question("Which wonder is located in Brazil?", new String[]{"Christ the Redeemer", "Great Wall of China", "Taj Mahal", "Petra"}, 0));
            list.add(new Question("What is the only Ancient Wonder of the World still largely intact?", new String[]{"Great Pyramid of Giza", "Colossus of Rhodes", "Hanging Gardens of Babylon", "Temple of Artemis"}, 0));
            list.add(new Question("Which modern wonder is found in India?", new String[]{"Taj Mahal", "Chichen Itza", "Christ the Redeemer", "Petra"}, 0));
            list.add(new Question("Which city is home to the Colosseum, a world wonder?", new String[]{"Rome", "Athens", "Istanbul", "Paris"}, 0));
        }
        return list;
    }
}