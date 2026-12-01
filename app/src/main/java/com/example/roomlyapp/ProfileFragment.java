package com.example.roomlyapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class ProfileFragment extends Fragment {
    public static final String ARG_NAME = "name";
    public static final String ARG_LOCATION = "location";
    public static final String ARG_TAG1 = "tag1";
    public static final String ARG_TAG2 = "tag2";
    public static final String ARG_MATCH = "match";
    public static final String ARG_IS_OTHER_USER = "isOtherUser";

    public ProfileFragment() {
        super(R.layout.profilepage_activity_main);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.btnBack).setOnClickListener(view1 -> requireActivity().getOnBackPressedDispatcher().onBackPressed());

        Bundle args = getArguments();
        boolean isOtherUser = args != null && args.getBoolean(ARG_IS_OTHER_USER, false);
        view.findViewById(R.id.btnEdit).setVisibility(isOtherUser ? View.GONE : View.VISIBLE);
        view.findViewById(R.id.btnMessage).setVisibility(isOtherUser ? View.VISIBLE : View.GONE);

        if (args != null) {
            ((TextView) view.findViewById(R.id.tvProfileInfo)).setText(args.getString(ARG_NAME, ""));
            ((TextView) view.findViewById(R.id.tvLocation)).setText(args.getString(ARG_LOCATION, ""));
            ((TextView) view.findViewById(R.id.tvTag1)).setText(args.getString(ARG_TAG1, ""));
            ((TextView) view.findViewById(R.id.tvTag2)).setText(args.getString(ARG_TAG2, ""));
            ((TextView) view.findViewById(R.id.tvTag3)).setText(args.getString(ARG_MATCH, ""));
        }

        view.findViewById(R.id.btnMessage).setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateTo(ChatFragment.class, true));
    }
}
