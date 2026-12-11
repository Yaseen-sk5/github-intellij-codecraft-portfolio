package org.corejava;

public class IfElseIfOreparator {
    public static void main(String[] args) {

        int x = 29;
        int y = 45;
        int z = 12;

        if ( x > y && x > z) {
            System.out.println(x);
        }
        else if(y > z){
            System.out.println(y);
        }
        else{
            System.out.println(z);
        }
    }
}
