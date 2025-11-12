package com.back;

import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calc {
    public static int run(String input) {
        if (input.contains("(")){
            return returnSum(returnBrace(input));
        }
        else if (input.contains("*")){
            return returnSum(returnMul(input));
        }else{
            return returnSum(input);
        }

    }

    private static int returnSum(String s) {
        if (s.trim().matches("^[+-]?\\d+$")){
            return Integer.parseInt(s.trim());
        }
        if (!s.contains("+")){
            String[] minusSplit = s.split("-");
            int sum = 0;
            boolean first = true;
            for(String part : minusSplit){
                if(first){
                    sum += Integer.parseInt(part.trim());
                    first = false;
                } else {
                    sum -= Integer.parseInt(part.trim());
                }
            }
            return sum;
        }
        String[] plusSplit = s.split("\\+",2);
        return returnSum(plusSplit[0]) + returnSum(plusSplit[1]);
    }

    private static String returnMul(String input){
        if (!input.contains("*")){
            return input;
        }
        Pattern pattern = Pattern.compile("(-?\\d+)\\s?\\*\\s?(-?\\d+)");
        Matcher matcher = pattern.matcher(input);

        //System.out.println("구분======");
        String result = "";
        while(matcher.find()){
            //System.out.println(matcher.group(1));
            //System.out.println(matcher.group(2));
            int mul = Integer.parseInt(matcher.group(1)) * Integer.parseInt(matcher.group(2));
            result = input.substring(0,matcher.start()) + String.valueOf(mul) + input.substring(matcher.end());
        }
        //System.out.println(result);

        return returnMul(result);
    }

    private static String returnBrace(String input){
        if (!input.contains("(")){
            return String.valueOf(returnSum(returnMul(input)));
        }
        System.out.println("구분=====brace");
        Pattern pattern = Pattern.compile("\\((.+)\\)");
        Matcher matcher = pattern.matcher(input);
        String result = "";
        while(matcher.find()){
            //String replacement = String.valueOf(returnSum(returnMul(matcher.group(1))));
            result = input.substring(0,matcher.start()) + returnBrace(matcher.group(1)) + input.substring(matcher.end());
        }
        System.out.println(result);

        return returnBrace(result);
    }
}
