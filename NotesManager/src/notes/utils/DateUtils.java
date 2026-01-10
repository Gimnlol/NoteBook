package notes.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {
    public boolean isValidDateTime(String dateTime) {
        if(dateTime == null) {
            return false;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("YYYY-MM-DD HH:mm");
            LocalDateTime.parse(dateTime, formatter);
            return true;
            
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
