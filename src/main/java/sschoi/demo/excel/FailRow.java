package sschoi.demo.excel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.poi.ss.usermodel.Row;

@Getter
@AllArgsConstructor
public class FailRow {
    private Row originalRow;
    private String reason;
}
