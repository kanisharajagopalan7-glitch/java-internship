
package exceptions;

/**
 * Exception thrown when a member exceeds
 * the maximum book borrowing limit.
 */
public class MemberLimitException extends Exception {

    public MemberLimitException(String message) {
        super(message);
    }
}
