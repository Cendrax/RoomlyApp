package com.example.roomlyapp;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.ArrayList;

@Entity
public class Profile {
    @PrimaryKey(autoGenerate = true)
    int profileID;
    int userID;
    String bio;
    String location;
    String tag1;
    String tag2;
    int matchPercent;
    int grad;

    public Profile() {

    }

    public Profile (int userID, String bio, String location, String[] tags, int grad, int matchPercent) {
        this.userID = userID;
        this.bio = bio;
        this.location = location;
        this.tag1 = tags[0];
        this.tag2 = tags[1];
        this.grad = grad;
        this.matchPercent = matchPercent;
    }

    // prefer having 2 tags, maybe enforce 2 tags
    public Profile (int userID, String bio, String location, String tag, int grad, int matchPercent) {
        this.userID = userID;
        this.bio = bio;
        this.location = location;
        this.tag1 = tag;
        this.tag2 = "no tag2!";
        this.grad = grad;
        this.matchPercent = matchPercent;
    }

}
