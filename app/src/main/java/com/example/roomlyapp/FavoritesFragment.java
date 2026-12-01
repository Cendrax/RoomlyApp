package com.example.roomlyapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FavoritesFragment extends Fragment {
    private RecyclerView rvFavorites;
    private TextView tvEmpty;

    public FavoritesFragment() {
        super(R.layout.fragment_favorites);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        rvFavorites = view.findViewById(R.id.rvFavorites);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        rvFavorites.setLayoutManager(new LinearLayoutManager(requireContext()));
        loadFavorites();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (rvFavorites != null) loadFavorites();
    }

    private void loadFavorites() {
        SharedPreferences prefs = requireContext()
                .getSharedPreferences("roomly_prefs", Context.MODE_PRIVATE);
        Set<String> favs = prefs.getStringSet("favorites", new HashSet<>());

        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < ProfileData.names.length; i++) {
            if (favs.contains(ProfileData.names[i])) idx.add(i);
        }

        int size = idx.size();
        String[] n = new String[size], l = new String[size], t1 = new String[size],
                t2 = new String[size], m = new String[size];
        for (int i = 0; i < size; i++) {
            int j = idx.get(i);
            n[i] = ProfileData.names[j];
            l[i] = ProfileData.locations[j];
            t1[i] = ProfileData.tags1[j];
            t2[i] = ProfileData.tags2[j];
            m[i] = ProfileData.matches[j];
        }

        // the last argument reloads this list when a star is toggled here
        rvFavorites.setAdapter(new ProfileAdapter(requireContext(), n, l, t1, t2, m,
                this::loadFavorites));

        boolean empty = size == 0;
        tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
        rvFavorites.setVisibility(empty ? View.GONE : View.VISIBLE);
    }
}