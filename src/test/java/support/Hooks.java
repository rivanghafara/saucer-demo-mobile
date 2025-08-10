package support;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

public class Hooks {

    @BeforeAll
    public static void globalSetup() {
        DriverFactory.initDriver();
    }

    @AfterAll
    public static void globalTeardown() {
        DriverFactory.quitDriver();
    }
}