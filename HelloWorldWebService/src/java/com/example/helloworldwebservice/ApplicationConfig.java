package com.example.helloworldwebservice;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("webresources")
public class ApplicationConfig extends Application {
    // No need to override getClasses()
}