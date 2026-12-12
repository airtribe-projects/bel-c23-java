package org.airtirbe.LearnerManagementSytemBELC23.repository;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortRepository extends JpaRepository<Cohort, Long> {
}
