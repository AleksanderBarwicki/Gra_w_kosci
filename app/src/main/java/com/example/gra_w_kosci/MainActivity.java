package com.example.gra_w_kosci;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int DICE_COUNT = 5;

    private final int[] diceDrawables = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    private ImageView[] diceViews;
    private TextView tvRollScore;
    private TextView tvTotalScore;
    private Random random;

    private int totalScore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        random = new Random();

        diceViews = new ImageView[]{
                findViewById(R.id.ivDice1),
                findViewById(R.id.ivDice2),
                findViewById(R.id.ivDice3),
                findViewById(R.id.ivDice4),
                findViewById(R.id.ivDice5)
        };

        tvRollScore = findViewById(R.id.tvRollScore);
        tvTotalScore = findViewById(R.id.tvTotalScore);

        Button btnRoll = findViewById(R.id.btnRoll);
        Button btnReset = findViewById(R.id.btnReset);

        btnRoll.setOnClickListener(v -> rollDice());
        btnReset.setOnClickListener(v -> resetGame());

        resetGame();
    }

    private void rollDice() {
        int[] rolls = new int[DICE_COUNT];
        int[] counts = new int[7];

        for (int i = 0; i < DICE_COUNT; i++) {
            int value = random.nextInt(6) + 1;
            rolls[i] = value;
            counts[value]++;
            diceViews[i].setImageResource(diceDrawables[value - 1]);
        }

        int rollScore = calculateScore(counts);
        totalScore += rollScore;

        tvRollScore.setText("Wynik tego losowania: " + rollScore);
        tvTotalScore.setText("Wynik gry: " + totalScore);
    }
    private int calculateScore(int[] counts) {
        int score = 0;
        for (int face = 1; face <= 6; face++) {
            if (counts[face] >= 2) {
                score += face * counts[face];
            }
        }
        return score;
    }

    private void resetGame() {
        totalScore = 0;
        for (ImageView diceView : diceViews) {
            diceView.setImageResource(R.drawable.question);
        }
        tvRollScore.setText("Wynik tego losowania: 0");
        tvTotalScore.setText("Wynik gry: 0");
    }
}