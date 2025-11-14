package com.example.demoForJpa.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoForJpa.entity.Student;

// inclodu both controll  
@RestController
public class StudentController {
    
	@Autowired
	StudentRepo studentRepo;
	
	@PostMapping("/api/student")
	public RepositoryEntity<student> saveStudent(@RequestBody Student student) {
		return new RepositoryEntity<>(student),HttpStatus.CREATED)
		//System.out.println(student);
	}
	@GetMapping("/api/student") // get all the student 
	public RepositoryEntity<List<student>> getStudent() {
	return new RepositoryEntity<> (studentRepo.findAll))
	//System.out.println(student);
}
	@PutMapping("/api/student")
	public RepositoryEntity<List<student>> updateStudent(PathVariable long id) {
		// db lo unda leda ani check chestam
			Optional<Student> student=studentRepo(@PathVariable long id){
			  if(sudent.isPresent()) {
				  return new ResponseEntity<> student.get(),HttpStatus.ok);
			  }
			  else {
				  retun new ResponseEntity<>(HttpStatus.NOT_FOUND)
			  }
			  }
				return new RepositoryEntity<> (studentRepo.findAll))
			}
	
	@GetMapping("/api/student/{id}") // get individual student 
	public RepositoryEntity<List<student>> getStudent(PathVariable long id) {
	// db lo unda leda ani check chestam
		Optional<Student> student=studentRepo(@PathVariable long id){
		  if(sudent.isPresent()) {
			  return new ResponseEntity<> student.get(),HttpStatus.ok);
		  }
		  else {
			  retun new ResponseEntity<>(HttpStatus.NOT_FOUND)
		  }
		  }
			return new RepositoryEntity<> (studentRepo.findAll))
		}
}
