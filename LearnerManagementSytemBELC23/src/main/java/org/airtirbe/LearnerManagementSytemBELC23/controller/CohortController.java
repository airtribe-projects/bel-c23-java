package org.airtirbe.LearnerManagementSytemBELC23.controller;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Cohort;
import org.airtirbe.LearnerManagementSytemBELC23.entity.CohortLearnerMappingResponse;
import org.airtirbe.LearnerManagementSytemBELC23.entity.LearnerListBody;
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

    @PostMapping("/cohorts/{cohortId}/learners")
    public CohortLearnerMappingResponse assignLearnersToCohort(@PathVariable Long cohortId,
                                                               @RequestBody LearnerListBody learners) throws CohortNotFoundException {
        List<Long> learnerIds = learners.getLearnerIds();
        return _learnerManagementService.assignLearnersToCohort(cohortId, learnerIds);
    }
}

// /cohorts/1/learners
// -> body [1,2,3,4,2000]
// 2000 does not exist
// 1,2 _> already mapped
// 3,4
// tell the user -> 1,2,3,4 gort mapped
// 2000 as learner id does not exist