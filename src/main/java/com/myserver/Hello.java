package com.myserver;

import jakarta.jws.WebService;

@WebService(endpointInterface = "com.myserver.HelloService",
            serviceName = "HelloService",
            portName = "HelloPort")
public class Hello implements HelloService {

    @Override
    public String hello(String name) {
        if (name == null || name.isBlank()) return "Ciao";
        return "Ciao " + name.trim();
    }
}