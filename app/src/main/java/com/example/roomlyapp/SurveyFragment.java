package com.example.roomlyapp;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

import java.util.concurrent.Executors;

public class SurveyFragment extends Fragment {
    private int colorSelected;
    private int colorUnselected = 0xFF9E9E9E;

    public SurveyFragment(){
        super(R.layout.survey);
    }

    String fName;
    String lName;
    String userName;
    String password;
    int age;
    String gender = ""; // "Male", "Female"

    private Button maleButton;
    private Button femaleButton;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.survey, container, false);
        Button submit = inflatedView.findViewById(R.id.button2);
        EditText fNameVal = inflatedView.findViewById(R.id.firstName2);
        EditText lNameVal = inflatedView.findViewById(R.id.lastName2);
        EditText userNameVal = inflatedView.findViewById(R.id.userName);
        EditText passwordVal = inflatedView.findViewById(R.id.password);
        EditText ageVal = inflatedView.findViewById(R.id.age_s);
        maleButton = inflatedView.findViewById(R.id.gender_s);
        femaleButton = inflatedView.findViewById(R.id.gender2_s);

        TypedValue tv = new TypedValue();
        requireContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, tv, true);
        colorSelected = tv.data;

        // restore the choice after rotation
        if (savedInstanceState != null) {
            gender = savedInstanceState.getString("gender", "");
        }
        updateGenderButtons();

        maleButton.setOnClickListener(v -> {
            gender = "Male";
            updateGenderButtons();
        });
        femaleButton.setOnClickListener(v -> {
            gender = "Female";
            updateGenderButtons();
        });

        if (submit != null) {
            submit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());
                    fName = fNameVal.getText().toString().trim();
                    lName = lNameVal.getText().toString().trim();
                    userName = userNameVal.getText().toString().trim();
                    password = passwordVal.getText().toString().trim();
                    String ageText = ageVal.getText().toString().trim();

                    if (fName.isEmpty() || lName.isEmpty() || userName.isEmpty()
                            || password.isEmpty() || ageText.isEmpty()) {
                        Toast.makeText(requireContext(), "Please fill out all fields!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (gender.isEmpty()) {
                        Snackbar.make(view, "Please choose Male or Female", Snackbar.LENGTH_LONG).show();
                        return;
                    }

                    try {
                        age = Integer.parseInt(ageText);
                    } catch (NumberFormatException e) {
                        ageVal.setError("Enter a valid age");
                        return;
                    }

                    if (age < 18 || age > 115) {
                        Toast.makeText(requireContext(), "Invalid age!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Executors.newSingleThreadExecutor().execute(() -> {
                        User u = new User(userName, fName, lName, age, gender, password, "");
                        db.userDAO().insertUser(u);
                        ((MainActivity) requireActivity()).setCurrentUser(u);
                        ((MainActivity) requireActivity()).navigateTo(HomeFragment.class, false);
                    });
                }
            });
        }
        return inflatedView;
    }

    // highlight the selected button, gray out the other
    private void updateGenderButtons() {
        maleButton.setBackgroundTintList(ColorStateList.valueOf(
                gender.equals("Male") ? colorSelected : colorUnselected));
        femaleButton.setBackgroundTintList(ColorStateList.valueOf(
                gender.equals("Female") ? colorSelected : colorUnselected));
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("gender", gender);
    }
}