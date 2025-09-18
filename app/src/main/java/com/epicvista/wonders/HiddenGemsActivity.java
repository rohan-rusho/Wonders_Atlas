package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class HiddenGemsActivity extends AppCompatActivity {

    private AppCompatButton btnShareHidden;
    private AppCompatButton btnCheckKnowledgeHidden;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hidden_gems);

        btnShareHidden = findViewById(R.id.btnShareHidden);
        btnCheckKnowledgeHidden = findViewById(R.id.btnCheckKnowledgeHidden);

        if (btnShareHidden != null) {
            btnShareHidden.setOnClickListener(v -> shareHiddenInfo());
        }
        if (btnCheckKnowledgeHidden != null) {
            btnCheckKnowledgeHidden.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareHiddenInfo() {
        String shareText =
                "Hidden Gems ✨\n\n" +
                        "Definition:\n" +
                        "Lesser-known wonders, off the beaten path, with unique stories, beauty, or cultural value often overlooked by mainstream lists.\n\n" +
                        "Examples:\n" +
                        "• Pamukkale (Turkey)\n" +
                        "• Socotra Island (Yemen)\n" +
                        "• Antelope Canyon (USA)\n" +
                        "• Jiuzhaigou Valley (China)\n" +
                        "• Meteora (Greece)\n" +
                        "• Waitomo Glowworm Caves (New Zealand)\n\n" +
                        "Core Features:\n" +
                        "Seclusion, unique scenery, rich culture, local legends, and authenticity.\n\n" +
                        "Impact:\n" +
                        "Encourages exploration, preserves local heritage, and supports sustainable tourism.\n\n" +
                        "Fun Facts:\n" +
                        "• Some hidden gems are UNESCO World Heritage sites.\n" +
                        "• Many remain undiscovered by mass tourism.\n\n" +
                        "Explore Hidden Gems!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Hidden Gems"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "hidden");
        startActivity(intent);
    }
}