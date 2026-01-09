package com.riyality.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.riyality.service.StaffService;

@RestController
@RequestMapping("/staffs")
public class StaffController {
	@Autowired
	private StaffService staffservice;

	@GetMapping("/staffcount")
	public long getStaffCount() {
		return staffservice.getStaffCount();
	}

}
