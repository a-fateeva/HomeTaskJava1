package ru.fateeva;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // применить несколько арифметических операций
        int aInt = 3;
        int bInt = 4;
        System.out.println(aInt * bInt);

        // применить несколько арифметических операций над int и double в одном выражении
        double aDouble = 5.6;
        System.out.println(aInt + aDouble);

        // применить несколько логических операций
        System.out.println(!(aInt < bInt));

        // получить переполнение при арифметической операции
        double max = Double.MAX_VALUE;
        double overflow = max * 2;
        System.out.println(overflow);
    }
}