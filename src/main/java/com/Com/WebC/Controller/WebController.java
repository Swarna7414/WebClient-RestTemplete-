package com.Com.WebC.Controller;

import com.Com.WebC.DTO.Response;
import com.Com.WebC.DTO.Student;
import com.Com.WebC.Service.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/getweb")
@RequiredArgsConstructor
public class WebController {

    @Autowired
    private WebService webService;


    @GetMapping("/Check")
    public String checkWorking(){
        return "Working ra Pumka";
    }

    @PostMapping("/create")
    public Response hitStudent(@RequestBody Student student){
        Mono<Response> response =  webService.createStudent(student);
        return response.block();
    }

    @GetMapping("/get/{id}")
    public Response getStudent(@PathVariable Long id){
        Mono<Response> response = webService.getById(id);
        return response.block();
    }

    @GetMapping("/byEmail")
    public Response getByEmail(@RequestParam String email){
        Mono<Response> response = webService.getByName(email);
        return response.block();
    }

    @PutMapping("/update")
    public Response updateByEmail(@RequestParam String email, @RequestBody Student student){
        Mono<Response> response = webService.updateByEmail(email, student);
        return response.block();
    }

    @GetMapping("/all")
    public List<Response> getAll(){
        Flux<Response> response = webService.getAll();
        return response.collectList().block();
    }
}