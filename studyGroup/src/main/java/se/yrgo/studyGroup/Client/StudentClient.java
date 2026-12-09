package se.yrgo.studyGroup.Client;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@Service
public class StudentClient {


    private final LoadBalancerClient loadBalancerClient;
    private final RestClient restClient;

    public StudentClient(LoadBalancerClient loadBalancerClient) {
        this.loadBalancerClient = loadBalancerClient;
        this.restClient = RestClient.builder().build();
    }



}
