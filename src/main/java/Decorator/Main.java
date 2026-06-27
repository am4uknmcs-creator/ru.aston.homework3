package Decorator;

public class Main {
    public static void main(String[] args) {
        Coffee myCoffee = new SimpleCoffee();
        System.out.println(myCoffee.getDescription() + " = " + myCoffee.getCost() + " руб.");

        myCoffee = new MilkDecorator(myCoffee);
        System.out.println(myCoffee.getDescription() + " = " + myCoffee.getCost() + " руб.");

        myCoffee = new SyrupDecorator(myCoffee);
        System.out.println(myCoffee.getDescription() + " = " + myCoffee.getCost() + " руб.");
    }
}
