// Custom Exception untuk agent yang kalah
public class DeadAgentException extends Exception {

    // Constructor pesan error
    public DeadAgentException(String message) {
        super(message);
    }
}
