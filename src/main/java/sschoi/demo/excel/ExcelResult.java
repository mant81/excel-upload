package sschoi.demo.excel;

import lombok.Getter;
import lombok.Setter;

import org.apache.poi.ss.usermodel.Workbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Setter
@Getter
public class ExcelResult {

    private int successCount;
    private Workbook failWorkbook;

    public ExcelResult(int successCount, Workbook failWorkbook) {
        this.successCount = successCount;
        this.failWorkbook = failWorkbook;
    }

    public boolean hasFail() {
        return failWorkbook != null;
    }

    /** Controller에서 다운로드용 */
    public byte[] getFailWorkbookBytes() throws IOException {
        if (failWorkbook == null) {
            return new byte[0];
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        failWorkbook.write(out);
        return out.toByteArray();
    }
}
