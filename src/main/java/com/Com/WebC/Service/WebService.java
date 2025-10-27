package com.Com.WebC.Service;


import com.Com.WebC.DTO.Response;
import com.Com.WebC.DTO.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class WebService {

    @Autowired
    private final WebClient webClient;

    public Mono<Response> createStudent(Student student){
        return webClient.post().uri("/create").bodyValue(student).retrieve().bodyToMono(Response.class);
    }

    public Mono<Response> getById(Long id){
        return webClient.get().uri("/get/{id}",id).retrieve().bodyToMono(Response.class);
    }

    public Mono<Response> getByName(String email){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/get/byemail").queryParam("email",email).build())
                .retrieve().bodyToMono(Response.class);
    }

    public Mono<Response> updateByEmail(String email, Student student){
        return webClient.put().
                uri(uriBuilder -> uriBuilder.path("/update").queryParam("email",email).build())
                .bodyValue(student).retrieve().bodyToMono(Response.class);
    }

    public Mono<String> deleteById(Long id){
        return webClient.delete().uri("/delete/{id}").retrieve().bodyToMono(String.class);
    }

    public Flux<Response> getAll(){
        return webClient.get().uri("/all").retrieve().bodyToFlux(Response.class);
    }

    public Mono<Response> getByIdWithAnyMethod(String email){
        return webClient.method(HttpMethod.GET).
                uri(uriBuilder -> uriBuilder.path("/get/byemail").queryParam("email",email).build())
                .retrieve().bodyToMono(Response.class);
    }


}