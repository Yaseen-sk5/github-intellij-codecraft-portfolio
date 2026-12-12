package org.corejava;

public class WhileLoop {
    public static void main(String[] args) {

        //While Loop
//        int i = 1;
//
//        while (i <= 10) {
//
//            System.out.println("Hi " + i);
//            i++;
//        }
//
//        System.out.println("bye " + i);

        //Nested While Loop
        int i = 1;

        while (i <= 10) {

            System.out.println("Hi " + i);
            int j = 1;
            while(j <= 5 ) {
                System.out.println("Hello " + j);
                j++;
            }
            i++;
        }
        System.out.println("Hello World");
    }
}
