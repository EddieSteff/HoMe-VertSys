package de.home.vs.grpc.stubs;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 * <pre>
 * two methods: for fetching all items an fetching a specific item based on an item-ID 
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.15.0)",
    comments = "Source: shop.proto")
public final class ShopServiceGrpc {

  private ShopServiceGrpc() {}

  public static final String SERVICE_NAME = "ShopService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.ItemRequest,
      de.home.vs.grpc.stubs.Shop.ItemResponse> getGetItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getItem",
      requestType = de.home.vs.grpc.stubs.Shop.ItemRequest.class,
      responseType = de.home.vs.grpc.stubs.Shop.ItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.ItemRequest,
      de.home.vs.grpc.stubs.Shop.ItemResponse> getGetItemMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.ItemRequest, de.home.vs.grpc.stubs.Shop.ItemResponse> getGetItemMethod;
    if ((getGetItemMethod = ShopServiceGrpc.getGetItemMethod) == null) {
      synchronized (ShopServiceGrpc.class) {
        if ((getGetItemMethod = ShopServiceGrpc.getGetItemMethod) == null) {
          ShopServiceGrpc.getGetItemMethod = getGetItemMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.Shop.ItemRequest, de.home.vs.grpc.stubs.Shop.ItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ShopService", "getItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.Shop.ItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.Shop.ItemResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ShopServiceMethodDescriptorSupplier("getItem"))
                  .build();
          }
        }
     }
     return getGetItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.Empty,
      de.home.vs.grpc.stubs.Shop.ItemsResponse> getGetAllItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAllItems",
      requestType = de.home.vs.grpc.stubs.Shop.Empty.class,
      responseType = de.home.vs.grpc.stubs.Shop.ItemsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.Empty,
      de.home.vs.grpc.stubs.Shop.ItemsResponse> getGetAllItemsMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.Shop.Empty, de.home.vs.grpc.stubs.Shop.ItemsResponse> getGetAllItemsMethod;
    if ((getGetAllItemsMethod = ShopServiceGrpc.getGetAllItemsMethod) == null) {
      synchronized (ShopServiceGrpc.class) {
        if ((getGetAllItemsMethod = ShopServiceGrpc.getGetAllItemsMethod) == null) {
          ShopServiceGrpc.getGetAllItemsMethod = getGetAllItemsMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.Shop.Empty, de.home.vs.grpc.stubs.Shop.ItemsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ShopService", "getAllItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.Shop.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.Shop.ItemsResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ShopServiceMethodDescriptorSupplier("getAllItems"))
                  .build();
          }
        }
     }
     return getGetAllItemsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ShopServiceStub newStub(io.grpc.Channel channel) {
    return new ShopServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ShopServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ShopServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ShopServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ShopServiceFutureStub(channel);
  }

  /**
   * <pre>
   * two methods: for fetchiung all items an fetching a specific item based on an item-ID 
   * </pre>
   */
  public static abstract class ShopServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getItem(de.home.vs.grpc.stubs.Shop.ItemRequest request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetItemMethod(), responseObserver);
    }

    /**
     */
    public void getAllItems(de.home.vs.grpc.stubs.Shop.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemsResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllItemsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetItemMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.Shop.ItemRequest,
                de.home.vs.grpc.stubs.Shop.ItemResponse>(
                  this, METHODID_GET_ITEM)))
          .addMethod(
            getGetAllItemsMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.Shop.Empty,
                de.home.vs.grpc.stubs.Shop.ItemsResponse>(
                  this, METHODID_GET_ALL_ITEMS)))
          .build();
    }
  }

  /**
   * <pre>
   * two methods: for fetchiung all items an fetching a specific item based on an item-ID 
   * </pre>
   */
  public static final class ShopServiceStub extends io.grpc.stub.AbstractStub<ShopServiceStub> {
    private ShopServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ShopServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShopServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ShopServiceStub(channel, callOptions);
    }

    /**
     */
    public void getItem(de.home.vs.grpc.stubs.Shop.ItemRequest request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAllItems(de.home.vs.grpc.stubs.Shop.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemsResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllItemsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * two methods: for fetchiung all items an fetching a specific item based on an item-ID 
   * </pre>
   */
  public static final class ShopServiceBlockingStub extends io.grpc.stub.AbstractStub<ShopServiceBlockingStub> {
    private ShopServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ShopServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShopServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ShopServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public de.home.vs.grpc.stubs.Shop.ItemResponse getItem(de.home.vs.grpc.stubs.Shop.ItemRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetItemMethod(), getCallOptions(), request);
    }

    /**
     */
    public de.home.vs.grpc.stubs.Shop.ItemsResponse getAllItems(de.home.vs.grpc.stubs.Shop.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllItemsMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * two methods: for fetchiung all items an fetching a specific item based on an item-ID 
   * </pre>
   */
  public static final class ShopServiceFutureStub extends io.grpc.stub.AbstractStub<ShopServiceFutureStub> {
    private ShopServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ShopServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShopServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ShopServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.Shop.ItemResponse> getItem(
        de.home.vs.grpc.stubs.Shop.ItemRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetItemMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.Shop.ItemsResponse> getAllItems(
        de.home.vs.grpc.stubs.Shop.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllItemsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ITEM = 0;
  private static final int METHODID_GET_ALL_ITEMS = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ShopServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ShopServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_ITEM:
          serviceImpl.getItem((de.home.vs.grpc.stubs.Shop.ItemRequest) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemResponse>) responseObserver);
          break;
        case METHODID_GET_ALL_ITEMS:
          serviceImpl.getAllItems((de.home.vs.grpc.stubs.Shop.Empty) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.Shop.ItemsResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class ShopServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ShopServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return de.home.vs.grpc.stubs.Shop.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ShopService");
    }
  }

  private static final class ShopServiceFileDescriptorSupplier
      extends ShopServiceBaseDescriptorSupplier {
    ShopServiceFileDescriptorSupplier() {}
  }

  private static final class ShopServiceMethodDescriptorSupplier
      extends ShopServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ShopServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ShopServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ShopServiceFileDescriptorSupplier())
              .addMethod(getGetItemMethod())
              .addMethod(getGetAllItemsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
