package Adapter;

public class XmlToJsonAdapter implements JsonCardReader {
    private XmlCardReader xmlReader;

    public XmlToJsonAdapter(XmlCardReader xmlReader) {
        this.xmlReader = xmlReader;
    }

    @Override
    public void readJsonData() {
        xmlReader.readXmlData();
        System.out.println("...Адаптер перевел XML в JSON для системы...");
    }
}
