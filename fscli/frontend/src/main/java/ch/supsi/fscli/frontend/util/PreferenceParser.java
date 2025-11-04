package ch.supsi.fscli.frontend.util;

import javafx.scene.text.Font;

public interface PreferenceParser {

    default int parseInt(Object value, int fallback) {
        try {
            return Integer.parseInt(value.toString());
        } catch (Exception e) {
            return fallback;
        }
    }

    default String parseString(Object value, String fallback) {
        return value != null ? value.toString() : fallback;
    }

    default Font parseFont(Object value, Font fallback) {
        try {
            return Font.font(value.toString());
        } catch (Exception e) {
            return fallback;
        }
    }
}
