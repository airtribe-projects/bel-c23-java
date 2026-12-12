package org.airtirbe.LearnerManagementSytemBELC23.controller;

import jakarta.validation.Valid;
import org.airtirbe.LearnerManagementSytemBELC23.entity.Learner;
import org.airtirbe.LearnerManagementSytemBELC23.entity.LearnerCohortDTO;
import org.airtirbe.LearnerManagementSytemBELC23.entity.LearnerDTO;
import org.airtirbe.LearnerManagementSytemBELC23.exception.LearnerNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LearnerController {

    @Autowired
    private LearnerManagementService _learnerManagementService;

    @PostMapping("/learners")
    public LearnerDTO createLearner(@Valid @RequestBody Learner learner) {
        return _learnerManagementService.createLearner(learner);
    }

    @GetMapping("/learners/{learnerId}")
    public Learner getLearnerById(@PathVariable Long learnerId) throws LearnerNotFoundException {
            return _learnerManagementService.getLearnerById(learnerId);
    }

    @GetMapping("/learners")
    public List<LearnerCohortDTO> fetchLearnersByName(@RequestParam(required = false) String learnerName, @RequestParam(required = false) Long learnerId) throws LearnerNotFoundException {
        List<Learner> fetchedLearners = _learnerManagementService.fetchLearnerByCustomQuery(learnerName, learnerId);
        return _learnerManagementService.convertLearnersToDto(fetchedLearners);
    }
    // dispatcher serverlet needs to handle the LearnerNotFoundException and return a proper http response
}


// /learners
// GET /learners
// /learners/{learnerId}
// /learners?learnerId=1&learner
// /learners?learnerId=1
// /learners?learnerName=John&learnerId=1000


// fetch me the products that start with company a and fetch me the products from this subset with prices less than 100