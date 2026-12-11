package org.corejava;

public class TernaryOperator {
    public static void main(String[] args) {

        int n = 4;
        int result = 0;

//        if (n % 2== 4) {
//            result = n = 10;
//        }
//        else {
//            result = 4;

        result = n % 2 == 0 ? 10 : 20 ;
            System.out.println(result);
    }
}
