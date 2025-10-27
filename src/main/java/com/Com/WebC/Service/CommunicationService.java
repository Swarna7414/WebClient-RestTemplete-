package com.Com.WebC.Service;

import com.Com.WebC.DTO.Response;
import com.Com.WebC.DTO.Student;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommunicationService {

    @Autowired
    private final RestTemplate restTemplate;

    @Value("${baseurl}")
    private String baseurl;


    public Response HitCreateStudent(Student student){
        String uri = baseurl+"/create";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Student> studentHttpEntity = new HttpEntity<>(student, httpHeaders);
        ResponseEntity<Response> response = restTemplate.exchange(uri,HttpMethod.POST,studentHttpEntity, Response.class);
        return response.getBody();
    }

    public Response getStudentHit(Long id){
        String uri=UriComponentsBuilder.fromHttpUrl(baseurl).path("/get/{id}").buildAndExpand(id).toUriString();
        log.info(uri);
        return restTemplate.getForEntity(uri, Response.class,id).getBody();
    }


    public Response getFromStudentMail(String email){
        String uri = UriComponentsBuilder.fromHttpUrl(baseurl)
                .path("/get/byemail")
                .queryParam("email",email)
                .toUriString();

        log.info(uri);

        ResponseEntity<Response> studentEntity= restTemplate.getForEntity(uri, Response.class);

        return studentEntity.getBody();

    }

    public Response updateStudent(String email, Student student){
        String uri = UriComponentsBuilder.fromHttpUrl(baseurl).path("/update").queryParam("email", email).toUriString();

        HttpEntity<Student> httpEntity = new HttpEntity<>(student);

        ResponseEntity<Response> responseEntity = restTemplate.exchange(uri, HttpMethod.PUT,httpEntity, Response.class);

        return responseEntity.getBody();
    }

    public void deleteStudent(Long id){
        String uri = UriComponentsBuilder.fromHttpUrl(baseurl).path("/delete/{id}").buildAndExpand(id).toUriString();

        restTemplate.delete(uri,id);
    }

    public ResponseEntity<Response> hitWithExchange(String email){

        String uri = UriComponentsBuilder.fromHttpUrl(baseurl).path("/get/byemail")
                .queryParam("email",email).toUriString();

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> studentHttpEntity = new HttpEntity<>(httpHeaders);

        ResponseEntity<Response> responseEntity = restTemplate.exchange(uri, HttpMethod.GET,studentHttpEntity, Response.class);

        return responseEntity;
    }

}