package springpractic.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ExceptionDto {

	private LocalDateTime dateTime;
	private int statusCode;
	private String message;
	private String error;
	private String path;

}
