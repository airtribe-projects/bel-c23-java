package org.airtirbe.LearnerManagementSytemBELC23.entity;

import java.util.List;

public class LearnerObjBody {
    private List<Learner> learners;

    public LearnerObjBody(List<Learner> learners) {
        this.learners = learners;
    }

    public List<Learner> getLearners() {
        return learners;
    }

    public void setLearners(List<Learner> learners) {
        this.learners = learners;
    }
}
