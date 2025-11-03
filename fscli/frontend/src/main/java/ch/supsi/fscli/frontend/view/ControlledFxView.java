package ch.supsi.fscli.frontend.view;

import javafx.event.EventHandler;
import javafx.scene.Node;

public interface ControlledFxView {
    void initialize();

    Node getNode();
}
