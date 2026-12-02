package com.example.roomlyapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.concurrent.Executors;

public class HomeFragment extends Fragment {

    public HomeFragment(){

    }

    @Override
    public @Nullable View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View inflatedView = inflater.inflate(R.layout.activity_main_roomly, container, false);

        NavigationView nav = inflatedView.findViewById(R.id.navigationView);
        MenuItem nightItem = nav.getMenu().findItem(R.id.night_mode_Switch);
        Switch nightToggle = nightItem.getActionView().findViewById(R.id.nightModeToggle);
        DrawerLayout drawer = inflatedView.findViewById(R.id.drawerLayout);

        TextView profileName = inflatedView.findViewById(R.id.profileNameLabel);
        User currentUser = ((MainActivity) requireActivity()).getCurrentUser();
        RecyclerView rv = inflatedView.findViewById(R.id.rvProfiles);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        RoomlyDatabase db = RoomlyDatabase.getInstance(requireContext());
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Profile> profiles = db.profileDAO().getProfiles();

            if (profiles != null && !profiles.isEmpty()) {
                int size = profiles.size();
                String[] names = new String[size];
                String[] locations = new String[size];
                String[] tags1 = new String[size];
                String[] tags2 = new String[size];
                String[] matches = new String[size];

                for (int i = 0; i < size; i++) {
                    Profile p = profiles.get(i);
                    User u = db.userDAO().getUser(p.userID);

                    names[i] = (u != null) ? u.fName + " " + u.lName : "User #" + p.userID;
                    locations[i] = (p.location != null) ? p.location : "";
                    tags1[i] = (p.tag1 != null) ? p.tag1 : "";
                    tags2[i] = (p.tag2 != null) ? p.tag2 : "";
                    matches[i] = p.matchPercent + "% Match";
                }

                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> {
                        rv.setAdapter(new ProfileAdapter(requireContext(), names, locations, tags1, tags2, matches));
                    });
                }
            } else {
                // use sample data
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> {
                        rv.setAdapter(new ProfileAdapter(requireContext(), ProfileData.names, ProfileData.locations,
                                ProfileData.tags1, ProfileData.tags2, ProfileData.matches));
                    });
                }
            }
        });
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(new ProfileAdapter(requireContext(), ProfileData.names, ProfileData.locations,
                ProfileData.tags1, ProfileData.tags2, ProfileData.matches));

        //navigate to chat screen
        inflatedView.findViewById(R.id.chatButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) requireActivity()).navigateTo(ChatListFragment.class, true);
            }
        });

        //night mode
        nightToggle.setChecked(AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES);
        nightToggle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@androidx.annotation.NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked)
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                else
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        //menu buttons
        inflatedView.findViewById(R.id.menuButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawer.openDrawer(GravityCompat.START);
            }
        });

        nav.getHeaderView(0).findViewById(R.id.closeMenuButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawer.closeDrawer(GravityCompat.START);
            }
        });

        //menu items
        nav.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@androidx.annotation.NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.nav_settings) {
                    drawer.closeDrawer(GravityCompat.START);
                    ((MainActivity) requireActivity()).navigateTo(SettingsFragment.class, true);
                    return true;
                }
                return false;
            }
        });

        //open own profile
        inflatedView.findViewById(R.id.profileIconButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) requireActivity()).navigateTo(ProfileFragment.class, true);
            }
        });

        return inflatedView;
    }
}