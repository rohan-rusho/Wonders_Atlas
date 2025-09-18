package com.epicvista.wonders;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Card click listeners
        findViewById(R.id.cardAncient).setOnClickListener(v ->
                startActivity(new Intent(this, AncientWondersActivity.class)));

        findViewById(R.id.cardModern).setOnClickListener(v ->
                startActivity(new Intent(this, ModernWondersActivity.class)));

        findViewById(R.id.cardNatural).setOnClickListener(v ->
                startActivity(new Intent(this, NaturalWondersActivity.class)));

        findViewById(R.id.cardHidden).setOnClickListener(v ->
                startActivity(new Intent(this, HiddenGemsActivity.class)));

        findViewById(R.id.cardMyWonders).setOnClickListener(v ->
                startActivity(new Intent(this, MyWondersActivity.class)));

        findViewById(R.id.cardQuiz).setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class)));
    }
}