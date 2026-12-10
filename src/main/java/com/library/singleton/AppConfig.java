package main.java.com.library.singleton;

public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();
    private final int loanPeriodDays = 14;

    private AppConfig() { }
    public static AppConfig getInstance() { return INSTANCE; }
    public int getLoanPeriodDays() { return loanPeriodDays; }
}
