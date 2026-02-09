package sschoi.demo.excel.processor;

import sschoi.demo.exception.ExcelUploadException;
import sschoi.demo.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;

@Slf4j
@Component("user")
@RequiredArgsConstructor
public class UserExcelProcessor implements ExcelProcessor {

    private final UserMapper userMapper;

    @Override
    public void process(Row row) {

    	DataFormatter formatter = new DataFormatter();

    	String name  = formatter.formatCellValue(row.getCell(0));
    	String email = formatter.formatCellValue(row.getCell(1));

    	if (email == null || email.trim().isEmpty()) {
    	    throw new ExcelUploadException(
    	        ExcelUploadException.ErrorType.ROW,
    	        "이메일 누락"
    	    );
    	}
        
        Integer count = userMapper.countByEmail(name, email);
        if (count != null && count > 0) {
            throw new ExcelUploadException(
                ExcelUploadException.ErrorType.ROW,
                "이미 등록된 이메일"
            );
        }
        
        log.info("Inserting user: name={}, email={}", name, email);
       
        userMapper.insertUser(name, email);
        
    }
}
