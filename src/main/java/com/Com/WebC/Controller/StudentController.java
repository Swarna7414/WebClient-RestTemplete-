package com.Com.WebC.Controller;

import com.Com.WebC.DTO.Response;
import com.Com.WebC.DTO.Student;
import com.Com.WebC.Service.CommunicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    private final CommunicationService communicationService;

    @GetMapping("/Check")
    public String checkWorking(){
        return "Working ra Pilla Pumka";
    }

    @PostMapping("/post")
    public ResponseEntity<Response> hitStudent(@RequestBody  Student student){
        return ResponseEntity.status(HttpStatus.CREATED).body(communicationService.HitCreateStudent(student));
    }

    @GetMapping("/hit/get/{id}")
    public ResponseEntity<Response> hitStudent(@PathVariable Long id){
        return ResponseEntity.ok(communicationService.getStudentHit(id));
    }

    @GetMapping("/hit/getemail")
    public ResponseEntity<Response> hitStudentMail(@RequestParam String email){
        return ResponseEntity.ok(communicationService.getFromStudentMail(email));
    }

    @PutMapping("/hit/Update")
    public ResponseEntity<Response> updateStudent(@RequestParam String email, @RequestBody Student student){
        return ResponseEntity.ok(communicationService.updateStudent(email,student));
    }

    @DeleteMapping("/hit/delete/{id}")
    public ResponseEntity<Student> deleteStudent(@PathVariable Long id){
        communicationService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/respose/getemail")
    public ResponseEntity<Response> getStudentResponse(String email){
        return communicationService.hitWithExchange(email);
    }


}
