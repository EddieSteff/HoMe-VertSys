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
public final class ArticleListServiceGrpc {

  private ArticleListServiceGrpc() {}

  public static final String SERVICE_NAME = "ArticleListService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty,
      de.home.vs.grpc.stubs.ShopProt.showAllArticles> getGetAllArticlesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAllArticles",
      requestType = de.home.vs.grpc.stubs.ShopProt.Empty.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.showAllArticles.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty,
      de.home.vs.grpc.stubs.ShopProt.showAllArticles> getGetAllArticlesMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Empty, de.home.vs.grpc.stubs.ShopProt.showAllArticles> getGetAllArticlesMethod;
    if ((getGetAllArticlesMethod = ArticleListServiceGrpc.getGetAllArticlesMethod) == null) {
      synchronized (ArticleListServiceGrpc.class) {
        if ((getGetAllArticlesMethod = ArticleListServiceGrpc.getGetAllArticlesMethod) == null) {
          ArticleListServiceGrpc.getGetAllArticlesMethod = getGetAllArticlesMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.Empty, de.home.vs.grpc.stubs.ShopProt.showAllArticles>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ArticleListService", "getAllArticles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.showAllArticles.getDefaultInstance()))
                  .setSchemaDescriptor(new ArticleListServiceMethodDescriptorSupplier("getAllArticles"))
                  .build();
          }
        }
     }
     return getGetAllArticlesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id,
      de.home.vs.grpc.stubs.ShopProt.showArticleFull> getGetArticleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getArticle",
      requestType = de.home.vs.grpc.stubs.ShopProt.Id.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.showArticleFull.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id,
      de.home.vs.grpc.stubs.ShopProt.showArticleFull> getGetArticleMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.Id, de.home.vs.grpc.stubs.ShopProt.showArticleFull> getGetArticleMethod;
    if ((getGetArticleMethod = ArticleListServiceGrpc.getGetArticleMethod) == null) {
      synchronized (ArticleListServiceGrpc.class) {
        if ((getGetArticleMethod = ArticleListServiceGrpc.getGetArticleMethod) == null) {
          ArticleListServiceGrpc.getGetArticleMethod = getGetArticleMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.Id, de.home.vs.grpc.stubs.ShopProt.showArticleFull>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ArticleListService", "getArticle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.Id.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.showArticleFull.getDefaultInstance()))
                  .setSchemaDescriptor(new ArticleListServiceMethodDescriptorSupplier("getArticle"))
                  .build();
          }
        }
     }
     return getGetArticleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addArticle,
      de.home.vs.grpc.stubs.ShopProt.showArticleFull> getAddNewArticleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addNewArticle",
      requestType = de.home.vs.grpc.stubs.ShopProt.addArticle.class,
      responseType = de.home.vs.grpc.stubs.ShopProt.showArticleFull.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addArticle,
      de.home.vs.grpc.stubs.ShopProt.showArticleFull> getAddNewArticleMethod() {
    io.grpc.MethodDescriptor<de.home.vs.grpc.stubs.ShopProt.addArticle, de.home.vs.grpc.stubs.ShopProt.showArticleFull> getAddNewArticleMethod;
    if ((getAddNewArticleMethod = ArticleListServiceGrpc.getAddNewArticleMethod) == null) {
      synchronized (ArticleListServiceGrpc.class) {
        if ((getAddNewArticleMethod = ArticleListServiceGrpc.getAddNewArticleMethod) == null) {
          ArticleListServiceGrpc.getAddNewArticleMethod = getAddNewArticleMethod = 
              io.grpc.MethodDescriptor.<de.home.vs.grpc.stubs.ShopProt.addArticle, de.home.vs.grpc.stubs.ShopProt.showArticleFull>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ArticleListService", "addNewArticle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.addArticle.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  de.home.vs.grpc.stubs.ShopProt.showArticleFull.getDefaultInstance()))
                  .setSchemaDescriptor(new ArticleListServiceMethodDescriptorSupplier("addNewArticle"))
                  .build();
          }
        }
     }
     return getAddNewArticleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ArticleListServiceStub newStub(io.grpc.Channel channel) {
    return new ArticleListServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ArticleListServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ArticleListServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ArticleListServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ArticleListServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class ArticleListServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getAllArticles(de.home.vs.grpc.stubs.ShopProt.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllArticles> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllArticlesMethod(), responseObserver);
    }

    /**
     */
    public void getArticle(de.home.vs.grpc.stubs.ShopProt.Id request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull> responseObserver) {
      asyncUnimplementedUnaryCall(getGetArticleMethod(), responseObserver);
    }

    /**
     */
    public void addNewArticle(de.home.vs.grpc.stubs.ShopProt.addArticle request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull> responseObserver) {
      asyncUnimplementedUnaryCall(getAddNewArticleMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetAllArticlesMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.Empty,
                de.home.vs.grpc.stubs.ShopProt.showAllArticles>(
                  this, METHODID_GET_ALL_ARTICLES)))
          .addMethod(
            getGetArticleMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.Id,
                de.home.vs.grpc.stubs.ShopProt.showArticleFull>(
                  this, METHODID_GET_ARTICLE)))
          .addMethod(
            getAddNewArticleMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                de.home.vs.grpc.stubs.ShopProt.addArticle,
                de.home.vs.grpc.stubs.ShopProt.showArticleFull>(
                  this, METHODID_ADD_NEW_ARTICLE)))
          .build();
    }
  }

  /**
   */
  public static final class ArticleListServiceStub extends io.grpc.stub.AbstractStub<ArticleListServiceStub> {
    private ArticleListServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ArticleListServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ArticleListServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ArticleListServiceStub(channel, callOptions);
    }

    /**
     */
    public void getAllArticles(de.home.vs.grpc.stubs.ShopProt.Empty request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllArticles> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllArticlesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getArticle(de.home.vs.grpc.stubs.ShopProt.Id request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetArticleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addNewArticle(de.home.vs.grpc.stubs.ShopProt.addArticle request,
        io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddNewArticleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ArticleListServiceBlockingStub extends io.grpc.stub.AbstractStub<ArticleListServiceBlockingStub> {
    private ArticleListServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ArticleListServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ArticleListServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ArticleListServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.showAllArticles getAllArticles(de.home.vs.grpc.stubs.ShopProt.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllArticlesMethod(), getCallOptions(), request);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.showArticleFull getArticle(de.home.vs.grpc.stubs.ShopProt.Id request) {
      return blockingUnaryCall(
          getChannel(), getGetArticleMethod(), getCallOptions(), request);
    }

    /**
     */
    public de.home.vs.grpc.stubs.ShopProt.showArticleFull addNewArticle(de.home.vs.grpc.stubs.ShopProt.addArticle request) {
      return blockingUnaryCall(
          getChannel(), getAddNewArticleMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ArticleListServiceFutureStub extends io.grpc.stub.AbstractStub<ArticleListServiceFutureStub> {
    private ArticleListServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ArticleListServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ArticleListServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ArticleListServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.showAllArticles> getAllArticles(
        de.home.vs.grpc.stubs.ShopProt.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllArticlesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.showArticleFull> getArticle(
        de.home.vs.grpc.stubs.ShopProt.Id request) {
      return futureUnaryCall(
          getChannel().newCall(getGetArticleMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<de.home.vs.grpc.stubs.ShopProt.showArticleFull> addNewArticle(
        de.home.vs.grpc.stubs.ShopProt.addArticle request) {
      return futureUnaryCall(
          getChannel().newCall(getAddNewArticleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ALL_ARTICLES = 0;
  private static final int METHODID_GET_ARTICLE = 1;
  private static final int METHODID_ADD_NEW_ARTICLE = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ArticleListServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ArticleListServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_ALL_ARTICLES:
          serviceImpl.getAllArticles((de.home.vs.grpc.stubs.ShopProt.Empty) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showAllArticles>) responseObserver);
          break;
        case METHODID_GET_ARTICLE:
          serviceImpl.getArticle((de.home.vs.grpc.stubs.ShopProt.Id) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull>) responseObserver);
          break;
        case METHODID_ADD_NEW_ARTICLE:
          serviceImpl.addNewArticle((de.home.vs.grpc.stubs.ShopProt.addArticle) request,
              (io.grpc.stub.StreamObserver<de.home.vs.grpc.stubs.ShopProt.showArticleFull>) responseObserver);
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

  private static abstract class ArticleListServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ArticleListServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return de.home.vs.grpc.stubs.ShopProt.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ArticleListService");
    }
  }

  private static final class ArticleListServiceFileDescriptorSupplier
      extends ArticleListServiceBaseDescriptorSupplier {
    ArticleListServiceFileDescriptorSupplier() {}
  }

  private static final class ArticleListServiceMethodDescriptorSupplier
      extends ArticleListServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ArticleListServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ArticleListServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ArticleListServiceFileDescriptorSupplier())
              .addMethod(getGetAllArticlesMethod())
              .addMethod(getGetArticleMethod())
              .addMethod(getAddNewArticleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
