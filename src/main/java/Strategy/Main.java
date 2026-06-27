package Strategy;

public class Main {
    public static void main(String[] args) {
        Navigator navigator = new Navigator();

        navigator.setRoute(new Road());
        navigator.executeRoute("Москва", "Питер");

        navigator.setRoute(new Airplane());
        navigator.executeRoute("Москва", "Питер");

        navigator.setRoute(new Train());
        navigator.executeRoute("Москва", "Питер");
    }
}
