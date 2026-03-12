package de.home.vs.grpc.service;

import de.home.vs.grpc.model.Article;
import de.home.vs.grpc.model.Order;
import de.home.vs.grpc.model.DataSource;
import de.home.vs.grpc.stubs.OrderServiceGrpc;
import de.home.vs.grpc.stubs.ShopProt;
import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderService extends OrderServiceGrpc.OrderServiceImplBase {
    @Override
    public void getOrders(ShopProt.Empty request, StreamObserver<ShopProt.showAllShortOrders> responseObserver){
        List<Order> orders = DataSource.getInstance().getorder();
        List<ShopProt.showShortOrder> collect = new ArrayList<>();

        for(Order order :orders){
            ShopProt.showShortOrder showShortOrder = OrderToResponce(order);
            collect.add(showShortOrder);
        }

        ShopProt.showAllShortOrders OrdersResponse = ShopProt.showAllShortOrders.newBuilder()
                .addAllAllOrders(collect)
                .build();
        responseObserver.onNext(OrdersResponse);
        responseObserver.onCompleted();
    }

    private ShopProt.showShortOrder OrderToResponce(Order order){
        ShopProt.showShortOrder shortOrder = ShopProt.showShortOrder.newBuilder()
                .setId(order.getId())
                .build();

        return shortOrder;
    }

    private ShopProt.showOrderResponse showOrderResponse(Order order){
        List<ShopProt.showOrderedArticle> orderArticles = new ArrayList<>();

        for (Map.Entry<Article, Integer> orderedARticle : order.getArticle().entrySet()) {
            Article article = orderedARticle.getKey();
            ShopProt.showOrderedArticle orderArticle = ShopProt.showOrderedArticle.newBuilder()
                    .setName(article.getName())
                    .setId(article.getId())
                    .setVal(orderedARticle.getValue())
                    .build();
            orderArticles.add(orderArticle);
        }
        ShopProt.showOrderResponse response = ShopProt.showOrderResponse.newBuilder()
                .setId(order.getId())
                .addAllArticles(orderArticles).build();
        return  response;
    }

    @Override
    public void addOrder(ShopProt.addNewOrder request, StreamObserver<ShopProt.addNewOrderResponse> responseObserver) {
        addNewOrder(request, responseObserver);
    }

    private void addNewOrder(ShopProt.addNewOrder request, StreamObserver<ShopProt.addNewOrderResponse> responseObserver){
        Order order = new Order();
        List<Article> articleList = DataSource.getInstance().getArticle();


        List<ShopProt.newOrder> addArticle = request.getAddOrderList();
        for(ShopProt.newOrder addArt : addArticle){
            for(int i=0; i< articleList.size(); i++){
                if(articleList.get(i).getId()==addArt.getId()) order.addArticle(articleList.get(i), addArt.getVal());

            }

        }

        order.setId(DataSource.getInstance().orderSizeOf()+1);

DataSource.getInstance().setOrder(order);
        responseObserver.onNext(ShopProt.addNewOrderResponse.newBuilder().setId(order.getId()).build());
        responseObserver.onCompleted();

    }


    @Override
    public void getSingleOrder(ShopProt.Id id, StreamObserver<ShopProt.showOrderResponse> responseObserver){
        Order orderToFind = DataSource.getInstance().findOrderById(id.getId());
        if(orderToFind!=null){
            responseObserver.onNext(showOrderResponse(DataSource.getInstance().findOrderById(id.getId())));
            responseObserver.onCompleted();
        }
    }

}
