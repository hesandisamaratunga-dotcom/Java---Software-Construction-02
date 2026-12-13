package lab3;

/* Child 4: a FILE problem (save, load, backup, restore failed).
   "Persistence" = keeping data after the program ends (in a file).
   cause = the original Java error (IOException), kept so we can still see it. */

public class DataPersistenceException extends StudentManagementException {
    public DataPersistenceException(String message, Throwable cause) { super(message, cause); }
}
