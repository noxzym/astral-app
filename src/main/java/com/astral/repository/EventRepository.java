package com.astral.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.astral.model.EventModel;
import com.astral.model.Enums.EventStatus;

@Repository
public interface EventRepository extends JpaRepository<EventModel, String> {
    List<EventModel> findByStatus(EventStatus status);
}
