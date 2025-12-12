package com.astral_classic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.astral_classic.model.EventModel;
import com.astral_classic.repository.EventRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    public EventModel saveEvent(EventModel event) {
        validateEvent(event);
        log.info("Saving new event: {}", event.getNamaEvent());
        return eventRepository.save(event);
    }

    @Override
    public EventModel updateEvent(String id, EventModel event) {
        log.info("Updating event with ID: {}", id);

        EventModel existingEvent = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event tidak ditemukan dengan ID: " + id));

        validateEvent(event);

        existingEvent.setNamaEvent(event.getNamaEvent());
        existingEvent.setTanggal(event.getTanggal());
        existingEvent.setLokasi(event.getLokasi());
        existingEvent.setJumlahPeserta(event.getJumlahPeserta());
        existingEvent.setStatus(event.getStatus());
        existingEvent.setDeskripsi(event.getDeskripsi());

        return eventRepository.save(existingEvent);
    }

    @Override
    public void deleteEvent(String id) {
        log.info("Deleting event with ID: {}", id);

        if (!eventRepository.existsById(id)) {
            throw new RuntimeException("Event tidak ditemukan dengan ID: " + id);
        }

        eventRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EventModel> getEventById(String id) {
        log.info("Fetching event with ID: {}", id);
        return eventRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventModel> getAllEvents() {
        log.info("Fetching all events");
        return eventRepository.findAllByOrderByTanggalDesc();
    }

    // Validation Methods
    private void validateEvent(EventModel event) {
        if (event.getNamaEvent() == null || event.getNamaEvent().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama event tidak boleh kosong");
        }

        if (event.getTanggal() == null) {
            throw new IllegalArgumentException("Tanggal tidak boleh kosong");
        }

        if (event.getLokasi() == null || event.getLokasi().trim().isEmpty()) {
            throw new IllegalArgumentException("Lokasi tidak boleh kosong");
        }

        if (event.getJumlahPeserta() == null || event.getJumlahPeserta() <= 0) {
            throw new IllegalArgumentException("Jumlah peserta harus lebih dari 0");
        }

        if (event.getStatus() == null || event.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException("Status tidak boleh kosong");
        }

        validateStatus(event.getStatus());
    }

    private void validateStatus(String status) {
        List<String> validStatuses = List.of("Direncanakan", "Berlangsung", "Selesai", "Dibatalkan");

        if (!validStatuses.contains(status)) {
            throw new IllegalArgumentException("Status tidak valid. Status harus salah satu dari: " + validStatuses);
        }
    }
}
