# TatkalBookingApp

A small Java automation helper that uses Playwright to open IRCTC, fill configured booking details, and pause for manual CAPTCHA, OTP, and payment steps.

## What It Does

- Opens IRCTC train search in Chrome.
- Fills the login username and password from `config/booking.json`.
- Waits for you to solve CAPTCHA and sign in manually.
- Fills journey details from the config file.
- Waits for you to select train/class if needed.
- Fills passenger details.
- Leaves CAPTCHA, OTP, and payment completion to you.

## Requirements

- Java JDK 17 or newer
- Google Chrome installed
- Internet access

Check Java:

```bash
java -version
```

## Configuration

Edit:

```bash
config/booking.json
```

Use real values only on your local machine. Do not push real credentials or passenger details.

The checked-in file should keep dummy values like:

```json
{
  "irctcUsername": "YOUR_IRCTC_USERNAME",
  "irctcPassword": "YOUR_IRCTC_PASSWORD",
  "fromStation": "VSKP",
  "toStation": "SBC",
  "journeyDate": "16-05-2026",
  "quota": "TATKAL",
  "travelClass": "3A",
  "passengers": [
    {
      "name": "Passenger One",
      "age": 30,
      "gender": "Male",
      "berthPreference": "Lower"
    }
  ],
  "paymentMode": "UPI"
}
```

## Run

From the project root:

```bash
./gradlew run
```

The app is configured to use your installed Google Chrome:

```java
.setChannel("chrome")
```

It also sets `PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1` so Playwright does not download its own Chromium, Firefox, or WebKit browser bundles.

## Important Safety Notes

- Do not automate CAPTCHA, OTP, or final payment.
- Do not commit real credentials or passenger personal information.
- If a real password was ever committed or shared, rotate it before pushing the repository.
- IRCTC page selectors can change, so this bot may need maintenance when the website changes.
