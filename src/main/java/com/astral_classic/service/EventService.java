package com.astral_classic.service;

import java.util.List;
import java.util.Optional;

import com.astral_classic.model.EventModel;

public interface EventService {

    // CRUD Operations
    EventModel saveEvent(EventModel event);

    EventModel updateEvent(String id, EventModel event);

    void deleteEvent(String id);

    Optional<EventModel> getEventById(String id);

    List<EventModel> getAllEvents();
}
