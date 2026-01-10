package notes.utils;

import java.util.ArrayList;
import java.util.List;

public class StringUtils {
    public String trimAndNormalize(String text) {
        if(text == null) {
            return "";
        }

        text = text.trim();
        while(text.contains("  ")) {
            text = text.replace("  ", " ");
        }

        return text;
    }

    public String normalizeTitle(String title) throws IllegalArgumentException{
        if(title == null) {
            return "";
        }

        String normalized = trimAndNormalize(title);

        if (normalized.length() < 3) {
            throw new IllegalArgumentException("Title must be at least 3 characters long");
        }

        if(!normalized.isEmpty()) {
            normalized = Character.toUpperCase(normalized.charAt(0)) + normalized.substring(1);
        }

        return normalized;
    }

    public boolean isValidTitle(String title) {
        if(title == null) {
            return false;
        }

        if(!(title.length() >= 3 && title.length() <= 100)) {
            return false;
        }

        for(int i = 0; i < title.length(); i++) {
            char c = title.charAt(i);

            if(!Character.isLetter(c) && !Character.isDigit(c) && c != ' ' && c != '-' && c != '.') {
                return false;
            }
        }

        return true;
    }

    public List<String> parseTags(String tagsString) {
        List<String> tags = new ArrayList<>();

        if (tagsString == null || tagsString.trim().isEmpty()) {
            return tags;
        }

        String[] parts = tagsString.split(",");
        for (String tag : parts) {
            String normalizedTag = tag.trim().toLowerCase();
            if(!normalizedTag.isEmpty()) {
                tags.add(normalizedTag);
            }
        }

        return tags;
    }

    public String joinTags(List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return "";
        }

        String n = "";
        for(int i = 0; i < tags.size(); i++) {
            String c = tags.get(i);
            n = n + c;
            if(i != tags.size() - 1) {
                n = n + ",";
            }
        }

        return n;
    }
}
