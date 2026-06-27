package ChainOfResposibility;

public class WorkHandler extends EmailHandler {
    @Override
    public void handleRequest(String emailType, String message) {
        if (emailType.equalsIgnoreCase("Work")) {
            System.out.println("Рабочий фильтр: Письмо отправлено в папку 'Работа': " + message);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(emailType, message);
        }
    }
}
