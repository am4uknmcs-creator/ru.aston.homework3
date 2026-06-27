package Builder;

public class Main {
    public static void main(String[] args) {
        Pizza myPizza = new Pizza.Builder("Большая")
                .addCheese()
                .addPepperoni()
                .build();

        System.out.println(myPizza);
    }
}
