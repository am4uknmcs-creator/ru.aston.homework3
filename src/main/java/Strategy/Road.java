package Strategy;

public class Road implements Route {
    @Override
    public void buildRoute(String departure, String destination) {
        System.out.println("Строим автомобильный маршрут от " + departure + " до " + destination + " через навигатор.");
    }
}
