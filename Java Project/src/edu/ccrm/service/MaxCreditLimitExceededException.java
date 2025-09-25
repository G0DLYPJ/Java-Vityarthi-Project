package edu.ccrm.service;

/**
 * A custom checked exception thrown when an enrollment would cause a student
 * to exceed their maximum allowed credits for a semester.
 */
public class MaxCreditLimitExceededException extends Exception {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}
