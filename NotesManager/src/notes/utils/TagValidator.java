package notes.utils;

public class TagValidator {
    public boolean isValidTag(String tag) {
        if(tag == null) {
            return false;
        }

        if(!(tag.length() >= 2 && tag.length() <= 20)) {
            return false;
        }

        for(int i = 0; i < tag.length(); i++) {
            char c = tag.charAt(i);
            if(!Character.isDigit(c) && !Character.isLetter(c) && c != '-') {
                return false;
            }
        }

        String newTag = tag.toLowerCase();
        if(!tag.equals(newTag)) {
            return false;
        }

        return true;
    }
}
