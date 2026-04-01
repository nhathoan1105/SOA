package com.example.service;

import javax.xml.ws.Endpoint;

public class Publisher {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8080/calculator", new CalculatorService());
        System.out.println("Đang chạy tại: http://localhost:8080/calculator?wsdl");
    }
}