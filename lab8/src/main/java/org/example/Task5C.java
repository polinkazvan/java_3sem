package org.example;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Task5C {
    private static final Pattern LETTER_GROUP = Pattern.compile("([a-zA-Z])\\1+");
    private static final Pattern CHUNK = Pattern.compile("([a-zA-Z])\\1*|[^a-zA-Z]+");

    public static void main(String[] args) {
        String text = "hellowooooooooooorld\nbookkeeper   aa11 zzZZ";

        System.out.println(compressWithString(text));
        System.out.println();
        System.out.println(compressWithStream(text));
    }

    static String compressChunk(String chunk) {
        if (LETTER_GROUP.matcher(chunk).matches()) {
            return String.valueOf(chunk.charAt(0)) + chunk.length();
        }
        return chunk;
    }

    static String compressWithString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        Matcher matcher = LETTER_GROUP.matcher(text);
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            matcher.appendReplacement(sb, compressChunk(matcher.group()));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    static String compressWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        return CHUNK.matcher(text)
                .results()
                .map(MatchResult::group)
                .map(Task5C::compressChunk)
                .collect(Collectors.joining());
    }
}