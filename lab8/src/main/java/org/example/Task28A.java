package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Task28A {
    private static final Pattern SENTENCE_START =
            Pattern.compile("(^\\s*|[.!?…]+\\s+)([\"'«(]*)(\\p{L})");
    private static final Pattern FIRST_LETTER = Pattern.compile("^(\\s*[\"'«(]*)(\\p{L})");
    private static final Pattern SENTENCE_SPLIT = Pattern.compile("(?<=[.!?…]\\s)");

    public static void main(String[] args) {
        String text = "hELLO WORLD. this is JAVA!   what?! \"quoted\" text... and MORE\n"
                + "new line. pi is 3.14 ok. (yes) i am here… Fine.... sss ....SEFD.";

        System.out.println(transformWithString(text));
        System.out.println();
        System.out.println(transformWithStream(text));
    }

    static String capitalizeFirst(String sentence) {
        Matcher matcher = FIRST_LETTER.matcher(sentence);
        if (!matcher.find()) {
            return sentence;
        }
        return matcher.group(1) + matcher.group(2).toUpperCase() + sentence.substring(matcher.end());
    }

    static String transformWithString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        Matcher matcher = SENTENCE_START.matcher(text.toLowerCase());
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            String replacement = matcher.group(1) + matcher.group(2) + matcher.group(3).toUpperCase();
            matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    static String transformWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        return SENTENCE_SPLIT.splitAsStream(text.toLowerCase())
                .map(Task28A::capitalizeFirst)
                .collect(Collectors.joining());
    }
}