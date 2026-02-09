package sschoi.demo.excel;

import sschoi.demo.exception.ExcelUploadException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/excel")
public class ExcelUploadController {

    private final ExcelUploadService excelUploadService;
    
    public ExcelUploadController(ExcelUploadService excelUploadService) {
        this.excelUploadService = excelUploadService;
    }
    
    @PostMapping("/upload")
    public ResponseEntity<?> upload(
    		@RequestParam("file") MultipartFile file,
            @RequestParam("type") String type) throws Exception {

        ExcelResult result = excelUploadService.process(file, type);

        /* ===== 실패 엑셀 다운로드 ===== */
        if (result.hasFail()) {
        	String filename = URLEncoder.encode("fail.xlsx", StandardCharsets.UTF_8.name());

            return ResponseEntity.ok()
                    .contentType(
                        MediaType.parseMediaType(
                          "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename*=UTF-8''" + filename)
                    .body(result.getFailWorkbookBytes());
        }

        /* ===== 성공 JSON ===== */
        return ResponseEntity
                .ok()
                .body(result.getSuccessCount());
    }

    @ExceptionHandler(ExcelUploadException.class)
    public ResponseEntity<String> handleExcelException(
            ExcelUploadException e) {

        if (e.getType() == ExcelUploadException.ErrorType.LIMIT) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

        return ResponseEntity
                .internalServerError()
                .body("엑셀 처리 중 오류가 발생했습니다.");
    }

}
