package springpractic.exception;

public class DublicateResourceException extends RuntimeException {

	public DublicateResourceException(String msg) {
		super(msg);
	}
}
