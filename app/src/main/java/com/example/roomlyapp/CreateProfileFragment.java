package com.example.roomlyapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.time.LocalDate;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.Random;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateProfileFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateProfileFragment extends Fragment {

    private String bio = "";
    private String location = "";
    private String[] tags = {"", ""};
    private int grad = 0;

    public CreateProfileFragment() {
        // Required empty public constructor
    }
    public static CreateProfileFragment newInstance() {
        CreateProfileFragment fragment = new CreateProfileFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.fragment_create_profile, container, false);
        EditText bioVal = inflatedView.findViewById(R.id.bioEditText);
        EditText locationVal = inflatedView.findViewById(R.id.locationEditText);
        EditText tag1Val = inflatedView.findViewById(R.id.tag1EditText);
        EditText tag2Val = inflatedView.findViewById(R.id.tag2EditText);
        EditText gradVal = inflatedView.findViewById(R.id.gradEditTextNumber);
        Button submit = inflatedView.findViewById(R.id.profileSubmit);


        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                User currentUser = ((MainActivity) requireActivity()).getCurrentUser();
                int userId = (currentUser != null) ? currentUser.userID : 1;
                RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());

                bio = bioVal.getText().toString().trim();
                location = locationVal.getText().toString().trim();
                tags[0] = tag1Val.getText().toString().trim();
                tags[1] = tag2Val.getText().toString().trim();
                String gradStr = gradVal.getText().toString().trim();
                if (!bio.isEmpty() && !location.isEmpty() && !tags[0].isEmpty() && !tags[1].isEmpty() && !gradStr.isEmpty()) {
                    grad = Integer.parseInt(gradStr);
                    // if person already graduated / enters an invalid graduation year
                    if (grad > LocalDate.now().getYear() + 15 || grad < LocalDate.now().getYear()) {

                        Toast.makeText(requireContext(), "Invalid graduation date!", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        Executors.newSingleThreadExecutor().execute(() -> {
                            Random rand = new Random();
                            int match = rand.nextInt(101);
                            Profile p = new Profile(userId, bio, location, tags, grad, match);
                            db.profileDAO().insertProfile(p);
                            ((MainActivity) requireActivity()).navigateTo(HomeFragment.class, false);
                        });
                    }
                }
                else {
                    Toast.makeText(requireContext(), "Please fill out all fields!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return inflatedView;
    }
}