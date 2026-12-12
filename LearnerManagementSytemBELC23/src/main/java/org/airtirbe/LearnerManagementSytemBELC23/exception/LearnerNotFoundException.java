package org.airtirbe.LearnerManagementSytemBELC23.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;

// unchecked exception
public class LearnerNotFoundException extends Exception {

    public LearnerNotFoundException(String message) {
        super(message);
    }
}
