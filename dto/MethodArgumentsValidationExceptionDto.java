package springpractic.dto;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MethodArgumentsValidationExceptionDto {

	private LocalDateTime dateTime;
	private int statusCode;
	private String message;
	private String error;
	private String path;
	private Map<String, String> fieldError;
}
