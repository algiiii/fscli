package ch.supsi.fscli.frontend.service;


public interface PersistenceObserver {
    
    /**
     * Called when the filesystem modification state changes.
     */
    void onPersistenceStateChanged(boolean hasUnsavedChanges, boolean hasCurrentFile);
}
