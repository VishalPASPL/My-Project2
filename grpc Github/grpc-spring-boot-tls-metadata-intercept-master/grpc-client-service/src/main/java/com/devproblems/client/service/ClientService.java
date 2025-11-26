package com.devproblems.client.service;

import com.devproblems.shared.DevProblemsServiceGrpc;
import com.devproblems.shared.Request;
import com.devproblems.shared.Response;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class ClientService {
    @GrpcClient("grpc-channel")
    DevProblemsServiceGrpc.DevProblemsServiceBlockingStub client;
    public String getUpperCase(String lowerCase) {
        try {
            Response response = client.getUpperCaseString(Request.newBuilder().setLowerCase(lowerCase).build());
            return response.getUpperCase();
        } catch (Exception e) {
            log.error("error {}", e.getMessage());
        }
        return "";
    }
}
