package sschoi.demo.excel.processor;

import org.apache.poi.ss.usermodel.Row;

public interface ExcelProcessor {
    void process(Row row);
}
