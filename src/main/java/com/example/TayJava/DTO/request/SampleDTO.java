package com.example.TayJava.DTO.request;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
@ToString
public class SampleDTO implements Serializable {
    private Integer id;
    private String name;
}
