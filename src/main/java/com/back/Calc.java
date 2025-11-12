package com.back;

public class Calc {
    public static int run(String input) {
        if (input.contains("*")){
            String[] s = input.split("\\*");
            int mul = 1;
            for(String part : s){
                mul *= Integer.parseInt(part.trim());
            }
            return mul;
        }else{
            return returnSum(input);
        }

    }

    private static int returnSum(String s) {
        if (s.chars().allMatch(Character::isDigit)){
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
}
