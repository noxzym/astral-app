package com.astral.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.astral.model.ParticipationModel;

public interface ParticipationRepository extends JpaRepository<ParticipationModel, String> {
    List<ParticipationModel> findByUserId(String userId);

    List<ParticipationModel> findByEventId(String eventId);

    boolean existsByUserIdAndEventId(String userId, String eventId);
}
