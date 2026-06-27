package io.github.anantharajuc.sbtest.exception;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse
{
	private Date timestamp;
	private int status;
	private String error;
	private String message;
	private String path;
	private List<FieldError> fieldErrors;

	public ErrorResponse(Date timestamp, int status, String error, String message, String path)
	{
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}

	@Getter
	@Setter
	@AllArgsConstructor
	public static class FieldError
	{
		private String field;
		private String message;
	}
}
