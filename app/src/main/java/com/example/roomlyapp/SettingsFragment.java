package com.example.roomlyapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.concurrent.Executors;

public class SettingsFragment extends Fragment {

    public SettingsFragment() {
        super(R.layout.settings);
    }
    // TODO: Rename and change types and number of parameters
    public static LoginFragment newInstance() {
        LoginFragment fragment = new LoginFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.settings, container, false);
        View back = inflatedView.findViewById(R.id.btnBack2);
        Button createProfile = inflatedView.findViewById(R.id.createProfile);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) requireActivity()).navigateTo(HomeFragment.class, false);
            }
        });

        createProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());
                Executors.newSingleThreadExecutor().execute(() -> {

                    User u = new User("admin", "Admin", "Account", 99, "email.com", "admin", "");
                    //Profile p = new Profile(1, "test bio", "Around", "tag 1 test", 2016, 100);
                    //db.profileDAO().insertProfile(p);
                    ((MainActivity) requireActivity()).navigateTo(CreateProfileFragment.class, true);
                });
            }
        });

        Button survey = inflatedView.findViewById(R.id.editSurvey);

        survey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) requireActivity()).navigateTo(SurveyFragment.class, true);

            }
        });

        return inflatedView;


    }
}