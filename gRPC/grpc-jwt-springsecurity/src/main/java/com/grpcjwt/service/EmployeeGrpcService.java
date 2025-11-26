package com.grpcjwt.service;

import com.google.protobuf.Empty;
import com.grpc.Employee;
import com.grpc.EmployeeServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class EmployeeGrpcService extends EmployeeServiceGrpc.EmployeeServiceImplBase {
    @Override
    public void getEmployeeInfo(Empty request, StreamObserver<Employee> responseObserver) {
        responseObserver.onNext(Employee.newBuilder().setName("vishal").setSalary(15000).build());
        responseObserver.onCompleted();
    }
}
