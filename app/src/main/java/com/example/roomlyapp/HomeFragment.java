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
        if (currentUser != null) {
            profileName.setText(currentUser.fName + " " + currentUser.lName);
        }

        //profile data now lives in ProfileData.java so the Favorites screen can use it too
        RecyclerView rv = inflatedView.findViewById(R.id.rvProfiles);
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