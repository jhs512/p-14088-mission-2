package com.back;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Calc3 {
    public static Map<String, Integer> opMap;

    public static int run(String string) {
        List<String> tokens = stringTokenizer(string);
//        System.out.println("tokens = " + tokens);
        opMap = new HashMap<>();
        opMap.put("*", 1);
        opMap.put("/", 1);
        opMap.put("+", 0);
        opMap.put("-", 0);

        return solve(tokens);
    }

    public static int solve(List<String> tokens) {

        tokens = removeParenthesis(tokens);

        int pCnt = 0;
        for (int i = tokens.size() - 1; i >= 0; i--) {
            String token = tokens.get(i);

            if (token.equals(")"))
                pCnt++;
            else if (token.equals("("))
                pCnt--;

            if (pCnt == 0 && (token.equals("+") || token.equals("-"))) {
                int left = solve(tokens.subList(0, i));
                int right = solve(tokens.subList(i + 1, tokens.size()));

                if (token.equals("+")) {
                    return left + right;
                } else {
                    return left - right;
                }
            }
        }
        pCnt = 0;
        for (int i = tokens.size() - 1; i >= 0; i--) {
            String token = tokens.get(i);

            if (token.equals(")"))
                pCnt++;
            else if (token.equals("("))
                pCnt--;

            if (pCnt == 0 && (token.equals("*") || token.equals("/"))) {
                int left = solve(tokens.subList(0, i));
                int right = solve(tokens.subList(i+1, tokens.size()));

                if (token.equals("*")) {
                    return left * right;
                } else {
                    return left / right;
                }
            }
        }

        if (tokens.get(0).equals("u")) {
            return -solve(tokens.subList(1, tokens.size()));
        }

        return Integer.parseInt(tokens.get(0));
    }

    private static List<String> removeParenthesis(List<String> tokens) {
        while (tokens.size() >= 2 && tokens.get(0).equals("(") && tokens.get(tokens.size()-1).equals(")"))
            tokens = new ArrayList<>(tokens.subList(1, tokens.size()-1));
        return tokens;

    }

    private static List<String> stringTokenizer(String string) {
        List<String> tokens = new ArrayList<>();
        int n = string.length();
        int i = 0;

        boolean unary = true;

        while (i < n) {
            char c = string.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            if(Character.isDigit(c)) {
                StringBuilder num = new StringBuilder();
                while (i < n && Character.isDigit(string.charAt(i))) {
                    num.append(string.charAt(i));
                    i++;
                }
                tokens.add(num.toString());
                unary = false;
                continue;
            }
            switch (c) {
                case '*', '/', '+' -> {
                    tokens.add(String.valueOf(c));
                    i++;
                    unary = true;
                }
                case '-' -> {
                    if (unary) {
                        if (i+1 < n && Character.isDigit(string.charAt(i+1))) {
                            StringBuilder num = new StringBuilder();
                            num.append("-");
                            i++;

                            while (i < n && Character.isDigit(string.charAt(i))) {
                                num.append(string.charAt(i));
                                i++;
                            }
                            tokens.add(num.toString());
                            unary = false;
                        } else if (i+1 < n && string.charAt(i+1) == '(') {
                            tokens.add("u");
                            i++;
                            unary = true;
                        }
                    } else {
                        tokens.add("-");
                        i++;
                        unary = true;
                    }
                }
                case '(' -> {
                    tokens.add("(");
                    i++;
                    unary = true;
                }
                case ')' -> {
                    tokens.add(")");
                    i++;
                    unary = false;
                }
                default -> throw new IllegalArgumentException("식에 해당하지 않는 문자 입니다." + c);
            }
        }
        return tokens;
    }
}