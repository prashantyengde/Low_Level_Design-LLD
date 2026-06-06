package lld.parkingslot.exception;

public class InvalidTicketException extends RuntimeException {
    public InvalidTicketException(String ticketId) {
        super("Invalid or already used ticket: " + ticketId);
    }
}