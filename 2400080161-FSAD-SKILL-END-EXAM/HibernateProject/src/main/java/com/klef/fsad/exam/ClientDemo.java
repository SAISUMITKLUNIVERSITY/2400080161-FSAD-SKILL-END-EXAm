package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner 
{
    @Autowired
    private ProjectService service;

    @Override
    public void run(String... args) throws Exception 
    {
        // INSERT
        Project p = new Project("AI System", "ML Project", new Date(), "In Progress");
        Project saved = service.saveProject(p);

        System.out.println("Inserted ID: " + saved.getId());

        // FETCH BY ID
        Project fetched = service.getProjectById(saved.getId());

        System.out.println("Fetched Project:");
        System.out.println(fetched.getName() + " - " + fetched.getStatus());
    }
}