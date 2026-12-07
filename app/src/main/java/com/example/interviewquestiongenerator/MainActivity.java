package com.example.interviewquestiongenerator;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.interviewquestiongenerator.data.Question;
import com.example.interviewquestiongenerator.data.QuestionRepository;
import com.example.interviewquestiongenerator.utils.AnswerEvaluator;

public class MainActivity extends AppCompatActivity {

    private Button btnShowAnswer, btnNext, btnPrevious, btnCheckAnswer;
    private TextView txtQuestion, txtAnswer, txtDifficulty, txtCategory, txtQuestionCount;
    private TextView txtScore, txtLevel, txtFeedback;
    private EditText etUserAnswer;
    private LinearLayout categoryContainer, answerCard, scoreCard;

    private QuestionRepository repository;
    private AnswerEvaluator evaluator;
    private Question currentQuestion;
    private String currentCategory = "Java";
    private int questionIndex = 0;
    private boolean answerShown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initializeViews();

        // Repository and Evaluator
        repository = new QuestionRepository();
        evaluator = new AnswerEvaluator();

        // Setup category buttons
        setupCategoryButtons();

        // Load default question
        loadQuestion("Java");

        // Show Answer button
        btnShowAnswer.setOnClickListener(v -> toggleAnswer());

        // Next Question button
        btnNext.setOnClickListener(v -> nextQuestion());

        // Previous Question button
        btnPrevious.setOnClickListener(v -> previousQuestion());

        // Check Answer button
        btnCheckAnswer.setOnClickListener(v -> checkUserAnswer());
    }

    private void initializeViews() {
        categoryContainer = findViewById(R.id.categoryContainer);
        btnShowAnswer = findViewById(R.id.btnShowAnswer);
        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnCheckAnswer = findViewById(R.id.btnCheckAnswer);
        
        txtQuestion = findViewById(R.id.txtQuestion);
        txtAnswer = findViewById(R.id.txtAnswer);
        txtDifficulty = findViewById(R.id.txtDifficulty);
        txtCategory = findViewById(R.id.txtCategory);
        txtQuestionCount = findViewById(R.id.txtQuestionCount);
        
        etUserAnswer = findViewById(R.id.etUserAnswer);
        scoreCard = findViewById(R.id.scoreCard);
        txtScore = findViewById(R.id.txtScore);
        txtLevel = findViewById(R.id.txtLevel);
        txtFeedback = findViewById(R.id.txtFeedback);
        
        answerCard = findViewById(R.id.answerCard);
    }

    private void setupCategoryButtons() {
        String[] categories = {"Java", "Android", "DSA", "SQL", "System Design", "HR"};
        int[] categoryColors = {
                R.color.category_java,
                R.color.category_android,
                R.color.category_dsa,
                R.color.category_sql,
                R.color.category_system_design,
                R.color.category_hr
        };

        for (int i = 0; i < categories.length; i++) {
            final String category = categories[i];
            final int colorResId = categoryColors[i];

            Button btn = new Button(this);
            btn.setText(category);
            btn.setTextSize(12);
            btn.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            btn.setBackgroundColor(ContextCompat.getColor(this, colorResId));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
            );
            params.setMargins(4, 0, 4, 0);
            btn.setLayoutParams(params);

            btn.setOnClickListener(v -> {
                currentCategory = category;
                questionIndex = 0;
                answerShown = false;
                loadQuestion(category);
                updateCategoryButtonStates(category);
            });

            categoryContainer.addView(btn);
        }

        updateCategoryButtonStates("Java");
    }

    private void updateCategoryButtonStates(String selectedCategory) {
        for (int i = 0; i < categoryContainer.getChildCount(); i++) {
            Button btn = (Button) categoryContainer.getChildAt(i);
            if (btn.getText().toString().equals(selectedCategory)) {
                btn.setAlpha(1f);
                btn.setPadding(btn.getPaddingLeft() + 4, btn.getPaddingTop(), btn.getPaddingRight() + 4, btn.getPaddingBottom());
            } else {
                btn.setAlpha(0.6f);
            }
        }
    }

    private void loadQuestion(String category) {
        currentCategory = category;
        answerShown = false;

        currentQuestion = repository.getRandomQuestion(category);

        // Animate question in
        txtQuestion.setAlpha(0f);
        txtQuestion.animate()
                .alpha(1f)
                .setDuration(400)
                .start();

        // Update all views
        txtQuestion.setText(currentQuestion.getQuestion());
        txtAnswer.setText(currentQuestion.getAnswer());
        txtDifficulty.setText("Difficulty: " + currentQuestion.getDifficulty());
        txtCategory.setText("Category: " + currentQuestion.getCategory());

        // Set difficulty color
        int difficultyColor = getDifficultyColor(currentQuestion.getDifficulty());
        txtDifficulty.setTextColor(difficultyColor);

        // Hide answer and score cards
        answerCard.setVisibility(View.GONE);
        scoreCard.setVisibility(View.GONE);
        btnShowAnswer.setText("Show Answer");

        // Clear user answer
        etUserAnswer.setText("");

        // Update question count
        int totalQuestions = repository.getQuestionsByCategory(category).size();
        txtQuestionCount.setText("Question " + (questionIndex + 1) + " of " + totalQuestions);
    }

    private int getDifficultyColor(String difficulty) {
        switch (difficulty) {
            case "Easy":
                return ContextCompat.getColor(this, R.color.difficulty_easy);
            case "Hard":
                return ContextCompat.getColor(this, R.color.difficulty_hard);
            default:
                return ContextCompat.getColor(this, R.color.difficulty_medium);
        }
    }

    private void toggleAnswer() {
        if (answerShown) {
            answerCard.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .withEndAction(() -> answerCard.setVisibility(View.GONE))
                    .start();
            btnShowAnswer.setText("Show Answer");
            answerShown = false;
        } else {
            answerCard.setVisibility(View.VISIBLE);
            answerCard.setAlpha(0f);
            answerCard.animate()
                    .alpha(1f)
                    .setDuration(500)
                    .start();
            btnShowAnswer.setText("Hide Answer");
            answerShown = true;
        }
    }

    private void nextQuestion() {
        txtQuestion.animate()
                .alpha(0f)
                .setDuration(200)
                .withEndAction(() -> {
                    questionIndex++;
                    loadQuestion(currentCategory);
                    txtQuestion.setAlpha(1f);
                })
                .start();
    }

    private void previousQuestion() {
        if (questionIndex > 0) {
            txtQuestion.animate()
                    .alpha(0f)
                    .setDuration(200)
                    .withEndAction(() -> {
                        questionIndex--;
                        loadQuestion(currentCategory);
                        txtQuestion.setAlpha(1f);
                    })
                    .start();
        }
    }

    private void checkUserAnswer() {
        String userAnswer = etUserAnswer.getText().toString();
        String correctAnswer = currentQuestion.getAnswer();

        // Evaluate the answer
        com.example.interviewquestiongenerator.utils.ScoringResult result = evaluator.evaluateAnswer(userAnswer, correctAnswer);

        // Update score card
        txtScore.setText(result.getScore() + "%");
        txtLevel.setText("Level: " + result.getLevel());
        txtFeedback.setText(result.getFeedback());

        // Set score color based on score
        int scoreColor = getScoreColor(result.getScore());
        txtScore.setTextColor(ContextCompat.getColor(this, scoreColor));

        // Show score card with animation
        scoreCard.setVisibility(View.VISIBLE);
        scoreCard.setAlpha(0f);
        scoreCard.animate()
                .alpha(1f)
                .setDuration(500)
                .start();
    }

    private int getScoreColor(int score) {
        if (score >= 80) {
            return R.color.difficulty_easy;      // Green for excellent
        } else if (score >= 60) {
            return R.color.difficulty_medium;    // Orange for good
        } else {
            return R.color.difficulty_hard;      // Red for poor
        }
    }

}
