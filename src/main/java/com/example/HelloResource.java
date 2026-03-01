package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

// @Path("/hello") means this class handles requests to /api/hello
@Path("/hello")
public class HelloResource {

    // @GET means this method handles HTTP GET requests
    // @Produces says we're returning plain text
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String sayHello() {
        return "Hello, World!";
    }
}
