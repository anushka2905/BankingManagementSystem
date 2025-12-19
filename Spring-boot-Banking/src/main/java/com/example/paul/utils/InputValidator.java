package com.example.paul.utils;

import com.example.paul.constants.constants;

public class InputValidator {

    public static boolean isSearchCriteriaValid(AccountInput accountInput) {
        if (accountInput == null) return false;
        return constants.SORT_CODE_PATTERN.matcher(accountInput.getSortCode()).find() &&
                constants.ACCOUNT_NUMBER_PATTERN.matcher(accountInput.getAccountNumber()).find();
    }

    public static boolean isAccountNoValid(String accountNo) {
        return accountNo != null && constants.ACCOUNT_NUMBER_PATTERN.matcher(accountNo).find();
    }

    public static boolean isCreateAccountCriteriaValid(CreateAccountInput input) {
        return input != null &&
                !input.getBankName().isBlank() &&
                !input.getOwnerName().isBlank();
    }

    public static boolean isSearchTransactionValid(TransactionInput transactionInput) {
        if (transactionInput == null) return false;

        if (!isSearchCriteriaValid(transactionInput.getSourceAccount())) return false;
        if (!isSearchCriteriaValid(transactionInput.getTargetAccount())) return false;
        if (transactionInput.getSourceAccount().equals(transactionInput.getTargetAccount())) return false;

        return true;
    }
}
