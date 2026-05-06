package org.example;

import java.util.ArrayList;

/**
 * Stores and formats a history of calculator results.
 *
 * <p>The history is kept in-memory and can be cleared or returned as a single string.
 */
public class HistoryManager {

    ArrayList<String> history = new ArrayList<>();

    /**
     * Adds a new entry to the history list.
     *
     * @param data the history entry to add
     */
    public void add(String data) {
        history.add(data);
    }

    /**
     * Returns the entire history as a newline-separated string.
     *
     * @return formatted history text
     */
    public String getAll() {

        String result = "";

        for (String x : history)
            result += x + "\n";

        return result;
    }

    /**
     * Clears all stored history entries.
     */
    public void clearHistory() {
        history.clear();
    }
}