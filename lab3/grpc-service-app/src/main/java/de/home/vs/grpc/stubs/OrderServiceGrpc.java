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
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.15.0)",
    comments = "Source: shop.proto")
public final class OrderServiceGrpc {

  private OrderServiceGrpc() {}

  public static final String SERVICE_NAME = "OrderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty,
      de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> getGetOrdersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getOrders",
      requestType = de.home.vs.grpc.stubs.ShopProt.Empty.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.showAllShortOrders.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty,
      de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> getGetOrdersMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty, de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> getGetOrdersMethod;
    if ((getGetOrdersMethod = OrderServiceGrpc.getGetOrdersMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetOrdersMethod = OrderServiceGrpc.getGetOrdersMethod) == null) {
          OrderServiceGrpc.getGetOrdersMethod = getGetOrdersMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.Empty, de.home.vs.grpc.stubs.ShopProt.showAllShortOrders>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "OrderService", "getOrders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.showAllShortOrders.getDefaultInstance()))
                  .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("getOrders"))
                  .build();
          }
        }
     }
     return getGetOrdersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id,
      de.home.vs.grpc.stubs.ShopProt.showOrderResponse> getGetSingleOrderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getSingleOrder",
      requestType = de.home.vs.grpc.stubs.ShopProt.Id.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.showOrderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id,
      de.home.vs.grpc.stubs.ShopProt.showOrderResponse> getGetSingleOrderMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id, de.home.vs.grpc.stubs.ShopProt.showOrderResponse> getGetSingleOrderMethod;
    if ((getGetSingleOrderMethod = OrderServiceGrpc.getGetSingleOrderMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetSingleOrderMethod = OrderServiceGrpc.getGetSingleOrderMethod) == null) {
          OrderServiceGrpc.getGetSingleOrderMethod = getGetSingleOrderMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.Id, de.home.vs.grpc.stubs.ShopProt.showOrderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "OrderService", "getSingleOrder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.showOrderResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("getSingleOrder"))
                  .build();
          }
        }
     }
     return getGetSingleOrderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addNewOrder,
      de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> getAddOrderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addOrder",
      requestType = de.home.vs.grpc.stubs.ShopProt.addNewOrder.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addNewOrder,
      de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> getAddOrderMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addNewOrder, de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> getAddOrderMethod;
    if ((getAddOrderMethod = OrderServiceGrpc.getAddOrderMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getAddOrderMethod = OrderServiceGrpc.getAddOrderMethod) == null) {
          OrderServiceGrpc.getAddOrderMethod = getAddOrderMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.addNewOrder, de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "OrderService", "addOrder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.addNewOrder.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("addOrder"))
                  .build();
          }
        }
     }
     return getAddOrderMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OrderServiceStub newStub(io.grpc.Channel channel) {
    return new OrderServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OrderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new OrderServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OrderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new OrderServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class OrderServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getOrders(de.home.vs.grpc.stubs.ShopProt.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> responseObserver) {
      asyncUnimplementedUnaryCall(getGetOrdersMethod(), responseObserver);
    }

    /**
     */
    public void getSingleOrder(de.home.vs.grpc.stubs.ShopProt.Id request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showOrderResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetSingleOrderMethod(), responseObserver);
    }

    /**
     */
    public void addOrder(de.home.vs.grpc.stubs.ShopProt.addNewOrder request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddOrderMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetOrdersMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.Empty,
                de.home.vs.grpc.stubs.ShopProt.showAllShortOrders>(
                  this, METHODID_GET_ORDERS)))
          .addMethod(
            getGetSingleOrderMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.Id,
                de.home.vs.grpc.stubs.ShopProt.showOrderResponse>(
                  this, METHODID_GET_SINGLE_ORDER)))
          .addMethod(
            getAddOrderMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.addNewOrder,
                de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse>(
                  this, METHODID_ADD_ORDER)))
          .build();
    }
  }

  /**
   */
  public static final class OrderServiceStub extends io.grpc.stub.AbstractStub<OrderServiceStub> {
    private OrderServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private OrderServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new OrderServiceStub(channel, callOptions);
    }

    /**
     */
    public void getOrders(de.home.vs.grpc.stubs.ShopProt.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetOrdersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSingleOrder(de.home.vs.grpc.stubs.ShopProt.Id request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showOrderResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetSingleOrderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addOrder(de.home.vs.grpc.stubs.ShopProt.addNewOrder request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddOrderMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OrderServiceBlockingStub extends io.grpc.stub.AbstractStub<OrderServiceBlockingStub> {
    private OrderServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private OrderServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new OrderServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.showAllShortOrders getOrders(de.home.vs.grpc.stubs.ShopProt.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetOrdersMethod(), getCallOptions(), request);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.showOrderResponse getSingleOrder(de.home.vs.grpc.stubs.ShopProt.Id request) {
      return blockingUnaryCall(
          getChannel(), getGetSingleOrderMethod(), getCallOptions(), request);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse addOrder(de.home.vs.grpc.stubs.ShopProt.addNewOrder request) {
      return blockingUnaryCall(
          getChannel(), getAddOrderMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OrderServiceFutureStub extends io.grpc.stub.AbstractStub<OrderServiceFutureStub> {
    private OrderServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private OrderServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new OrderServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.showAllShortOrders> getOrders(
        de.home.vs.grpc.stubs.ShopProt.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetOrdersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.showOrderResponse> getSingleOrder(
        de.home.vs.grpc.stubs.ShopProt.Id request) {
      return futureUnaryCall(
          getChannel().newCall(getGetSingleOrderMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse> addOrder(
        de.home.vs.grpc.stubs.ShopProt.addNewOrder request) {
      return futureUnaryCall(
          getChannel().newCall(getAddOrderMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ORDERS = 0;
  private static final int METHODID_GET_SINGLE_ORDER = 1;
  private static final int METHODID_ADD_ORDER = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OrderServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OrderServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_ORDERS:
          serviceImpl.getOrders((de.home.vs.grpc.stubs.ShopProt.Empty) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllShortOrders>) responseObserver);
          break;
        case METHODID_GET_SINGLE_ORDER:
          serviceImpl.getSingleOrder((de.home.vs.grpc.stubs.ShopProt.Id) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showOrderResponse>) responseObserver);
          break;
        case METHODID_ADD_ORDER:
          serviceImpl.addOrder((de.home.vs.grpc.stubs.ShopProt.addNewOrder) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.addNewOrderResponse>) responseObserver);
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

  private static abstract class OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OrderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return de.home.vs.grpc.stubs.ShopProt.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OrderService");
    }
  }

  private static final class OrderServiceFileDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier {
    OrderServiceFileDescriptorSupplier() {}
  }

  private static final class OrderServiceMethodDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OrderServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OrderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OrderServiceFileDescriptorSupplier())
              .addMethod(getGetOrdersMethod())
              .addMethod(getGetSingleOrderMethod())
              .addMethod(getAddOrderMethod())
              .build();
        }
      }
    }
    return result;
  }
}
