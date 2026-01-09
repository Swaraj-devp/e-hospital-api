package com.riyality.dao;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.riyality.entity.Appointment;

@Repository
public interface AppointmentRepository extends CrudRepository<Appointment, Long> {

	@Query("SELECT a FROM Appointment a WHERE DATE(a.appointmentDate) = :today")
	List<Appointment> findTodayAppointments(@Param("today") Date today);

	@Query("SELECT a FROM Appointment a WHERE DATE(a.appointmentDate) = :today AND a.doctor.id = :doctorId")
	List<Appointment> findTodayAppointmentsForDoctor(@Param("today") Date today, @Param("doctorId") Long doctorId);

	@Query("SELECT COUNT(a) FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDate = :appointmentDate")
	long countTodayAppointmentsForDoctor(@Param("appointmentDate") LocalDate localDate,
			@Param("doctorId") long doctorId);

	@Query("SELECT COUNT(a) FROM Appointment a WHERE a.branch.id = :branchId AND a.appointmentDate = :appointmentDate")
	long countTodayAppointmentsForHR(@Param("appointmentDate") LocalDate localDate, @Param("branchId") int branchId);

}