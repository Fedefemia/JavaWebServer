package com.myserver;

import jakarta.xml.ws.Endpoint;

public class Mocker {
    public static void main(String[] args) {
        String url = "http://localhost:8080/hello";
        Endpoint.publish(url, new Hello());
        System.out.println("SOAP service pubblicato su: " + url);
        System.out.println("WSDL disponibile su: " + url + "?wsdl");
    }
}