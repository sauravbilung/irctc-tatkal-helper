package com.tatkalhelper;

import com.microsoft.playwright.*;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class BookingBot {

    private final BookingConfig config;

    public BookingBot(BookingConfig config) {
        this.config = config;
    }

    public void start() {
        try (Playwright playwright = Playwright.create(
                new Playwright.CreateOptions()
                        .setEnv(Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1"))
        )) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setChannel("chrome")
                            .setHeadless(false)
                            .setSlowMo(50)
            );

            Page page = browser.newPage();

            page.navigate("https://www.irctc.co.in/nget/train-search");

            login(page);

            log.info("After login, press ENTER here to continue...");
            new java.util.Scanner(System.in).nextLine();

            fillJourneyDetails(page);

            log.info("Select train/class manually if needed, then press ENTER...");
            new java.util.Scanner(System.in).nextLine();

            fillPassengerDetails(page);

            log.info("Passenger details filled. Complete CAPTCHA/OTP/payment manually.");
            page.pause();
        }
    }

    private void login(Page page) {
        page.click("text=LOGIN");

        page.fill("input[formcontrolname='userid']", config.irctcUsername);
        page.fill("input[formcontrolname='password']", config.irctcPassword);

        log.info("Fill CAPTCHA manually and click Sign In.");
    }

    private void fillJourneyDetails(Page page) {
        page.fill("input[aria-controls='pr_id_1_list']", config.fromStation);
        page.keyboard().press("Enter");

        page.fill("input[aria-controls='pr_id_2_list']", config.toStation);
        page.keyboard().press("Enter");

        page.fill("input[placeholder='Journey Date(dd-mm-yyyy)*']", config.journeyDate);

        page.click("text=" + config.quota);

        page.click("button:has-text('Search')");
    }

    private void fillPassengerDetails(Page page) {
        for (int i = 0; i < config.passengers.size(); i++) {
            BookingConfig.Passenger p = config.passengers.get(i);

            page.fill("input[placeholder='Name']", p.name);
            page.fill("input[placeholder='Age']", String.valueOf(p.age));

            page.selectOption("select[formcontrolname='passengerGender']", p.gender);
            page.selectOption("select[formcontrolname='passengerBerthChoice']", p.berthPreference);
        }

        try {
            page.click("text=" + config.paymentMode);
        } catch (Exception ignored) {
            log.warn("Payment mode selector may need manual selection.");
        }
    }
}
