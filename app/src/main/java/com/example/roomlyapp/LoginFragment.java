package com.example.roomlyapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.concurrent.Executors;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link LoginFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class LoginFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public LoginFragment() {
        super(R.layout.login);
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment LoginFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static LoginFragment newInstance(String param1, String param2) {
        LoginFragment fragment = new LoginFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.login, container, false);
        EditText usernameEdit = inflatedView.findViewById(R.id.editTextText);
        EditText passwordEdit = inflatedView.findViewById(R.id.editTextText2);
        Button signIn = inflatedView.findViewById(R.id.button);
        Button signUp = inflatedView.findViewById(R.id.signUpButton);

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = usernameEdit.getText().toString().trim();
                String password = passwordEdit.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Please fill out all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());
                Executors.newSingleThreadExecutor().execute(() -> {
                    User user = db.userDAO().login(username, password);

                    requireActivity().runOnUiThread(() -> {
                        if (user != null) {
                            // user exists, store it as logged in user
                            ((MainActivity) requireActivity()).setCurrentUser(user);
                            // move to home fragment
                            ((MainActivity) requireActivity()).navigateTo(HomeFragment.class, false);
                        } else {
                            // user doesnt exist
                            Toast.makeText(requireContext(), "Invalid username or password!", Toast.LENGTH_SHORT).show();
                        }
                    });
                });
            }
        });

        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) requireActivity()).navigateTo(SurveyFragment.class, true);
            }
        });
        return inflatedView;
    }
}