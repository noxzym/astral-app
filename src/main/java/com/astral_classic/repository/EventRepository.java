package com.astral_classic.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.astral_classic.model.EventModel;

public interface EventRepository extends JpaRepository<EventModel, String> {

    // Find by nama event (case insensitive)
    List<EventModel> findByNamaEventContainingIgnoreCase(String namaEvent);

    // Find by status
    List<EventModel> findByStatus(String status);

    // Find by lokasi
    List<EventModel> findByLokasiContainingIgnoreCase(String lokasi);

    // Find by tanggal between
    List<EventModel> findByTanggalBetween(Date startDate, Date endDate);

    // Find by status and order by tanggal desc
    List<EventModel> findByStatusOrderByTanggalDesc(String status);

    // Count by status
    Long countByStatus(String status);

    // Find upcoming events (tanggal >= today)
    @Query("SELECT e FROM EventModel e WHERE e.tanggal >= :today ORDER BY e.tanggal ASC")
    List<EventModel> findUpcomingEvents(@Param("today") Date today);

    // Find past events (tanggal < today)
    @Query("SELECT e FROM EventModel e WHERE e.tanggal < :today ORDER BY e.tanggal DESC")
    List<EventModel> findPastEvents(@Param("today") Date today);

    // Custom query: Find events by month and year
    @Query("SELECT e FROM EventModel e WHERE MONTH(e.tanggal) = :month AND YEAR(e.tanggal) = :year")
    List<EventModel> findEventsByMonthAndYear(@Param("month") int month, @Param("year") int year);

    // Custom query: Get total peserta by status
    @Query("SELECT SUM(e.jumlahPeserta) FROM EventModel e WHERE e.status = :status")
    Long getTotalPesertaByStatus(@Param("status") String status);

    // Find events with peserta greater than
    List<EventModel> findByJumlahPesertaGreaterThan(Integer jumlahPeserta);

    // Find all ordered by tanggal descending
    List<EventModel> findAllByOrderByTanggalDesc();
}
