package com.back;

public class Calc {
    public static int run(String input) {
        String trimmedInput = input.replaceAll(" ", "");
        return recursion(trimmedInput);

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
    }

    public static int recursion(String input) {
//        1. 괄호 먼저 계산
//        2. 곱셈과 나눗셈 계산
//        3. 덧셈과 뺄셈 계산 (마지막으로 왼쪽에서 오른쪽으로 계산)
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
        if (openBracketIndex != -1) {
            String beforeBracket = input.substring(0, openBracketIndex);
            String insideBracket = input.substring(openBracketIndex + 1, closeBracketIndex);
            String afterBracket = input.substring(closeBracketIndex + 1);
//            재귀 호출
            String newInput = beforeBracket + recursion(insideBracket) + afterBracket;
//            재귀 호출
            return recursion(newInput);
        }
        // *, / 처리
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '*' || input.charAt(i) == '/') {
//                beforeMultiplicationEndIndex 의미는 beforeMultiplicationOperatorIndex
                int beforeMultiplicationEndIndex = -1;
                for (int j = i - 1; j >= 0; j--) {
//                    음수 처리
                    if (input.charAt(j) == '-') {
                        if (j == 0) {
                            continue;
                        }
                        if (input.charAt(j - 1) == '+' || input.charAt(j - 1) == '-' || input.charAt(j - 1) == '*' || input.charAt(j - 1) == '/') {
                            beforeMultiplicationEndIndex = j;
                            break;
                        }
                    }
                    if (input.charAt(j) == '+' || input.charAt(j) == '-' || input.charAt(j) == '*' || input.charAt(j) == '/') {
                        beforeMultiplicationEndIndex = j;
                        break;
                    }
                }
//                afterMultiplicationBeginIndex 의미는 afterMultiplicationOperatorIndex
                int afterMultiplicationBeginIndex = input.length();
                if (i == input.length() - 1) {
                    continue;
                }
                if (input.charAt(i + 1) == '-') {
                    for (int j = i + 2; j < input.length(); j++) {
                        if (input.charAt(j) == '+' || input.charAt(j) == '-' || input.charAt(j) == '*' || input.charAt(j) == '/') {
                            afterMultiplicationBeginIndex = j;
                            break;
                        }
                    }
                } else {
                    for (int j = i + 1; j < input.length(); j++) {
                        if (input.charAt(j) == '+' || input.charAt(j) == '-' || input.charAt(j) == '*' || input.charAt(j) == '/') {
                            afterMultiplicationBeginIndex = j;
                            break;
                        }
                    }
                }

                String beforeMultiplication = input.substring(0, beforeMultiplicationEndIndex + 1);
                int left = Integer.parseInt(input.substring(beforeMultiplicationEndIndex + 1, i));
                int right = Integer.parseInt(input.substring(i + 1, afterMultiplicationBeginIndex));
                char operator = input.charAt(i);
//                곱셈 나눗셈 계산
                String multiplicationResult = Integer.toString(calculate(left, right, operator));
                String afterMultiplication = input.substring(afterMultiplicationBeginIndex);
//                1. index 0부터 현재 곱셈 나눗셈에서 앞으로 가장 가까운 연산자의 index까지의 문자열(beforeMultiplication)
//                2. 곱셈 나눗셈을 계산한 문자열(multiplicationResult)
//                3. 곱셈 나눗셈에서 뒤로 가장 가까운 연산자의 index부터 index input.length()까지의 문자열(afterMultiplication)
//                newInput은 문자열 1, 2, 3을 붙인 것
                String newInput = beforeMultiplication + multiplicationResult + afterMultiplication;
//                재귀 호출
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
//                재귀 호출
                int left = recursion(input.substring(0, i));
                int right = Integer.parseInt(input.substring(i + 1));
                char operator = input.charAt(i);
                return calculate(left, right, operator);
            }
        }
        return Integer.parseInt(input);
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
}