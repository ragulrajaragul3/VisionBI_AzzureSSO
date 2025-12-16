/**
 * 
 */
package com.vision.exception;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class BaseCustomException extends Throwable {

	private static final long serialVersionUID = -6114095000320687094L;
	private ExceptionCode code;
	
	public BaseCustomException() {}

	public BaseCustomException(String message) {
		super(message);
	}

	public BaseCustomException(Throwable throwable) {
		super(throwable);
	}

	public BaseCustomException(String message, Throwable throwable) {
		super(message, throwable);
	}

	public ExceptionCode getCode() {
		return code;
	}

	public void setCode(ExceptionCode code) {
		this.code = code;
	}
	
	
}
