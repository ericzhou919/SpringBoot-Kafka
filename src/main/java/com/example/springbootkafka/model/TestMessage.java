package com.example.springbootkafka.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class TestMessage {
    private int id;
    private String message;
}
