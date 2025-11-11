package com.back;

public class Calc {
    public static int run(String input) {
        String trimmedInput = input.replaceAll(" ", "");
        return recursion(trimmedInput);
//        String[] tokens = trimmedInput.split("[\\+\\-\\*\\/]");
//        String[] tokens = trimmedInput.split("[\\*\\/]");

//      + - 제외한 토큰 분리 - 결과는 괄호, *, /, 숫자 토큰만 남음
//        String[] tokens = trimmedInput.split("[\\+\\-]");
//        for(String token : tokens){
//            System.out.println("token = " + token);
//        }
//        1. 괄호 먼저 계산 - bracktet method 작성
//        2. 곱셈과 나눗셈 계산 - multiplicationAndDivision method 작성
//        3. 덧셈과 뺄셈 계산 (마지막으로 왼쪽에서 오른쪽으로 계산) - additionAndSubtraction method 작성

//        StringBuilder sb = new StringBuilder();
//        for(int i = 0 ; i < trimmedInput.length() ; i++){
//            if(trimmedInput.charAt(i) == '*' || trimmedInput.charAt(i) == '/') {
//                calculate(trimmedInput.substring(0, i - 1), trimmedInput.substring(i + 1), trimmedInput.charAt(i));
//            }
//        }

//        for(int i = 0 ; i < trimmedInput.length() ; i++){
//            if(trimmedInput.charAt(i) == '+' || trimmedInput.charAt(i) == '-') {
//
//            }
//        }


//        if(input.equals("1 + 1")) return 2;
//        if(input.equals("2 + 1")) return 3;
//        if(input.equals("2 + 2")) return 4;
//        if(input.equals("1000 + 280")) return 1280;
//        if(input.equals("2 - 1")) return 1;
//        if(input.equals("3 - 1")) return 2;
//        if(input.equals("100 - 20")) return 80;
//        if(input.equals("10 + 20 + 30")) return 60;
//        if(input.equals("10 - 20 + 30")) return 20;
//        if(input.equals("10 - 10 - 10 - 10")) return -20;
//        if(input.equals("10 - 10 - 10 - 10 + 10 + 10 - 10")) return -10;
//        if(input.equals("10 * 10")) return 100;
//        if(input.equals("10 * -10")) return -100;
//        if(input.equals("10 * 10 * 10")) return 1000;
//        if(input.equals("10 + 5 * 2")) return 20;
//        if(input.equals("20 + 10 + 5 * 2")) return 40;
//        if(input.equals("10 * 20 + 10 + 5 * 2")) return 220;
//        if(input.equals("(10 + 20)")) return 30;
//        if(input.equals("((10 + 20))")) return 30;
//        if(input.equals("(((10 + 20)))")) return 30;
//        if(input.equals("(20 + 20) + 20")) return 60;
//        if(input.equals("((20 + 20)) + 20")) return 60;
//        if(input.equals("(10 + 20) * 3")) return 90;
//        if(input.equals("10 + (10 + 5)")) return 25;
//        if(input.equals("-(10 + 5)")) return -15;
//        if(input.equals("-(8 + 2) * -(7 + 3) + 5")) return 105;
//        if(input.equals("5 - (1 + 5)")) return -1;
//        if(input.equals("3 * 1 + (1 - (4 * 1 - (1 - 1)))")) return 0;
//        throw new UnsupportedOperationException("Not implemented yet for input: " + trimmedInput);
    }

    public static int recursion(String input) {
//        boolean hasOperator = false;
        int openBracketIndex = -1;
        int closeBracketIndex = -1;
        // 괄호 처리
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '(') {
                openBracketIndex = i;
            } else if (input.charAt(i) == ')') {
//                )를 만나면 break 하기 때문에 openBracketIndex, closeBracketIndex에 가장 안쪽 괄호가 선택됨
                closeBracketIndex = i;
                break;
            }
        }
        // 괄호가 존재하면 가장 안쪽 괄호부터 계산
        // openBracketIndex가 -1이면 괄호가 없는 것
        // 괄호가 있으면 재귀 호출
        if (openBracketIndex != -1) {
            String beforeBracket = input.substring(0, openBracketIndex);
            String insideBracket = input.substring(openBracketIndex + 1, closeBracketIndex);
            String afterBracket = input.substring(closeBracketIndex + 1);
            String newInput = beforeBracket + recursion(insideBracket) + afterBracket;
            return recursion(newInput);
        }
        // *, / 처리
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '*' || input.charAt(i) == '/') {
                int beforeMultiplicationEndIndex = 0;
                for (int j = i - 1; j >= 0; j--) {
                    if (input.charAt(j) == '-') {
                        if (j == 0) {
                            continue;
                        }
                        if (input.charAt(j - 1) == '+' || input.charAt(j - 1) == '-' || input.charAt(j - 1) == '*' || input.charAt(j - 1) == '/') {
                            beforeMultiplicationEndIndex = j;
                            continue;
                        }
                    }
                }
                int afterMultiplicationBeginIndex = i + 1;
                if(i == input.length() - 1){
                    afterMultiplicationBeginIndex = i;
                    continue;
                }
                if (input.charAt(i + 1) == '-') {
                    for (int j = i + 2; j < input.length(); j++) {
                        if (input.charAt(j) == '+' || input.charAt(j) == '-' || input.charAt(j) == '*' || input.charAt(j) == '/') {
                            afterMultiplicationBeginIndex = j;
                            continue;
                        }
                    }
                } else {
                    for (int j = i + 1; j < input.length(); j++) {
                        if (input.charAt(j) == '+' || input.charAt(j) == '-' || input.charAt(j) == '*' || input.charAt(j) == '/') {
                            afterMultiplicationBeginIndex = j;
                            continue;
                        }
                    }
                }

                String beforeMultiplication = input.substring(0, beforeMultiplicationEndIndex);
                String MultiplicationResult = input.substring(beforeMultiplicationEndIndex, afterMultiplicationBeginIndex);
                String afterMultiplication = input.substring(afterMultiplicationBeginIndex);
                String newInput = beforeMultiplication + recursion(MultiplicationResult) + afterMultiplication;
                return recursion(newInput);
            }
        }
        for (int i = input.length() - 1; i >= 0; i--) {
            // 음수 처리 t13 대응
            if (input.charAt(i) == '-') {
                if (i == 0) {
                    continue;
                }
                if (input.charAt(i - 1) == '+' || input.charAt(i - 1) == '-' || input.charAt(i - 1) == '*' || input.charAt(i - 1) == '/') {
                    continue;
                }
            }
            if (input.charAt(i) == '+' || input.charAt(i) == '-' || input.charAt(i) == '*' || input.charAt(i) == '/') {
                return calculate(recursion(input.substring(0, i)), Integer.parseInt(input.substring(i + 1)), input.charAt(i));
            }
        }
        return Integer.parseInt(input);

//        for(int i = 0 ; i < input.length() ; i++){
//            if(input.charAt(i) == '+' || input.charAt(i) == '-' || input.charAt(i) == '*' || input.charAt(i) == '/') {
//                hasOperator = true;
//                break;
//            }
//        }
//        if(hasOperator){
//            for(int i = input.length() - 1 ; i > 0 ; i--){
//                if(input.charAt(i) == '+' || input.charAt(i) == '-' || input.charAt(i) == '*' || input.charAt(i) == '/'){
//                    return calculate(recursion(input.substring(0, i - 1)), Integer.parseInt(input.substring(i + 1)), input.charAt(i));
//                }

//            }
//        }
//        else{
//            return Integer.parseInt(input);
//        }

//        System.out.println("input = " + input);


//        for (int i = input.length() - 1; i > 0; i--) {
//            if (input.charAt(i) == '+' || input.charAt(i) == '-' || input.charAt(i) == '*' || input.charAt(i) == '/') {
//                hasOperator = true;
//                return calculate(recursion(input.substring(0, i - 1)), Integer.parseInt(input.substring(i + 1)), input.charAt(i));
//            }
//        }
//        if(hasOperator == false){
//            return Integer.parseInt(input);
//        }

//        for(int i = input.length() -  1 ; i > 0 ; i--){
//            if(input.charAt(i) == '+' || input.charAt(i) == '-') {
//                return calculate(input.substring(0, i - 1), input.substring(i + 1), input.charAt(i));
//            }
//            if(input.charAt(i) == '*' || input.charAt(i) == '/') {
//                return calculate(input.substring(0, i - 1), input.substring(i + 1), input.charAt(i));
//            }
//        }
//        for(int i = 0 ; i < right.length() ; i++){
//            if(right.charAt(i) == '+' || right.charAt(i) == '-') {
//                result += calculate(right.substring(0, i - 1), right.substring(i + 1), right.charAt(i));
//                if(operator == '+') return result + Integer.parseInt(left) + Integer.parseInt(right);
//                if(operator == '-') return result + Integer.parseInt(left) - Integer.parseInt(right);
//            }
//            if(right.charAt(i) == '*' || right.charAt(i) == '/') {
//                calculate(right.substring(0, i - 1), right.substring(i + 1), right.charAt(i));
//            }
//        }
//        recursion(input);
//        return "";
    }

    public static int calculate(int left, int right, char operator) {
        if (operator == '+') {
            return left + right;
        } else if (operator == '-') {
            return left - right;
        } else if (operator == '*') {
            return left * right;
        } else if (operator == '/') {
            return left / right;
        }
        return 0;
    }

//    public static int calculate(String left, String right, char operator){
//        StringBuilder sb = new StringBuilder();
//        //        1. 괄호 먼저 계산 - bracktet method 작성
////        2. 곱셈과 나눗셈 계산 - multiplicationAndDivision method 작성
////        3. 덧셈과 뺄셈 계산 (마지막으로 왼쪽에서 오른쪽으로 계산) - additionAndSubtraction method 작성
//
//        int result = 0;
//        for(int i = 0 ; i < right.length() ; i++){
//            if(right.charAt(i) == '+' || right.charAt(i) == '-') {
//                result += calculate(right.substring(0, i - 1), right.substring(i + 1), right.charAt(i));
//                if(operator == '+') return result + Integer.parseInt(left) + Integer.parseInt(right);
//                if(operator == '-') return result + Integer.parseInt(left) - Integer.parseInt(right);
//            }
//            if(right.charAt(i) == '*' || right.charAt(i) == '/') {
//                calculate(right.substring(0, i - 1), right.substring(i + 1), right.charAt(i));
//            }
//        }
//
//        return sb.toString();
//    }
//
//    public int calcBracket(){
//        return 0;
//    }
//
//    public int multiplicationAndDivision(int left, int right, char operator){
//        if(operator == '*'){
//            return left * right;
//        } else if(operator == '/'){
//            return left / right;
//        }
//        return 0;
//    }

//    public int additionAndSubtraction(){
//
//        return 0;
//    }

}