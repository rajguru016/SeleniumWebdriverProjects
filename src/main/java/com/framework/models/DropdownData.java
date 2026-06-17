package com.framework.models;

/**
 * What it does: A simple data holder for dropdown test scenarios.
 * 
 * Java principle: Encapsulation + Immutability
 * 
 * Holds data for one dropdown test scenario.
 * Immutable — assigned once, never changed.
 */
public final class DropdownData {

    private final String optionText;    // e.g. "Option 1"
    private final String expectedValue; // e.g. "1"

    public DropdownData(String optionText, String expectedValue) {
        this.optionText    = optionText;
        this.expectedValue = expectedValue;
    }

    public String getOptionText()    { return optionText; }
    public String getExpectedValue() { return expectedValue; }

    @Override
    public String toString() {
        return "DropdownData{optionText='" + optionText + "', expectedValue='" + expectedValue + "'}";
    }
}