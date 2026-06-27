package ChainOfResposibility;

public abstract class EmailHandler {
    protected EmailHandler nextHandler;

    public void setNext(EmailHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleRequest(String emailType, String message);
}
