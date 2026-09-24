package com.grpc.api.service;

import com.grpc.api.proto.GreeterGrpc;
import com.grpc.api.proto.HelloReply;
import com.grpc.api.proto.HelloRequest;
import io.grpc.stub.StreamObserver;

public class GreeterService extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        String name = request.getName();

        System.out.println("Received request from: " + name);

        HelloReply response = HelloReply.newBuilder()
                .setMessage("Hello " + name + "!")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
