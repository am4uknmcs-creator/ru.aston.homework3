package ChainOfResposibility;

public class DefaultHandler extends EmailHandler {
    @Override
    public void handleRequest(String emailType, String message) {
        System.out.println("Общий фильтр: Письмо сохранено во 'Входящие': " + message);
    }
}
