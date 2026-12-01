package com.example.roomlyapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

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
        User currentUser = ((MainActivity) requireActivity()).getCurrentUser();

        Button logout = inflatedView.findViewById(R.id.logout);
        Button createProfile = inflatedView.findViewById(R.id.createProfile);
        EditText firstNameVal = inflatedView.findViewById(R.id.firstName);
        EditText lastNameVal = inflatedView.findViewById(R.id.lastName);
        EditText ageVal = inflatedView.findViewById(R.id.age);

        if (currentUser != null) {
            String firstName = currentUser.fName;
            String lastName = currentUser.lName;
            int age = currentUser.age;

            firstNameVal.setText(firstName);
            lastNameVal.setText(lastName);
            ageVal.setText(String.valueOf(age));
        }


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

                    //User u = new User("admin", "Admin", "Account", 99, "email.com", "admin", "");
                    //Profile p = new Profile(1, "test bio", "Around", "tag 1 test", 2016, 100);
                    //db.profileDAO().insertProfile(p);
                    ((MainActivity) requireActivity()).navigateTo(CreateProfileFragment.class, true);
                });
            }
        });

        Button update = inflatedView.findViewById(R.id.updateSettings);

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                User currentUser = ((MainActivity) requireActivity()).getCurrentUser();
                if (currentUser == null) {
                    Toast.makeText(requireContext(), "No active user found!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String newFirstName = firstNameVal.getText().toString().trim();
                String newLastName = lastNameVal.getText().toString().trim();
                String ageStr = ageVal.getText().toString().trim();

                if (newFirstName.isEmpty() || newLastName.isEmpty() || ageStr.isEmpty()) {
                    Toast.makeText(requireContext(), "Please fill out all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                int newAge;
                try {
                    newAge = Integer.parseInt(ageStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(requireContext(), "Please enter a valid age!", Toast.LENGTH_SHORT).show();
                    return;
                }

                currentUser.fName = newFirstName;
                currentUser.lName = newLastName;
                currentUser.age = newAge;

                RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());
                Executors.newSingleThreadExecutor().execute(() -> {
                    db.userDAO().updateUser(currentUser);
                    requireActivity().runOnUiThread(() -> {
                        Toast.makeText(requireContext(), "Settings updated successfully!", Toast.LENGTH_SHORT).show();
                    });
                });
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity activity = (MainActivity) requireActivity();
                activity.setCurrentUser(null);
                activity.getSupportFragmentManager().popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
                activity.navigateTo(LoginFragment.class, false);
            }
        });

        return inflatedView;


    }
}