package lab3.task6;

import java.io.*;
import java.time.*;

public class Logger {
    enum Level { INFO, WARNING, ERROR }

    private static final Logger INSTANCE = new Logger();
    private boolean toConsole = true;
    private String logFile = null;          // null = no file logging

    private Logger() { }
    static Logger getInstance() { return INSTANCE; }

    void setConsole(boolean on) { toConsole = on; }
    void setLogFile(String file) { logFile = file; }

    void log(Level level, String msg) {
        String line = LocalDateTime.now().withNano(0) + " [" + level + "] " + msg;
        if (toConsole) System.out.println(line);
        if (logFile != null) {
            try (PrintWriter w = new PrintWriter(new FileWriter(logFile, true))) {
                w.println(line);
            } catch (IOException e) {
                System.err.println("Logging to file failed: " + e.getMessage());
            }
        }
    }
    void info(String m)    { log(Level.INFO, m); }
    void warning(String m) { log(Level.WARNING, m); }
    void error(String m)   { log(Level.ERROR, m); }
}
