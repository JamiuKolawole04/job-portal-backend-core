package com.jay.job.repository;

import com.jay.job.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Long, Resume> {
}
