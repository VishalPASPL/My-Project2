package org.example.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import org.example.StudentRequest;
import org.example.StudentResponse;
import org.example.StudentServiceGrpc;
import org.example.StudentServiceGrpc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class Client {

    static Logger logger = LoggerFactory.getLogger(Client.class);

    public static void main(String[] args) {
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress("localhost", 6565).usePlaintext().build();

        StudentServiceGrpc.StudentServiceStub nonBlockingStub = StudentServiceGrpc.newStub(managedChannel);

        Scanner scanner = new Scanner(System.in);

        int choice=-1;
        do{
            System.out.println("enter 1 for no streaming, 2 for serverside streaming, 3 for clientside streaming, 4 for bidirectionalside streaming");
            choice = scanner.nextInt();
            switch (choice){
                case 1:
                    nostreaming(managedChannel);
                    break;
                case 2:
                    serversidestreaming(nonBlockingStub);
                    break;
                case 3:
                    clientsidestreaming(nonBlockingStub);
                    break;
                case 4:
                    bidirectionalsidestreaming(nonBlockingStub);
                    break;
            }
        }while (choice != -1);
    }

    private static void bidirectionalsidestreaming(StudentServiceGrpc.StudentServiceStub nonBlockingStub) {
        StreamObserver<StudentResponse> studentResponseStreamObserver1 = new StreamObserver<StudentResponse>() {
            @Override
            public void onNext(StudentResponse studentResponse) {
                logger.info("Response from Server "+studentResponse.getName()+" "+studentResponse.getAge());
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {

            }
        };

        StreamObserver<StudentRequest> streamObserver1 = nonBlockingStub.biDirectionalStreaming(studentResponseStreamObserver1);
        for (int i=0;i<100;i++){
            streamObserver1.onNext(StudentRequest.newBuilder().build());
        }
        streamObserver1.onCompleted();
    }

    private static void clientsidestreaming(StudentServiceGrpc.StudentServiceStub nonBlockingStub) {
        StreamObserver<StudentResponse> studentResponseStreamObserver = new StreamObserver<StudentResponse>() {
            @Override
            public void onNext(StudentResponse studentResponse) {
                logger.info("Response from Server "+studentResponse.getName()+" "+studentResponse.getAge());
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {

            }
        };

        StreamObserver<StudentRequest> streamObserver= nonBlockingStub.clientSideStreaming(studentResponseStreamObserver);
        for (int i=0;i<50;i++){
            streamObserver.onNext(StudentRequest.newBuilder().build());
        }
        streamObserver.onCompleted();
    }

    private static void serversidestreaming(StudentServiceGrpc.StudentServiceStub nonBlockingStub) {
        nonBlockingStub.serverSideStreaming(StudentRequest.newBuilder().build(), new StreamObserver<StudentResponse>() {
            @Override
            public void onNext(StudentResponse studentResponse) {
                logger.info("response from server = "+studentResponse.getName()+" "+studentResponse.getAge());

            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {

            }
        });
    }

    private static void nostreaming(ManagedChannel managedChannel) {
        StudentServiceGrpc.StudentServiceBlockingStub blockingStub = StudentServiceGrpc.newBlockingStub(managedChannel);
        StudentResponse studentResponse = blockingStub.getStudent(StudentRequest.newBuilder().setId(1).build());
        logger.info("response = "+ studentResponse.getName() +" " + studentResponse.getAge());
    }
}
