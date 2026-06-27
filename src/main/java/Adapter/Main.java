package Adapter;

public class Main {
    public static void main(String[] args) {
        XmlCardReader xmlReader = new XmlCardReader();

        JsonCardReader adapter = new XmlToJsonAdapter(xmlReader);

        adapter.readJsonData();
    }
}
