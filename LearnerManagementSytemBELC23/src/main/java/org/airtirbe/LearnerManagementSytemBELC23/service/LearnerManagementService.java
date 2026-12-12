package org.airtirbe.LearnerManagementSytemBELC23.service;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Cohort;
import org.airtirbe.LearnerManagementSytemBELC23.entity.Learner;
import org.airtirbe.LearnerManagementSytemBELC23.entity.LearnerDTO;
import org.airtirbe.LearnerManagementSytemBELC23.exception.CohortNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.exception.LearnerNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.repository.CohortRepository;
import org.airtirbe.LearnerManagementSytemBELC23.repository.LearnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LearnerManagementService {

    @Autowired
    private LearnerRepository _learnerRepository;

    @Autowired
    private CohortRepository _cohortRepository;

    public LearnerDTO createLearner(Learner learner) {
        Learner createdLearner =  _learnerRepository.save(learner);
        return new LearnerDTO(createdLearner, "Learner created successfully");
    }

    public List<Learner> getAllLearners() {
        return _learnerRepository.findAll();
    }

    public Learner getLearnerById(Long learnerId) throws LearnerNotFoundException {
        if (_learnerRepository.findById(learnerId).isPresent()) {
            return _learnerRepository.findById(learnerId).get();
        }
        // checked exception

        throw  new LearnerNotFoundException("Learner with id " + learnerId + " not found");
    }
    // throws
    // try catch

    public List<Learner> fetchLearnersByName(String learnerName) {
        return _learnerRepository.findByName(learnerName);
    }

    public List<Learner> fetchLearnerByCustomQuery(String learnerName, Long learnerId) throws LearnerNotFoundException {
        if (learnerName == null || learnerName.isEmpty() && (learnerId == null)) {
            return getAllLearners();
        }
        if (learnerId != null) {
            return List.of(getLearnerById(learnerId));
        }
        return fetchLearnersByName(learnerName);
    }

    public Cohort createCohort(Cohort cohort) {
        return _cohortRepository.save(cohort);
    }

    public Cohort assignLearnerToCohort(Long cohortId, Long learnerId) throws LearnerNotFoundException, CohortNotFoundException {
        Optional<Learner> learnerOptional = _learnerRepository.findById(learnerId);
        if (learnerOptional.isEmpty()) {
            throw new LearnerNotFoundException("Learner with id " + learnerId + " not found");
        }
        Optional<Cohort> cohortOptional = _cohortRepository.findById(cohortId);
        if (cohortOptional.isEmpty()) {
            throw new CohortNotFoundException("Cohort with id " + cohortId + " not found");
        }
        Learner fetchedLearner = learnerOptional.get();
        Cohort fetchedCohort = cohortOptional.get();
        fetchedCohort.getLearners().add(fetchedLearner);
        return _cohortRepository.save(fetchedCohort);
    }

    public List<Cohort> getAllCohorts() {
        return _cohortRepository.findAll();
    }
}
