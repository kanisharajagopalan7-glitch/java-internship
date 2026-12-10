
package exceptions;

public class BookNotFoundException extends Exception {

    public BookNotFoundException(String message) {
        super(message);
    }

    public static class MemberLimitException extends Exception {

        public MemberLimitException(String message) {
            super(message);
        }
    }
}
