package com.imagine.api.student.managment;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentAPI {
	
	private static List<StudentDO> studentList = new ArrayList<>();
	private static Integer studentID = 0;
	
	static {
		studentList.add(new StudentDO(++studentID,"Niranjan"));
		studentList.add(new StudentDO(++studentID, "Shoiab"));
	}
	
	@GetMapping("/Students")
	public ResponseEntity<?> get(){
		if(studentList.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return new ResponseEntity<>(studentList, HttpStatus.OK);
	}
	
	@PostMapping("/Students")
	public ResponseEntity<StudentDO> add(@RequestBody StudentDO DO){
		DO.setId(++studentID);
		studentList.add(DO);
		return new ResponseEntity<>(DO,HttpStatus.CREATED);
	}
	
	@PutMapping("/Students")
	public ResponseEntity<?> update(@RequestBody StudentDO DO){
		if(studentList.contains(DO)) {
			int index = studentList.indexOf(DO);
			studentList.set(index, DO);
			
			return new ResponseEntity<>(DO, HttpStatus.OK);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/Students/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Integer id){
		StudentDO stDO = new StudentDO(id);
		
		if(studentList.contains(stDO)) {
			studentList.remove(stDO);
			
			return ResponseEntity.noContent().build();
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}

}
