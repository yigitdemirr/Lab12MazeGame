package com.example.lab12mazegame;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    /*
     * Student Name: Yiğit Demir
     * Student ID: 56442
     * Lab Number: Lab 12
     */

    private Maze maze;

    private TextView infoTextView;
    private TextView messageTextView;

    private Button upButton;
    private Button rightButton;
    private Button downButton;
    private Button leftButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        maze = new Maze();

        connectViews();
        setupButtons();
        updateScreen();
    }

    private void connectViews() {
        infoTextView = findViewById(R.id.infoTextView);
        messageTextView = findViewById(R.id.messageTextView);

        upButton = findViewById(R.id.upButton);
        rightButton = findViewById(R.id.rightButton);
        downButton = findViewById(R.id.downButton);
        leftButton = findViewById(R.id.leftButton);
    }

    private void setupButtons() {
        upButton.setOnClickListener(v -> {
            boolean moved = maze.moveUp();
            handleMoveResult(moved);
        });

        rightButton.setOnClickListener(v -> {
            boolean moved = maze.moveRight();
            handleMoveResult(moved);
        });

        downButton.setOnClickListener(v -> {
            boolean moved = maze.moveDown();
            handleMoveResult(moved);
        });

        leftButton.setOnClickListener(v -> {
            boolean moved = maze.moveLeft();
            handleMoveResult(moved);
        });
    }

    private void handleMoveResult(boolean moved) {
        if (moved) {
            messageTextView.setText("Moved successfully.");
        } else {
            messageTextView.setText("You cannot move in this direction.");
            Toast.makeText(this, "Invalid move!", Toast.LENGTH_SHORT).show();
        }

        updateScreen();

        if (maze.isGameFinished()) {
            messageTextView.setText("Congratulations! You reached the end room.");
            disableButtons();
        }
    }

    private void updateScreen() {
        infoTextView.setText(maze.getMazeInfo());

        upButton.setEnabled(maze.canMoveUp());
        rightButton.setEnabled(maze.canMoveRight());
        downButton.setEnabled(maze.canMoveDown());
        leftButton.setEnabled(maze.canMoveLeft());
    }

    private void disableButtons() {
        upButton.setEnabled(false);
        rightButton.setEnabled(false);
        downButton.setEnabled(false);
        leftButton.setEnabled(false);
    }
}S