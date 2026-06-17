package com.framework.models;

/**
 * 
 * What it does: A data holder for one login test scenario (username, password, whether login should succeed, and a description). The Builder pattern makes it easy to create test data in a readable way.
 * 
 * Java principle: Builder Pattern + Encapsulation + Immutability
 * 
 * Holds all data needed for one login test scenario.
 *
 * Builder Pattern: instead of a constructor with 4 arguments that is hard to read,
 * we use a fluent builder:
 *
 *   new LoginData.Builder()
 *       .username("tomsmith")
 *       .password("SuperSecretPassword!")
 *       .expectedSuccess(true)
 *       .testDescription("Valid login")
 *       .build();
 *
 * Immutability: once created, the data cannot be changed (all fields are final).
 * Encapsulation: all fields are private, only getters are public.
 */
public final class LoginData {

    private final String  username;
    private final String  password;
    private final boolean expectedSuccess;
    private final String  testDescription;

    // Private — only the Builder can create a LoginData object
    private LoginData(Builder builder) {
        this.username        = builder.username;
        this.password        = builder.password;
        this.expectedSuccess = builder.expectedSuccess;
        this.testDescription = builder.testDescription;
    }

    // Getters (no setters — the object is immutable)
    public String  getUsername()        { return username; }
    public String  getPassword()        { return password; }
    public boolean isExpectedSuccess()  { return expectedSuccess; }
    public String  getTestDescription() { return testDescription; }

    @Override
    public String toString() {
        return "[" + testDescription + "] user='" + username + "'";
    }

    // ── Inner Builder class ───────────────────────────────────────────────────

    public static final class Builder {
        private String  username        = "";
        private String  password        = "";
        private boolean expectedSuccess = true;
        private String  testDescription = "Unnamed test";

        public Builder username(String username) {
            this.username = username;
            return this; // return this allows chaining: .username(...).password(...)
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder expectedSuccess(boolean expectedSuccess) {
            this.expectedSuccess = expectedSuccess;
            return this;
        }

        public Builder testDescription(String testDescription) {
            this.testDescription = testDescription;
            return this;
        }

        public LoginData build() {
            return new LoginData(this);
        }
    }
}