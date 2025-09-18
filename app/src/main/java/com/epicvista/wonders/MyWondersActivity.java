package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MyWondersActivity extends AppCompatActivity {

    private AppCompatButton btnShareMyWonders;
    private AppCompatButton btnCheckKnowledgeMyWonders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_wonders);

        btnShareMyWonders = findViewById(R.id.btnShareMyWonders);
        btnCheckKnowledgeMyWonders = findViewById(R.id.btnCheckKnowledgeMyWonders);

        if (btnShareMyWonders != null) {
            btnShareMyWonders.setOnClickListener(v -> shareMyWondersInfo());
        }
        if (btnCheckKnowledgeMyWonders != null) {
            btnCheckKnowledgeMyWonders.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareMyWondersInfo() {
        String shareText =
                "My Wonders ⭐\n\n" +
                        "Definition:\n" +
                        "Your personal collection of wonders—places you've visited, dream of exploring, or find awe-inspiring for your own reasons.\n\n" +
                        "Features:\n" +
                        "• Save your favorite wonders\n" +
                        "• Add discoveries from your travels\n" +
                        "• Share your list with friends\n" +
                        "• Reflect on your adventures\n\n" +
                        "Fun Facts:\n" +
                        "• Every explorer's list is unique!\n" +
                        "• Your wonder list can inspire others to travel and learn.\n\n" +
                        "Start your journey and grow your own list of wonders!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share My Wonders"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "mywonders");
        startActivity(intent);
    }
}