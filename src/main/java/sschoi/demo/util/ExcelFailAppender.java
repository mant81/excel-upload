package sschoi.demo.util;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import sschoi.demo.excel.FailRow;

import java.util.List;

public class ExcelFailAppender {

    public static Workbook append(
            Sheet originSheet,
            List<FailRow> failRows) {

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("fail");

        // header 복사
        Row header = originSheet.getRow(0);
        Row newHeader = sheet.createRow(0);
        copyRow(header, newHeader);

        int failColIdx = header.getLastCellNum();
        newHeader.createCell(failColIdx).setCellValue("실패사유");

        int rowIdx = 1;
        for (FailRow f : failRows) {
            Row r = sheet.createRow(rowIdx++);
            copyRow(f.getOriginalRow(), r);
            r.createCell(failColIdx).setCellValue(f.getReason());
        }

        return wb;
    }

    private static void copyRow(Row src, Row tgt) {
        for (int i = 0; i < src.getLastCellNum(); i++) {
            Cell sc = src.getCell(i);
            if (sc == null) continue;

            Cell tc = tgt.createCell(i);
            tc.setCellValue(sc.toString());
        }
    }
}
