package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class AncientWondersActivity extends AppCompatActivity {

    private AppCompatButton btnShareAncient;
    private AppCompatButton btnCheckKnowledgeAncient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ancient_wonders);

        btnShareAncient = findViewById(R.id.btnShareAncient);
        btnCheckKnowledgeAncient = findViewById(R.id.btnCheckKnowledgeAncient);

        if (btnShareAncient != null) {
            btnShareAncient.setOnClickListener(v -> shareAncientInfo());
        }
        if (btnCheckKnowledgeAncient != null) {
            btnCheckKnowledgeAncient.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareAncientInfo() {
        String shareText =
                "Ancient Wonders 🏛️\n\n" +
                        "Definition:\n" +
                        "Remarkable constructions of classical antiquity, representing the pinnacle of ancient achievement and cultural significance.\n\n" +
                        "The Seven Wonders:\n" +
                        "• Great Pyramid of Giza\n" +
                        "• Hanging Gardens of Babylon\n" +
                        "• Statue of Zeus at Olympia\n" +
                        "• Temple of Artemis at Ephesus\n" +
                        "• Mausoleum at Halicarnassus\n" +
                        "• Colossus of Rhodes\n" +
                        "• Lighthouse of Alexandria\n\n" +
                        "Core Achievements:\n" +
                        "Monumental architecture, advanced engineering, artistic mastery, cultural symbolism, enduring mysteries.\n\n" +
                        "Impact:\n" +
                        "Inspired generations, shaped culture, advanced technology, fueled exploration and learning.\n\n" +
                        "Fun Facts:\n" +
                        "• Only the Great Pyramid still stands today.\n" +
                        "• The Hanging Gardens’ location is debated.\n" +
                        "• Wonders were celebrated in ancient Greek travel tales.\n\n" +
                        "Explore Ancient Wonders!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Ancient Wonders"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "ancient");
        startActivity(intent);
    }
}