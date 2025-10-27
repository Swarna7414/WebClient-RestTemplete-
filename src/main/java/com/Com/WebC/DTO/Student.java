package com.Com.WebC.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Data
public class Student {
    private String name;
    private String email;
    private Integer age;
    private List<String> subjects;
    private Map<String, String> grades;
}