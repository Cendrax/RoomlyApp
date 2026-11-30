package com.example.roomlyapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileViewHolder> {

    private List<Profile> profiles;
    private  String[] names;
    private  String[] locations;
    private  String[] tags1;
    private  String[] tags2;
    private  String[] matches;

    public ProfileAdapter(List<Profile> profiles) {
        this.profiles = profiles;
    }

    public void setProfiles(List<Profile> profiles) {
        this.profiles = profiles;
        this.names = null;
        this.locations = null;
        this.tags1 = null;
        this.tags2 = null;
        this.matches = null;
        notifyDataSetChanged();
    }

    public ProfileAdapter(String[] names, String[] locations, String[] tags1, String[] tags2, String[] matches){
        this.names = names;
        this.locations = locations;
        this.tags1 = tags1;
        this.tags2 = tags2;
        this.matches = matches;
    }

    @NonNull
    @Override
    public ProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_profile, parent, false);
        return new ProfileViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileViewHolder holder, int position){
        if (profiles != null) {
            Profile profile = profiles.get(position);
            holder.name.setText("Profile " + profile.profileID);
            holder.location.setText(profile.location != null ? profile.location : "");
            holder.tag1.setText(profile.tag1 != null ? profile.tag1 : "");
            holder.tag2.setText(profile.tag2 != null ? profile.tag2 : "");
            holder.match.setText("");
        } else if (names != null) {
            holder.name.setText(names[position]);
            holder.location.setText(locations != null && position < locations.length ? locations[position] : "");
            holder.tag1.setText(tags1 != null && position < tags1.length ? tags1[position] : "");
            holder.tag2.setText(tags2 != null && position < tags2.length ? tags2[position] : "");
            holder.match.setText(matches != null && position < matches.length ? matches[position] : "");
        }
    }

    @Override
    public int getItemCount(){
        if (profiles != null) {
            return profiles.size();
        } else if (names != null) {
            return names.length;
        }
        return 0;
    }
}
