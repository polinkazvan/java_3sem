package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class Task13A {
    private static final String WORD_SPLIT = "\\P{L}+";
    private static final Pattern SAME_ENDS = Pattern.compile("(\\p{L})\\p{L}*\\1");

    public static void main(String[] args) {
        String text = "Dad went to the dead level.\nDead DAD, a noon test! I saw Anna. aaa asa SSS skj.dlfs";

        System.out.println(findWithString(text));
        System.out.println();
        System.out.println(findWithStream(text));
    }

    static boolean hasSameEnds(String word) {
        return SAME_ENDS.matcher(word).matches();
    }

    static List<String> findWithString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        String[] words = text.toLowerCase().split(WORD_SPLIT);
        Set<String> result = new LinkedHashSet<>();

        for (String word : words) {
            if (hasSameEnds(word)) {
                result.add(word);
            }
        }
        return new ArrayList<>(result);
    }

    static List<String> findWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }

        return Arrays.stream(text.toLowerCase().split(WORD_SPLIT))
                .filter(Task13A::hasSameEnds)
                .distinct()
                .toList();
    }
}