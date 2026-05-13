package com.tatkalhelper;

import java.util.List;

public class BookingConfig {
    public String irctcUsername;
    public String irctcPassword;
    public String fromStation;
    public String toStation;
    public String journeyDate;
    public String quota;
    public String travelClass;
    public String paymentMode;
    public List<Passenger> passengers;

    public static class Passenger {
        public String name;
        public int age;
        public String gender;
        public String berthPreference;
    }
}