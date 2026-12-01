package com.example.roomlyapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class ProfileFragment extends Fragment {
    public ProfileFragment(){
        super(R.layout.profilepage_activity_main);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.btnBack).setOnClickListener(view1 -> requireActivity().getOnBackPressedDispatcher().onBackPressed());
    }
}
