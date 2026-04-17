package com.web.web.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.web.web.entity.StudySet;
import com.web.web.entity.Test;

@Repository
public interface TestRepository extends JpaRepository<Test,Integer>{
    public Page<Test> findByStudySet(StudySet set,Pageable pageable);
}
