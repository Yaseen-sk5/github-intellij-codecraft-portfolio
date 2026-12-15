
package org.oops;

class Computer {

    public void playgames() {
        System.out.println("Computer playgames");
    }

    public String getMeCoffee(int cost) {
        if(cost == 100)
        return "Coffee";
        else
        return "Coffee";
    }
}

public class method {
    public static void main(String[] args) {

        Computer computer = new Computer();

        computer.playgames();

        String str = computer.getMeCoffee(20);

        System.out.println(str);
    }
}

