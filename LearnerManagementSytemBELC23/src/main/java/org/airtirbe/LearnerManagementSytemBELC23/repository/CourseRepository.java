package org.airtirbe.LearnerManagementSytemBELC23.repository;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
