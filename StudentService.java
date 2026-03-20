// 1. Package declaration (optional, but always recommended): 
//package com.myapp.student; 


// 2. Import statements (bring in classes from other packages): 
//import java.util.List; 
//import java.util.ArrayList; 
//import java.time.LocalDate;

// 3. Class declaration (one public class per file): 
public class StudentService {

  // 4. Fields (instance variables — data belonging to each object):     
  private String universityName;     
  private int maxStudents;


  // 5. Constructor (creates new objects):     
  public StudentService(String universityName, int maxStudents) {   
    this.universityName = universityName;         
    this.maxStudents    = maxStudents;     
  } 


  // 6. Methods (actions the object can perform):     
  public void enrolStudent(String name) {         
    System.out.println("Enrolling " + name + " at " + universityName); 
  } 
  
  public int checkSlots(int enrolNum){
    int slots = maxStudents - enrolNum;
    return slots;
  }
    
    
  // 7. Main method (program entry point — only in one class):     
  public static void main(String[] args) { 

    StudentService service = new StudentService("Strathmore", 500);         
    service.enrolStudent("Alice");     
    System.out.print(service.checkSlots(200));

  } 
} 