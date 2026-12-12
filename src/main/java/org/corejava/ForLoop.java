package org.corejava;

public class ForLoop {
    public static void main(String[] args){

        //For Loop
//        for(int i = 1; i<=5; i++) {
//            System.out.println(i);
//        }

//        for( int i = 4; i >= 1; i--){
//            System.out.println(i);
//        }

        //Nested For Loop

//        for(int i = 1; i <= 5; i++) {
//            System.out.println("Day " + i);
//
//            for(int j = 1; j <= 9; j++) {
//                System.out.print("  " + (j+8) + " - " + (j+9));
//            }
//        }

       /* for(int i = 1; i <= 5; i++) {
            System.out.println("Day " + i);

            for(int j = 1; j <= i; j++) {
                System.out.print("  " + (j+8) + " - " + (j+9));
            }
        }*/

        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <=i; j++){

                System.out.print("*");
            }
            System.out.println();
        }
    }
}
