package lab3;

import java.io.*;
import java.time.*;

/* Task 6: Logger = "the diary" of the program.
   Every message gets: date + time, a level, the text.
   Example:  2026-12-13T14:05:11 [INFO] Saved 3 students to students.csv

   SINGLETON = "only one": the whole program shares ONE Logger.
   - private constructor -> nobody outside can write "new Logger()"
   - getInstance()       -> the only way to get the one Logger */

public class Logger {

    // enum = a fixed list of choices: the 3 levels
    // INFO = normal, WARNING = something odd but we continue, ERROR = something failed
    enum Level { INFO, WARNING, ERROR }

    private static final Logger INSTANCE = new Logger();   // the ONE object
    private boolean toConsole = true;       // print to the console? (on by default)
    private String logFile = null;          // null = no file logging

    private Logger() { }                                   // private: no "new Logger()" outside
    static Logger getInstance() { return INSTANCE; }       // always gives back the same object

    void setConsole(boolean on) { toConsole = on; }        // switch console output on/off
    void setLogFile(String file) { logFile = file; }       // also write into this file

    // builds the line, then writes it to the console and/or the file
    void log(Level level, String msg) {
        String line = LocalDateTime.now().withNano(0) + " [" + level + "] " + msg;
        if (toConsole) System.out.println(line);
        if (logFile != null) {
            // try-with-resources: the file is closed automatically
            // "true" = APPEND (add at the end) instead of overwriting the file
            try (PrintWriter w = new PrintWriter(new FileWriter(logFile, true))) {
                w.println(line);
            } catch (IOException e) {
                // logging must never crash the program, so we only print a note
                System.err.println("Logging to file failed: " + e.getMessage());
            }
        }
    }

    // short-cuts, so we can write log.info("...") instead of log.log(Level.INFO, "...")
    void info(String m)    { log(Level.INFO, m); }
    void warning(String m) { log(Level.WARNING, m); }
    void error(String m)   { log(Level.ERROR, m); }
}
