package Strategy;

public class Navigator {
    private Route route;

    public void setRoute(Route route) {
        this.route = route;
    }

    public void executeRoute(String departure, String destination) {
        if (route == null) {
            System.out.println("Пожалуйста, выберите способ передвижения!");
            return;
        }
        route.buildRoute(departure, destination);
    }
}
