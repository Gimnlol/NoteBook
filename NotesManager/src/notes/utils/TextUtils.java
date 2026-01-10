package notes.utils;

public class TextUtils {
    public boolean isValidContent(String content) {
        if(content == null) {
            return false;
        }

        if(!(content.length() >= 1 && content.length() <= 5000)) {
            return false;
        }

        return true;
    }

    public String truncateContent(String content, int maxLength) {
        if(content == null) {
            return "";
        }
        
        if(content.length() <= maxLength) {
            return content;
        }

        String newContent = "";
        if(content.length() > maxLength) {
            newContent = content.substring(0, maxLength) + "...";
        }

        return newContent;
    }

    public int countWords(String text) {
        if(text == null || text.isEmpty()) {
            return 0;
        }
        
        String[] count = text.trim().split("\\s+");

        return count.length;
    }

    public boolean searchInText(String text, String keyword) {
        if(text == null || text.isEmpty()) {
            return false;
        }

        return text.toLowerCase().contains(keyword.toLowerCase());
    }
}
