package com.example.roomlyapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.HashSet;
import java.util.Set;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileViewHolder> {
    private static final String PREFS = "roomly_prefs";
    private static final String KEY_FAVS = "favorites";

    private final String[] names, locations, tags1, tags2, matches;
    private final SharedPreferences prefs;
    private final Set<String> favorites;
    private final Runnable onFavoriteChanged; // null on the Home screen

    // used by HomeFragment
    public ProfileAdapter(Context context, String[] names, String[] locations,
                          String[] tags1, String[] tags2, String[] matches) {
        this(context, names, locations, tags1, tags2, matches, null);
    }

    // used by FavoritesFragment
    public ProfileAdapter(Context context, String[] names, String[] locations,
                          String[] tags1, String[] tags2, String[] matches,
                          Runnable onFavoriteChanged) {
        this.names = names;
        this.locations = locations;
        this.tags1 = tags1;
        this.tags2 = tags2;
        this.matches = matches;
        this.onFavoriteChanged = onFavoriteChanged;
        this.prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        this.favorites = new HashSet<>(prefs.getStringSet(KEY_FAVS, new HashSet<>()));
    }

    @NonNull
    @Override
    public ProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_profile, parent, false);
        return new ProfileViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileViewHolder holder, int position) {
        holder.name.setText(names[position]);
        holder.location.setText(locations[position]);
        holder.tag1.setText(tags1[position]);
        holder.tag2.setText(tags2[position]);
        holder.match.setText(matches[position]);
        updateStar(holder, favorites.contains(names[position]));
        holder.favorite.setContentDescription("Favorite " + names[position]);

        holder.favorite.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            String name = names[pos];
            boolean nowFavorite = !favorites.contains(name);
            View root = v.getRootView(); // still attached if this card disappears
            setFavorite(name, nowFavorite);
            refresh(pos);

            String msg = nowFavorite ? name + " added to favorites" : name + " removed from favorites";
            Snackbar.make(root, msg, Snackbar.LENGTH_LONG)
                    .setAction("UNDO", undoView -> {
                        setFavorite(name, !nowFavorite);
                        refresh(pos);
                    })
                    .show();
        });

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION)
                return;
            Bundle args = new Bundle();
            args.putString(ProfileFragment.ARG_NAME, names[pos]);
            args.putString(ProfileFragment.ARG_LOCATION, locations[pos]);
            args.putString(ProfileFragment.ARG_TAG1, tags1[pos]);
            args.putString(ProfileFragment.ARG_TAG2, tags2[pos]);
            args.putString(ProfileFragment.ARG_MATCH, matches[pos]);
            args.putBoolean(ProfileFragment.ARG_IS_OTHER_USER, true);
            ((MainActivity) v.getContext()).navigateTo(ProfileFragment.class, args, true);
        });
    }

    private void refresh(int pos) {
        if (onFavoriteChanged != null) onFavoriteChanged.run(); // Favorites tab: reload list
        else notifyItemChanged(pos);                            // Home: just redraw the star
    }

    private void setFavorite(String name, boolean fav) {
        if (fav) favorites.add(name); else favorites.remove(name);
        prefs.edit().putStringSet(KEY_FAVS, new HashSet<>(favorites)).apply();
    }

    private void updateStar(ProfileViewHolder holder, boolean fav) {
        holder.favorite.setColorFilter(fav ? 0xFFFFC107 : 0xFF9E9E9E);
    }

    @Override
    public int getItemCount() {
        return names.length;
    }
}