package org.airtirbe.LearnerManagementSytemBELC23.service;

import org.airtirbe.LearnerManagementSytemBELC23.entity.*;
import org.airtirbe.LearnerManagementSytemBELC23.exception.CohortNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.exception.LearnerNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.repository.CohortRepository;
import org.airtirbe.LearnerManagementSytemBELC23.repository.CourseRepository;
import org.airtirbe.LearnerManagementSytemBELC23.repository.LearnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LearnerManagementService {

    @Autowired
    private LearnerRepository _learnerRepository;

    @Autowired
    private CohortRepository _cohortRepository;

    @Autowired
    private CourseRepository _courseRepository;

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

    public List<LearnerCohortDTO> convertLearnersToDto(List<Learner> fetchedLearners) {
        List<LearnerCohortDTO> learnerCohortDTOs = new ArrayList<>();
        for (Learner fetchedLearner: fetchedLearners) {
            LearnerCohortDTO learnerCohortDTO = new LearnerCohortDTO();
            learnerCohortDTO.setLearnerId(fetchedLearner.getLearnerId());
            learnerCohortDTO.setLearnerName(fetchedLearner.getLearnerName());
            learnerCohortDTO.setLearnerEmail(fetchedLearner.getLearnerEmail());
            List<CohortDTO> cohortDTOS = new ArrayList<>();
            for (Cohort cohort : fetchedLearner.getCohorts()) {
                CohortDTO cohortDTO = new CohortDTO();
                cohortDTO.setCohortId(cohort.getCohortId());
                cohortDTO.setCohortName(cohort.getCohortName());
                cohortDTO.setCohortDescription(cohort.getCohortDescription());
                cohortDTOS.add(cohortDTO);
            }
            learnerCohortDTO.setCohorts(cohortDTOS);
            learnerCohortDTOs.add(learnerCohortDTO);
        }
        return learnerCohortDTOs;
    }

    // [1,1,1,1,1,1]
    public CohortLearnerMappingResponse assignLearnersToCohort(Long cohortId, List<Long> learnerIds) throws CohortNotFoundException {
        Optional<Cohort> cohortOptional = _cohortRepository.findById(cohortId);
        if (cohortOptional.isEmpty()) {
            throw new CohortNotFoundException("Cohort with id " + cohortId + " not found");
        }

        Cohort fetchedCohort = cohortOptional.get();
        Set<Long> requestedLearnerIds = new HashSet<>(learnerIds);

        List<Long> addedLearnerIds = new ArrayList<>();
        List<Long> alreadyMappedLearnerIds = new ArrayList<>();
        List<Long> notFoundLearnerIds = new ArrayList<>();
        List<Learner> learnersToAdd = new ArrayList<>();

        for (Long learnerId : requestedLearnerIds) {
            Optional<Learner> learnerOptional = _learnerRepository.findById(learnerId);
            if (learnerOptional.isEmpty()) {
                notFoundLearnerIds.add(learnerId);
                continue;
            }

            if (fetchedCohort.getLearners().contains(learnerOptional.get())) {
                alreadyMappedLearnerIds.add(learnerId);
                continue;
            }

            learnersToAdd.add(learnerOptional.get());
            addedLearnerIds.add(learnerId);
        }

        fetchedCohort.getLearners().addAll(learnersToAdd);
        _cohortRepository.save(fetchedCohort);

        return new CohortLearnerMappingResponse(fetchedCohort.getCohortId(), fetchedCohort.getCohortName(), fetchedCohort.getCohortDescription()
        , alreadyMappedLearnerIds,  notFoundLearnerIds, addedLearnerIds);
    }

    public Course createCourse(Course course) {
        return _courseRepository.save(course);
    }

    public CohortLearnerMappingResponse createAndAssignLearners(Long cohortId, List<Learner> passedLearners) throws CohortNotFoundException {
        Optional<Cohort> cohortOptional = _cohortRepository.findById(cohortId);
        if (cohortOptional.isEmpty()) {
            throw new CohortNotFoundException("Cohort with id " + cohortId + " not found");
        }

//        for (Learner learner : passedLearners) {
//            Learner savedLearner = _learnerRepository.save(learner);
//        }
        Cohort fetchedCohort = cohortOptional.get();
        fetchedCohort.getLearners().addAll(passedLearners);
        _cohortRepository.save(fetchedCohort);
        return new CohortLearnerMappingResponse(fetchedCohort.getCohortId(), fetchedCohort.getCohortName(), fetchedCohort.getCohortDescription(),
                new ArrayList<>(), new ArrayList<>(), passedLearners.stream().map(Learner::getLearnerId).collect(Collectors.toList()));

        // learner does not exist -> create learner
        // learner exists -> check if relationship exists
           // relationship exists -> you do nothing
           // relationship does not exist -> you create the relationship

    }

    public Page<Cohort> getAllPaginatedCohorts(int pageNumber, int pageSize, String sortBy, String sortDir) throws CohortNotFoundException {
        Sort.Direction direction = sortDir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = Pageable.ofSize(pageSize).withPage(pageNumber);
        pageable.getSortOr(sort);


        Page<Cohort> page = _cohortRepository.findAll(pageable);

        if (pageNumber > 0 && pageNumber >= page.getTotalPages()) {
            throw new CohortNotFoundException("No cohorts with the asked page number are available");
        }

        return page;
        // select * from cohort limit 10 offset 0 sort By cohortId asc;
        // select * from cohort limit 10 offset 10 sort By cohortId asc;
    }
}
