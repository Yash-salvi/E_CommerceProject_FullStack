package com.example.demo.models;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "userView", types = { User.class })
public interface UserProjection {
    int getId();
    String getUsername();
    String getEmail();
    String getMobile();
}
