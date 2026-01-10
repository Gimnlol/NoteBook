package notes;

import java.util.List;
import notes.utils.StringUtils;
import notes.utils.TagValidator;
import notes.utils.TextUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Шаг 2: Работа со строками ===");

        StringUtils normalized = new StringUtils();
        StringUtils validatorTitle = new StringUtils();
        TagValidator validatorTag = new TagValidator();
        TextUtils text = new TextUtils();

        String raw = " my java note ";
        String new_ = normalized.normalizeTitle(raw);

        System.out.println("Title Normalization:");
        System.out.println("Raw: " + raw);
        System.out.println("Normalized: " + new_);
        System.out.println("Valid: " + validatorTitle.isValidTitle(new_));

        String rawTags = "java, OOP, PRACTICE";
        List<String> parsed = normalized.parseTags(rawTags);
        String parsedBack = normalized.joinTags(parsed);
        
        System.out.println("");
        System.out.println("Tag Processing:");
        System.out.println("Raw tags string: " + rawTags);
        System.out.println("Parsed: " + parsed);
        System.out.println("Joined back: " + parsedBack);

        String tag = "java";
        String tag1 = "j";
        String tag2 = "Java@123";

        System.out.println("");
        System.out.println("Tag Validation:");
        System.out.println("\"java\" is valid: " + validatorTag.isValidTag(tag));
        System.out.println("\"j\" is valid: " + validatorTag.isValidTag(tag1));
        System.out.println("\"Java@123\" is valid: " + validatorTag.isValidTag(tag2));

        String original = "This is a long note about Java programming and OOP concepts";
        String preview = text.truncateContent(original, 20);
        int countWords = text.countWords(original);

        System.out.println("");
        System.out.println("Content Preview:");
        System.out.println("Original: " + original);
        System.out.println("Preview (20 chars): " + preview);
        System.out.println("Word count: " + countWords);
        System.out.println("Search for 'Java': " + text.searchInText(original, "Java"));
        System.out.println("Search for 'Python': " + text.searchInText(original, "Python"));

        String hello = "Hello";
        String empty = "";

        System.out.println("");
        System.out.println("Text Validation:");
        System.out.println("\"Hello\" is valid: " + validatorTag.isValidTag(hello));
        System.out.println("\"\" is valid: " + validatorTag.isValidTag(empty));
    }
}