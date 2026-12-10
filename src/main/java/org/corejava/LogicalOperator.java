package org.corejava;

public class LogicalOperator {

    public static void main(String[] args) {

        int a = 27;
        int b = 23;
        int x = 74;
        int y = 23;

        //boolean result = a > b && x > y;
        //boolean result = a < b && x < y;
        //boolean result = a > b || x <+ y;
        boolean result = x < y || a > b || x > y;

        System.out.println(!result);
    }
}
