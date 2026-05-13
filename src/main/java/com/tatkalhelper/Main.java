package com.tatkalhelper;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        BookingConfig config = mapper.readValue(
                new File("config/booking.json"),
                BookingConfig.class
        );

        BookingBot bot = new BookingBot(config);
        bot.start();
    }
}