package edu.iiitb.esdlab3.repository;

import edu.iiitb.esdlab3.entity.Registration;
import edu.iiitb.esdlab3.entity.RegistrationStatus;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    // Case-insensitive check to see if this email already exists for this event
    @Query("SELECT COUNT(r) > 0 FROM Registration r WHERE r.event.id = :eventId AND LOWER(r.studentEmail) = LOWER(:email)")
    boolean existsByEventIdAndEmailIgnoreCase(@Param("eventId") Long eventId, @Param("email") String email);

    // (Keep your capacity count query here as well)
    @Query("SELECT COUNT(r) FROM Registration r WHERE r.event.id = :eventId")
    long countByEventId(@Param("eventId") Long eventId);

    long countByEvent_IdAndStatus(
            Long eventId,
            RegistrationStatus status
    );

    boolean existsByEvent_IdAndStudentEmailIgnoreCaseAndStatus(
            Long eventId,
            String studentEmail,
            RegistrationStatus status
    );

    List<Registration> findByEventIdAndStatus(Long eventId, RegistrationStatus status);

    @Query("SELECT r FROM Registration r WHERE r.event.id = :eventId AND r.status=:ACTIVE")
    List<Registration> findActiveByEventId(
            @Param("eventId") Long eventId
    );
}