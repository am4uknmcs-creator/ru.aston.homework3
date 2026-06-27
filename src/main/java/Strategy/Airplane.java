package Strategy;

public class Airplane implements Route {
    @Override
    public void buildRoute(String departure, String destination) {
        System.out.println("Ищем авиабилеты из " + departure + " в " + destination + " с учетом пересадок.");
    }
}
