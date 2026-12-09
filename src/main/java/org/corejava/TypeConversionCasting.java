package org.corejava;

public class TypeConversionCasting {
    public static void main(String[] args) {

        //byte b = 127;

        // hear it was taking amodule operation it will divide this number and give the reminder value
        //(byte) we are doing the type casting now
        int a = 257;
        byte b = (byte) a;
        System.out.println(b);

        //when you will do the oops concepts (int) this casting will be required and on premitative values

        float f = 23.4f;
        int i = (int)f;
        System.out.println(i);

        //Type promotation

        byte s = 20;
        byte e = 40;

        int result = s * e;
        System.out.println(result);

    }

}
