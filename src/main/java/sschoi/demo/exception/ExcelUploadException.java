package sschoi.demo.exception;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ExcelUploadException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final ErrorType type;

    public ExcelUploadException(ErrorType type, String message) {
        super(message);
        this.type = type;
    }

    public enum ErrorType {
        LIMIT,  // 업로드 제한 (용량, row 수)
        ROW     // 개별 row 처리 실패
    }
}
