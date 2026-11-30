package com.example.roomlyapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SurveyFragment extends Fragment {
    public SurveyFragment(){
        super(R.layout.survey);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.survey, container, false);

        // Submit button navigates back to SettingsFragment
        Button submit = inflatedView.findViewById(R.id.button2);
        if (submit != null) {
            submit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((MainActivity) requireActivity()).navigateTo(SettingsFragment.class, false);
                }
            });
        }

        return inflatedView;
    }
}
