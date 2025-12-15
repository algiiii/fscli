package ch.supsi.fscli.frontend.service;

/**
 * Observer interface for command input text changes.
 * Implements the Observer Pattern to notify when the command input state changes.
 */
public interface CommandInputObserver {
    
    /**
     * Called when the command input text changes.
     * @param hasText true if the input field contains text, false otherwise
     */
    void onCommandInputChanged(boolean hasText);
}
