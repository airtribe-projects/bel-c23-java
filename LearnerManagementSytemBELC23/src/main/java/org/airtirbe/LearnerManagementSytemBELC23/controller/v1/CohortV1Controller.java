package org.airtirbe.LearnerManagementSytemBELC23.controller.v1;


import org.airtirbe.LearnerManagementSytemBELC23.entity.Cohort;
import org.airtirbe.LearnerManagementSytemBELC23.exception.CohortNotFoundException;
import org.airtirbe.LearnerManagementSytemBELC23.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CohortV1Controller {

    @Autowired
    private LearnerManagementService _learnerManagementService;

    @GetMapping("/v1/cohorts")
    public Page<Cohort> getPaginatedCohorts(
            @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) throws CohortNotFoundException {
        if (pageNumber < 0 || pageSize <= 0) {
            throw new IllegalArgumentException("Page number must be non-negative and page size must be positive.");
        }

//        if (!sortDir.equalsIgnoreCase("asc") || !sortDir.equalsIgnoreCase("desc")) {
//            throw new IllegalArgumentException("Sort direction must be either 'asc' or 'desc'.");
//        }

        return _learnerManagementService.getAllPaginatedCohorts(pageNumber, pageSize, sortBy, sortDir);
    }
}
