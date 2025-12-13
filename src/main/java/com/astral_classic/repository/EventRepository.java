package com.astral_classic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.astral_classic.model.EventModel;

public interface EventRepository extends JpaRepository<EventModel, String> {
    List<EventModel> findAllByOrderByTanggalDesc();
}
