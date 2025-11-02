package com.imagine.api.student.managment;

import java.util.Objects;

public class StudentDO {
	private int id;
	private String name;
	
	public StudentDO() {
	}
	
	public StudentDO(String name) {
		super();
		this.name = name;
	}
	
	public StudentDO(int id) {
		super();
		this.id = id;
	}
	
	public StudentDO(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentDO other = (StudentDO) obj;
		return id == other.id;
	}
}
