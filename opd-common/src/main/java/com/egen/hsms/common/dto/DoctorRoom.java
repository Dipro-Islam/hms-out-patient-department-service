package com.egen.hsms.common.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DoctorRoom {
	
	private long id;
	private long departmentId;
	private long patients;
	private String room;
	private String roomname;
	private String department;
	private String doctor;
	
	public DoctorRoom(long id, long departmentId, String room, String roomname, String department, String doctor) {
		this.id = id;
		this.departmentId = departmentId;
		this.room = room;
		this.roomname = roomname;
		this.department = department;
		this.doctor = doctor;
	}

}
