package ChainOfResposibility;

public class SpamHandler extends EmailHandler {
    @Override
    public void handleRequest(String emailType, String message) {
        if (emailType.equalsIgnoreCase("Spam")) {
            System.out.println("Спам-фильтр: Удалено сообщение: " + message);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(emailType, message);
        }
    }
}
