package org.example.config;

public final class Config {

    private Config() {}

    public static String browser() {
        return System.getProperty("browser", "chrome").toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static int timeoutSeconds() {
        return Integer.parseInt(System.getProperty("timeoutSeconds", "10"));
    }

    public static String baseUrl() {
        return System.getProperty("baseUrl", "https://parabank.parasoft.com/parabank/index.htm");
    }

    public static String username() {
        return System.getProperty("username", "john");
    }

    public static String password() {
        return System.getProperty("password", "demo");
    }



}
