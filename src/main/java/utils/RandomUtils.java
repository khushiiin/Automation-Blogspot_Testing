package utils;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomUtils {

    // 1️⃣ Random First Name
    public static String randomFirstName() {
        return RandomStringUtils.randomAlphabetic(6);
    }

    // 2️⃣ Random Last Name
    public static String randomLastName() {
        return RandomStringUtils.randomAlphabetic(8);
    }

    // 3️⃣ Random Full Name
    public static String randomFullName() {
        return randomFirstName() + " " + randomLastName();
    }

    // 4️⃣ Random Email
    public static String randomEmail() {
        return RandomStringUtils.randomAlphabetic(5) + "@gmail.com";
    }

    // 5️⃣ Random Phone Number (10 digits)
    public static String randomPhoneNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    // 6️⃣ Random Password
    public static String randomPassword() {
        return RandomStringUtils.randomAlphanumeric(10);
    }

    // 7️⃣ Random Address
    public static String randomAddress() {
        return RandomStringUtils.randomAlphanumeric(12);
    }

    // 8️⃣ Random Zip Code
    public static String randomZipCode() {
        return RandomStringUtils.randomNumeric(6);
    }
}