package org.airtirbe.LearnerManagementSytemBELC23.controller;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Cohort;
import org.airtirbe.LearnerManagementSytemBELC23.exception.CohortNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.exception.LearnerNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CohortController {

    @Autowired
    private LearnerManagementService _learnerManagementService;

    @PostMapping("/cohorts")
    public Cohort createCohort(@RequestBody Cohort cohort) {
        return _learnerManagementService.createCohort(cohort);
    }

    @GetMapping("/cohorts")
    public List<Cohort> getAllCohorts() {
        return _learnerManagementService.getAllCohorts();
    }

    @PostMapping("/assignLearnersToCohorts")
    public Cohort assignLearnersToCohorts(@RequestParam Long cohortId,
                                          @RequestParam Long learnerId) throws CohortNotFoundException, LearnerNotFoundException {
        if (learnerId == null || cohortId == null) {
            throw new IllegalArgumentException("Cohort ID and Learner ID must not be null");
        }
        return _learnerManagementService.assignLearnerToCohort(cohortId, learnerId);
    }
}
