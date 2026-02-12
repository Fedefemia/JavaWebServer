package com.myserver;

import java.net.URL;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;

public class Client {
    public static void main(String[] args) throws Exception {
        URL wsdlUrl = new URL("http://localhost:8080/hello?wsdl");

        QName serviceName = new QName("http://myserver.com/", "HelloService");
        QName portName    = new QName("http://myserver.com/", "HelloPort");

        Service service = Service.create(wsdlUrl, serviceName);
        
        HelloService port = service.getPort(portName, HelloService.class);

        String risposta = port.hello("Fede");
        System.out.println("Risposta del server: " + risposta);
    }
}