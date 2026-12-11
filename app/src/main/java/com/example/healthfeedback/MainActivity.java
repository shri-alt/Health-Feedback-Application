
package com.example.healthfeedback;

import android.os.Bundle;
import android.widget.*;
import android.view.ViewGroup;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner serviceSpinner;
    RatingBar ratingBar;
    EditText commentInput;
    Button submitButton;
    LinearLayout feedbackContainer;

    ArrayList<String> feedbackList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        serviceSpinner = findViewById(R.id.serviceSpinner);
        ratingBar = findViewById(R.id.ratingBar);
        commentInput = findViewById(R.id.commentInput);
        submitButton = findViewById(R.id.submitButton);
        feedbackContainer = findViewById(R.id.feedbackContainer);

        String[] services = {
                "Doctor Consultation",
                "Nursing Services",
                "Cleanliness",
                "Hospital Facilities",
                "Waiting Time"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, services);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        serviceSpinner.setAdapter(adapter);

        submitButton.setOnClickListener(v -> submitFeedback());
    }

    private void submitFeedback() {

        String service = serviceSpinner.getSelectedItem().toString();
        float rating = ratingBar.getRating();
        String comment = commentInput.getText().toString().trim();

        if (comment.isEmpty()) {
            commentInput.setError("Please enter your comments");
            return;
        }

        String feedback = "Service: " + service +
                "\nRating: " + rating + "/5" +
                "\nComment: " + comment;

        feedbackList.add(feedback);

        TextView feedbackView = new TextView(this);
        feedbackView.setText(feedback);
        feedbackView.setTextSize(16);
        feedbackView.setTextColor(Color.BLACK);
        feedbackView.setPadding(16, 16, 16, 16);
        feedbackView.setBackgroundColor(Color.WHITE);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);

        params.setMargins(0, 8, 0, 8);

        feedbackContainer.addView(feedbackView, params);

        commentInput.setText("");
        ratingBar.setRating(3);

        Toast.makeText(this,
                "Feedback submitted successfully!",
                Toast.LENGTH_SHORT).show();
    }
}
