package se.yrgo.studyGroup.Client;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@Service
public class StudentClient {


    private final RestClient restClient;

    public StudentClient(@Value("${services.student.url}") String url) {
        this.restClient = RestClient.create(url);
    }




}
