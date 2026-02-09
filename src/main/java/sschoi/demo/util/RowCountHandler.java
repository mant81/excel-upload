package sschoi.demo.util;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class RowCountHandler extends DefaultHandler {

    private int rowCount = 0;

    @Override
    public void startElement(
            String uri, String localName,
            String qName, Attributes attributes) {

        if ("row".equals(qName)) {
            rowCount++;
        }
    }

    public int getRowCount() {
        return rowCount - 1; // header 제외
    }
}
