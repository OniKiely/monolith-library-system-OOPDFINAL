package main.java.com.library.singleton;

public final class AppLogger {
    private static final AppLogger INSTANCE = new AppLogger();
    private AppLogger() { }
    public static AppLogger getInstance() { return INSTANCE; }
    public void info(String message) { System.out.println("[INFO] " + message); }
    public void error(String message) { System.err.println("[ERROR] " + message); }
}
