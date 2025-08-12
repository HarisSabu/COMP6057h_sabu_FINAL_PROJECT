package com.h_sabu.comp6057_final_project.models;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Session extends RealmObject {

    @PrimaryKey
    private String id = "";
    private String sport = "";
    private int participantsCount = 0;
    private String timeFrame = "";
    private int gymNumber = 0;

    // Required empty constructor for Realm
    public Session() { }

    // Getters & Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public int getParticipantsCount() {
        return participantsCount;
    }

    public void setParticipantsCount(int participantsCount) {
        this.participantsCount = participantsCount;
    }

    public String getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(String timeFrame) {
        this.timeFrame = timeFrame;
    }

    public int getGymNumber() {
        return gymNumber;
    }

    public void setGymNumber(int gymNumber) {
        this.gymNumber = gymNumber;
    }
}
