package adapterXMLToJSON.client;


import adapterXMLToJSON.adaptee.XMLData;
import adapterXMLToJSON.adapter.XMLToJSONAdapter;

public class Main {
    public static void main(String[] args) {
        //old data
        XMLData xmlData = new XMLData();
        System.out.println(xmlData.getData());

        //adapter(converter XMl to JSOn)
        XMLToJSONAdapter xmlToJSONAdapter = new XMLToJSONAdapter(xmlData);

        String data = xmlToJSONAdapter.getJson();

        System.out.println(data);


    }
}