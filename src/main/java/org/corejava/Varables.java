package org.corejava;

public class Varables {
    public static void main(String[] args) {
        int num1 = 19;
        int num2 = 23;
        int num3 = 12;
        int result = num1 + num2 % num3;
        System.out.print(result);

        int num4 = 23;
        float num5 = 12.3f;
        double num6 = 12.3d;
        String name = "yaseen";
        double total = num5 + num6 + num4 + name.length();
        System.out.print( ", " + name + ", " + total);
    }
}