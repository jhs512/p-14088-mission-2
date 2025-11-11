package com.back;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calc calc = new Calc();
//        calc.run("10 - 10 - 10 * 10 / 10 + 10 - 10");
//        calc.run("10 * 10");
        String input;
//        input = "10*10";
        input = "10+5*2";
        input = input.trim();
        String beforeMultiplication = input.substring(0, 1);

        System.out.println(beforeMultiplication);
    }
}