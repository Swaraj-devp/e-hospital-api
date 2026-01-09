package com.riyality.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.riyality.dao.StaffRepository;
import com.riyality.service.StaffService;

@Service
public class StaffServiceImpl implements StaffService {

	@Autowired
	private StaffRepository staffRepository;
	
	@Override
	public long getStaffCount() {
		return staffRepository.count();
	}

}
