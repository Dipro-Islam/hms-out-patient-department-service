package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, String> , QuerydslPredicateExecutor<Appointment> {


    List<Appointment> findAllByDoctorId(String doctorId);
    List<Appointment> findAllByDoctorIdAndAppointmentDate(String doctorId, LocalDate appointmentDate);

}
