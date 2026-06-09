package com.saucedemo.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

public class RandomDataGenerator {
    private static final Logger logger = LogManager.getLogger(RandomDataGenerator.class);
    private static final Random random = new Random();

    private static final String[] FIRST_NAMES = {"Alex", "Emily", "Jordan", "Taylor", "Morgan", "Casey", "Skyler", "Jamie", "Robin", "Drew"};
    private static final String[] LAST_NAMES = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Miller", "Davis", "Garcia", "Rodriguez", "Wilson"};

    /**
     * Generates a random first name from standard set.
     */
    public static String getFirstName() {
        String name = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        logger.debug("Generated random first name: " + name);
        return name;
    }

    /**
     * Generates a random last name from standard set.
     */
    public static String getLastName() {
        String name = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        logger.debug("Generated random last name: " + name);
        return name;
    }

    /**
     * Generates a random ZIP or postal code of length 5 (digits).
     */
    public static String getZipCode() {
        int zip = 10000 + random.nextInt(90000);
        String zipStr = String.valueOf(zip);
        logger.debug("Generated random zip code: " + zipStr);
        return zipStr;
    }
}
