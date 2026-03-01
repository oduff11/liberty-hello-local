package com.example;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

// @ApplicationPath sets the base URL path for all REST resources in this app.
// All endpoints will be under /api/...
@ApplicationPath("/api")
public class HelloApplication extends Application {
    // Intentionally empty. Jakarta REST scans for @Path classes automatically.
}
