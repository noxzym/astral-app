package com.astral.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.astral.model.EventModel;
import com.astral.model.Enums.EventStatus;
import com.astral.repository.EventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    public EventModel createEvent(EventModel event) {
        validateQuota(event.getQuota());

        if (event.getDateTime().isBefore(LocalDateTime.now())) {
            event.setStatus(EventStatus.CLOSED);
        } else {
            event.setStatus(EventStatus.OPEN);
        }

        return eventRepository.save(event);
    }

    public EventModel updateEvent(String id, EventModel updated) {
        EventModel event = getById(id);
        if (event == null)
            return null;

        event.setTitle(updated.getTitle());
        event.setDescription(updated.getDescription());
        event.setDateTime(updated.getDateTime());
        event.setLocation(updated.getLocation());
        event.setQuota(updated.getQuota());

        validateQuota(event.getQuota());
        updateEventStatus(event);

        return eventRepository.save(event);
    }

    public void updateEventStatus(EventModel event) {
        int usedSlots = event.getParticipations() != null
                ? event.getParticipations().size()
                : 0;

        if (usedSlots >= event.getQuota()) {
            event.setStatus(EventStatus.FULL);
        } else if (event.getDateTime().isBefore(LocalDateTime.now())) {
            event.setStatus(EventStatus.CLOSED);
        } else {
            event.setStatus(EventStatus.OPEN);
        }
    }

    public boolean hasAvailableSlot(String eventId) {
        EventModel event = getById(eventId);
        if (event == null)
            return false;

        int count = event.getParticipations() != null
                ? event.getParticipations().size()
                : 0;

        return count < event.getQuota();
    }

    private void validateQuota(Integer quota) {
        if (quota == null || quota < 1) {
            throw new IllegalArgumentException("Quota event minimal 1");
        }
    }

    public List<EventModel> getAll() {
        return eventRepository.findAll();
    }

    public EventModel getById(String id) {
        return eventRepository.findById(id).orElse(null);
    }

    public void deleteEvent(String id) {
        eventRepository.deleteById(id);
    }
}
