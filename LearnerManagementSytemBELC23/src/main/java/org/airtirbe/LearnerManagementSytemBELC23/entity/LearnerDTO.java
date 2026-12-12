package org.airtirbe.LearnerManagementSytemBELC23.entity;

import jakarta.validation.constraints.NotNull;

public class LearnerDTO {

    private Learner learner;

    private String message;

    public LearnerDTO(Learner learner, String message) {
        this.learner = learner;
        this.message = message;
    }

    public Learner getLearner() {
        return learner;
    }

    public void setLearner(Learner learner) {
        this.learner = learner;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
