package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class NaturalWondersActivity extends AppCompatActivity {

    private AppCompatButton btnShareNatural;
    private AppCompatButton btnCheckKnowledgeNatural;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_natural_wonders);

        btnShareNatural = findViewById(R.id.btnShareNatural);
        btnCheckKnowledgeNatural = findViewById(R.id.btnCheckKnowledgeNatural);

        if (btnShareNatural != null) {
            btnShareNatural.setOnClickListener(v -> shareNaturalInfo());
        }
        if (btnCheckKnowledgeNatural != null) {
            btnCheckKnowledgeNatural.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareNaturalInfo() {
        String shareText =
                "Natural Wonders 🌍\n\n" +
                        "Definition:\n" +
                        "Majestic landscapes and phenomena shaped by nature, celebrated for their beauty, scale, and ecological importance.\n\n" +
                        "Examples:\n" +
                        "• Grand Canyon\n" +
                        "• Great Barrier Reef\n" +
                        "• Mount Everest\n" +
                        "• Aurora Borealis\n" +
                        "• Victoria Falls\n" +
                        "• Paricutin Volcano\n" +
                        "• Harbor of Rio de Janeiro\n\n" +
                        "Core Features:\n" +
                        "Natural beauty, unique geology, biodiversity, and awe-inspiring scale.\n\n" +
                        "Impact:\n" +
                        "Inspires conservation, research, tourism, and respect for the planet.\n\n" +
                        "Fun Facts:\n" +
                        "• The Great Barrier Reef is the world's largest living structure.\n" +
                        "• The Grand Canyon exposes nearly 2 billion years of Earth’s history.\n\n" +
                        "Explore Natural Wonders!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Natural Wonders"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "natural");
        startActivity(intent);
    }
}