package com.codegnan.exceptions;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorAPI {
	private LocalDateTime localDateTime;// LocalDateTime
	private int status;// httpstatus code
	private String error;// error type
	private String message;//actual error message
	private String path;//path

}
