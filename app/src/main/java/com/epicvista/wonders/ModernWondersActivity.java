package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class ModernWondersActivity extends AppCompatActivity {

    private AppCompatButton btnShareModern;
    private AppCompatButton btnCheckKnowledgeModern;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modern_wonders);

        btnShareModern = findViewById(R.id.btnShareModern);
        btnCheckKnowledgeModern = findViewById(R.id.btnCheckKnowledgeModern);

        if (btnShareModern != null) {
            btnShareModern.setOnClickListener(v -> shareModernInfo());
        }
        if (btnCheckKnowledgeModern != null) {
            btnCheckKnowledgeModern.setOnClickListener(v -> openKnowledgeCheck());
        }
    }

    private void shareModernInfo() {
        String shareText =
                "Modern Wonders 🏗️\n\n" +
                        "Definition:\n" +
                        "Astonishing feats of architecture and engineering built in the modern era, showcasing human capability and vision.\n\n" +
                        "Examples:\n" +
                        "• Great Wall of China\n" +
                        "• Christ the Redeemer\n" +
                        "• Machu Picchu\n" +
                        "• Chichen Itza\n" +
                        "• Roman Colosseum\n" +
                        "• Taj Mahal\n" +
                        "• Petra\n\n" +
                        "Core Features:\n" +
                        "Innovation, global impact, scale, enduring beauty, and cultural symbolism.\n\n" +
                        "Impact:\n" +
                        "Tourism, national pride, technological progress, and international recognition.\n\n" +
                        "Fun Facts:\n" +
                        "• Some wonders attract millions of visitors each year.\n" +
                        "• Many are UNESCO World Heritage sites.\n\n" +
                        "Explore Modern Wonders!";
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(send, "Share Modern Wonders"));
    }

    private void openKnowledgeCheck() {
        Intent intent = new Intent(this, KnowledgeCheckActivity.class);
        intent.putExtra("topic", "modern");
        startActivity(intent);
    }
}