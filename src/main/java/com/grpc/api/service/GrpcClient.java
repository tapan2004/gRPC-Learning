package com.grpc.api.service;

import com.grpc.api.proto.GreeterGrpc;
import com.grpc.api.proto.HelloReply;
import com.grpc.api.proto.HelloRequest;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        GreeterGrpc.GreeterBlockingStub stub =
                GreeterGrpc.newBlockingStub(channel);

        HelloRequest request = HelloRequest.newBuilder()
                .setName("Tapan")
                .build();

        HelloReply response = stub.sayHello(request);

        System.out.println("Server response: " + response.getMessage());

        channel.shutdown();
    }
}
