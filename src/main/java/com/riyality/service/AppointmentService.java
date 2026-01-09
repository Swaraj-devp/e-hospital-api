package com.riyality.service;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;

import com.riyality.dto.appointments.AppointmentRequestDto;
import com.riyality.dto.appointments.AppointmentResponseDto;

public interface AppointmentService {

	boolean addAppointment( AppointmentRequestDto dto );

	List<AppointmentResponseDto> getTodaysAppointments( int branchId );

	AppointmentResponseDto getAppointmentById( Long id );

	boolean updateAppointment( @Valid AppointmentRequestDto dto );

	List<AppointmentResponseDto> getTodaysAppointmentsForADoctor( Long doctorId, long branchId );

		AppointmentResponseDto updateAppointmentStatus( Long id );

		long getTodaysAppointmentsCountForDoctor(int branchId,long doctorId);

		long getTodaysAppointmentsCountForHR(int branchId);

		
		

}
