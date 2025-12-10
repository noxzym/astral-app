package com.astral.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.astral.model.EventModel;
import com.astral.model.ParticipationModel;
import com.astral.model.UserModel;
import com.astral.repository.ParticipationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParticipationService {
    private final ParticipationRepository participationRepository;

    public ParticipationModel register(UserModel user, EventModel event) {
        // Sudah terdaftar
        if (participationRepository.existsByUserIdAndEventId(user.getId(), event.getId())) {
            return null;
        }

        // Cek quota
        int count = participationRepository.findByEventId(event.getId()).size();
        if (count >= event.getQuota()) {
            return null;
        }

        ParticipationModel participation = ParticipationModel.builder()
                .user(user)
                .event(event)
                .registeredAt(LocalDateTime.now())
                .build();

        return participationRepository.save(participation);
    }

    public List<ParticipationModel> getByUser(String userId) {
        return participationRepository.findByUserId(userId);
    }

    public List<ParticipationModel> getByEvent(String eventId) {
        return participationRepository.findByEventId(eventId);
    }

    public void cancelRegistration(String participationId) {
        participationRepository.deleteById(participationId);
    }
}
