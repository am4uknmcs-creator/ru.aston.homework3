package ChainOfResposibility;

public class Main {
    public static void main(String[] args) {
        EmailHandler spamFilter = new SpamHandler();
        EmailHandler workFilter = new WorkHandler();
        EmailHandler defaultFilter = new DefaultHandler();

        spamFilter.setNext(workFilter);
        workFilter.setNext(defaultFilter);

        System.out.println("--- Поступило первое письмо ---");
        spamFilter.handleRequest("Spam", "Купите наши курсы со скидкой!");

        System.out.println("\n--- Поступило второе письмо ---");
        spamFilter.handleRequest("Work", "План проекта на согласование.");

        System.out.println("\n--- Поступило третье письмо ---");
        spamFilter.handleRequest("Personal", "Привет! Как дела?");
    }
}
