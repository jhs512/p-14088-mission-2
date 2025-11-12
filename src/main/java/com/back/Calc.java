package com.back;

import java.util.Arrays;

public class Calc {
    public static int run(String str) {
        str = str.trim();

        while (str.contains("(")) {
            int openIdx = str.lastIndexOf("(");
            int closeIdx = str.indexOf(")", openIdx);
            String sub = str.substring(openIdx + 1, closeIdx);
            int result = run(sub);
            str = str.substring(0, openIdx) + result + str.substring(closeIdx + 1);
            str = str.trim();
        }

        str = str.replace(" - ", " + -");

        return Arrays.stream(str.split(" \\+ "))
                .mapToInt(Calc::multiply)
                .sum();
    }

    private static int multiply(String str) {
        return Arrays.stream(str.trim().split(" \\* "))
                .mapToInt(s -> Integer.parseInt(s.trim()))
                .reduce(1, (a, b) -> a * b);
    }
}