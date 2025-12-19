package com.example.paul.constants;

import java.util.regex.Pattern;

/**
 * Centralized application constants for validation messages,
 * regex patterns, and API responses.
 */
public final class constants {

    private constants() {
        // Prevent instantiation
    }

    /** ✅ Standard Messages **/
    public static final String SUCCESS =
            "Operation completed successfully.";

    public static final String CREATE_ACCOUNT_FAILED =
            "An error occurred while creating a new account. Please try again.";

    public static final String NO_ACCOUNT_FOUND =
            "Unable to find an account matching the provided sort code and account number.";

    public static final String INVALID_SEARCH_CRITERIA =
            "The provided sort code or account number did not match the expected format.";

    public static final String INVALID_TRANSACTION =
            "Account information is invalid or the transaction has been denied for your protection.";

    public static final String INSUFFICIENT_ACCOUNT_BALANCE =
            "Your account does not have sufficient balance for this transaction.";

    /** ✅ Regex Patterns **/
    public static final String SORT_CODE_PATTERN_STRING = "[0-9]{2}-[0-9]{2}-[0-9]{2}";
    public static final String ACCOUNT_NUMBER_PATTERN_STRING = "[0-9]{8}";

    /** ✅ Compiled Regex Patterns **/
    public static final Pattern SORT_CODE_PATTERN =
            Pattern.compile("^" + SORT_CODE_PATTERN_STRING + "$");
    public static final Pattern ACCOUNT_NUMBER_PATTERN =
            Pattern.compile("^" + ACCOUNT_NUMBER_PATTERN_STRING + "$");
}
