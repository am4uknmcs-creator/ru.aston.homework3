package Strategy;

public class Train implements Route {
    @Override
    public void buildRoute(String departure, String destination) {
        System.out.println("Проверяем расписание поездов между " + departure + " и " + destination + ".");
    }
}
