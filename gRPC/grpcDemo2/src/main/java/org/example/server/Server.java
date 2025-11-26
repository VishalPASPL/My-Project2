package org.example.server;

import io.grpc.stub.StreamObserver;
import org.example.StudentRequest;
import org.example.StudentResponse;
import org.example.StudentServiceGrpc;
import org.lognet.springboot.grpc.GRpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@GRpcService
public class Server extends StudentServiceGrpc.StudentServiceImplBase {

    Logger logger = LoggerFactory.getLogger(Server.class);

    public void getStudent(org.example.StudentRequest request,
                           io.grpc.stub.StreamObserver<org.example.StudentResponse> responseObserver) {

        logger.info("got request = "+ request.getId());
        StudentResponse studentResponse =  StudentResponse.newBuilder().setAge(10).setName("Anubhav").build();
        responseObserver.onNext(studentResponse);
        responseObserver.onCompleted();
    }
    public void serverSideStreaming(org.example.StudentRequest request,
                                    io.grpc.stub.StreamObserver<org.example.StudentResponse> responseObserver) {
        logger.info(" got the request from Client "+ request.getId());
        for (int i=0;i<50;i++) {
            StudentResponse studentResponse1 = StudentResponse.newBuilder().setAge(10).setName("Anubhav").build();
            responseObserver.onNext(studentResponse1);
        }
        responseObserver.onCompleted();
    }

    /**
     */
    public io.grpc.stub.StreamObserver<org.example.StudentRequest> clientSideStreaming(
            io.grpc.stub.StreamObserver<org.example.StudentResponse> responseObserver) {
        logger.info("got the requests");
        var streamobserver = new StreamObserver<StudentRequest>() {
            @Override
            public void onNext(StudentRequest studentRequest) {
                logger.info("request received"+ studentRequest.getId());
                responseObserver.onNext(StudentResponse.newBuilder().setName("Vishal").setAge(23).build());
            }

            @Override
            public void onError(Throwable throwable) {
                logger.error("error occurred");
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(StudentResponse.getDefaultInstance());
                responseObserver.onCompleted();
                logger.info("completed all the request");
            }
        };
        return streamobserver;
    }

    /**
     */
    public io.grpc.stub.StreamObserver<org.example.StudentRequest> biDirectionalStreaming(
            io.grpc.stub.StreamObserver<org.example.StudentResponse> responseObserver) {
        var streamobserver = new StreamObserver<StudentRequest>() {
            @Override
            public void onNext(StudentRequest studentRequest) {

            }

            @Override
            public void onError(Throwable throwable) {
                logger.error("error occurred");

            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(StudentResponse.getDefaultInstance());
                responseObserver.onCompleted();
                logger.info("completed all the request");
            }
        };
        return streamobserver;
    }
}
