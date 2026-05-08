package fr.unice.polytech.utils.logger;

public class Logger {

    private static LogLevel level = LogLevel.OFF;

    private Logger() {}

    public static void setLevel(LogLevel newLevel) {
        level = newLevel;
    }

    private static String getCallerClass() {
        String fullName = Thread.currentThread()
                .getStackTrace()[3]
                .getClassName();
        return fullName.substring(fullName.lastIndexOf('.') + 1);
    }

    public static void log(String message) {
        if (level == LogLevel.OFF) return;

        String caller = getCallerClass();
        System.out.println("[" + caller + "] : " + message);
    }

    public static void moreInfo(String message) {
        if (level != LogLevel.VERBOSE_ALL) return;

        String caller = getCallerClass();
        System.out.println("[" + caller + "] : " + message);
    }

    public static void logSpace(){
        if(level == LogLevel.OFF) return;
        System.out.println();
    }
}
