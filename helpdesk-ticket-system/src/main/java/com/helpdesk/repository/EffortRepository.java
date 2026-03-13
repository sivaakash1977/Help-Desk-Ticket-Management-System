package com.helpdesk.repository;

import com.helpdesk.entity.Effort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EffortRepository extends JpaRepository<Effort, Long> {
}
