package adapterXMLToJSON.adapter;

import adapterXMLToJSON.adaptee.XMLData;
import adapterXMLToJSON.target.IFile;

public class XMLToJSONAdapter implements IFile {
    private XMLData xmlData;

    public XMLToJSONAdapter(XMLData xmlData) {
        this.xmlData = xmlData;
    }

    @Override
    public String getJson() {
        String data = xmlData.getData();
        return data.replace("<user>", "{")
                .replace("</user>", "}")
                .replace("<name>", "\"name\":\"")
                .replace("</name>", "\",")
                .replace("<age>", "\"age\":")
                .replace("</age>", "");
    }
}
