package org.airtirbe.LearnerManagementSytemBELC23.repository;

import org.airtirbe.LearnerManagementSytemBELC23.entity.Learner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearnerRepository extends JpaRepository<Learner, Long> {

    // JPQL query
    public List<Learner> findByLearnerName(String learnerName);
    // construct a query -> select * from learners where learner_name = ?1 and learner_email = ?2

    @Query("SELECT l FROM Learner l WHERE l.learnerName = ?1")
    public List<Learner> findByName(String learnerName);

    @NativeQuery("SELECT * FROM learner WHERE learner_name = ?1")
    public List<Learner> findByLearnerNameNative(String learnerName);
}


//Javba function name -> SQL query

