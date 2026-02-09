package sschoi.demo.excel;

import sschoi.demo.exception.ExcelUploadException;
import sschoi.demo.excel.processor.ExcelProcessor;
import sschoi.demo.util.ExcelFailAppender;
import sschoi.demo.util.RowCountHandler;
import lombok.RequiredArgsConstructor;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.eventusermodel.XSSFReader;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.util.XMLHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

import java.io.InputStream;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ExcelUploadService {

    private static final int MAX_ROW = 10000;

    private final Map<String, ExcelProcessor> processorMap;

    public ExcelResult process(
            MultipartFile file,
            String type) throws Exception {

        ExcelProcessor processor = processorMap.get(type);
        if (processor == null) {
            throw new ExcelUploadException(
                ExcelUploadException.ErrorType.LIMIT,
                "지원하지 않는 엑셀 타입입니다. type=" + type
            );
        }

        try (OPCPackage pkg = OPCPackage.open(file.getInputStream());
    	     Workbook wb = new XSSFWorkbook(pkg)) {

    	    /* ===== 1️ Row 수 제한 (SAX) ===== */
    	    int rowCount = countRows(pkg);
    	    if (rowCount > MAX_ROW) {
    	        throw new ExcelUploadException(
    	            ExcelUploadException.ErrorType.LIMIT,
    	            "엑셀은 최대 10,000건까지 업로드 가능합니다. (현재: " + rowCount + "건)"
    	        );
    	    }

    	    /* ===== 2️ 실제 데이터 처리 ===== */
    	    Sheet sheet = wb.getSheetAt(0);

    	    int success = 0;
    	    List<FailRow> fails = new ArrayList<>();

    	    for (Row row : sheet) {
    	        if (row.getRowNum() == 0) continue;

    	        try {
    	            processor.process(row);
    	            success++;
    	        } catch (ExcelUploadException e) {
    	            if (e.getType() == ExcelUploadException.ErrorType.ROW) {
    	                fails.add(new FailRow(row, e.getMessage()));
    	            } else {
    	                throw e;
    	            }
    	        }
    	    }

    	    Workbook failWb = fails.isEmpty()
    	            ? null
    	            : ExcelFailAppender.append(sheet, fails);

    	    return new ExcelResult(success, failWb);
    	}
    }

    /* ===== SAX row count ===== */
    private int countRows(OPCPackage pkg) throws Exception {
        XSSFReader reader = new XSSFReader(pkg);
        XMLReader parser = XMLHelper.newXMLReader();

        RowCountHandler handler = new RowCountHandler();
        parser.setContentHandler(handler);

        try (InputStream sheet = reader.getSheetsData().next()) {
            parser.parse(new InputSource(sheet));
        }

        return handler.getRowCount();
    }

}
