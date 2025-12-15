package ch.supsi.fscli.frontend.service;

/**
 * Implements the Observer Pattern to notify views when filesystem modification state changes.
 */
public interface PersistenceObserver {
    
    /**
     * Called when the filesystem modification state changes.
     */
    void onPersistenceStateChanged(boolean hasUnsavedChanges, boolean hasCurrentFile);
}
