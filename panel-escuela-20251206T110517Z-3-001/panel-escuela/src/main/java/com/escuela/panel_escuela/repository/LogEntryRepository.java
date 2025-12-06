package com.escuela.panel_escuela.repository;


import com.escuela.panel_escuela.model.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogEntryRepository extends JpaRepository<LogEntry, Long> {}
