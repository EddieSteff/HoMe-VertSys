package webapp;

import de.home.vs.grpc.model.Order;
import de.home.vs.grpc.service.ArticleService;
import de.home.vs.grpc.stubs.ArticleListServiceGrpc;
import de.home.vs.grpc.stubs.OrderServiceGrpc;
import de.home.vs.grpc.stubs.Shop;
import de.home.vs.grpc.stubs.ShopProt;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TClient {
    public static void main(String[] args){
        System.out.println("Running gRPC Shop client");

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 8080).usePlaintext().build();
        ArticleListServiceGrpc.ArticleListServiceBlockingStub articleServiceStub = ArticleListServiceGrpc.newBlockingStub(channel);
        OrderServiceGrpc.OrderServiceBlockingStub orderServiceStub = OrderServiceGrpc.newBlockingStub(channel);
        Scanner scn = new Scanner(System.in);
        int key;
        System.out.print("Select an option:\n 1. Show all articles\n2. Find article by ID\n3. Add new article\n4. View orders\n5. Find order by ID\n6. Add new order\n7. Exit\nInput: ");

        while(true) {
            key=scn.nextInt();
            switch (key) {
                case 1:
                    getAllArticles(articleServiceStub);
                    break;
                case 2:
                    findArticleById(articleServiceStub, scn);
                    break;
                case 3:
                    addNewArticle(articleServiceStub, scn);
                    break;
                case 4:
                    getAllOrders(orderServiceStub);
                    break;
                case 5:
                    findOrderById(orderServiceStub, scn);
                    break;
                case 6:
                    addNewOrder(orderServiceStub, articleServiceStub, scn);
                    break;
                case 7:
                    System.exit(0);
            }
        }

    }


    private static void getAllArticles(ArticleListServiceGrpc.ArticleListServiceBlockingStub articleServ){
        ShopProt.showAllArticles articles = articleServ.getAllArticles(ShopProt.Empty.getDefaultInstance());
        List<ShopProt.showShortArticle> articleList  = articles.getItemsList();
        System.out.println("Articles:");
        for(int i=0; i<articleList.size(); i++){
            System.out.printf("===Article %d===\n", i+1);
            System.out.println("ID: "+articleList.get(i).getId() + "\nName: " + articleList.get(i).getName());
        }
    }

    private static void findArticleById(ArticleListServiceGrpc.ArticleListServiceBlockingStub articleServ, Scanner scn){
        ShopProt.showArticleFull articleToFind;
        System.out.print("Input id to find: ");
        int id = scn.nextInt();

        articleToFind = articleServ.getArticle(ShopProt.Id.newBuilder().setId(id).build());

        System.out.println("Article found: \n");
        System.out.println("Name: " + articleToFind.getName() + "\nDescription: " + articleToFind.getDescription() + "\nPrice: " + articleToFind.getPrice() + "\nID: " + articleToFind.getId());
    }

    private static void addNewArticle(ArticleListServiceGrpc.ArticleListServiceBlockingStub articleServ, Scanner scn){
        System.out.print("Enter name: ");
        String name = scn.nextLine();
        System.out.print("\nEnter description: ");
        String description = scn.nextLine();
        System.out.print("\nEnter price: ");
        String priceStr = scn.nextLine();

        int price = Integer.parseInt(priceStr);

        ShopProt.addArticle addNew = ShopProt.addArticle.newBuilder()
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .build();

        ShopProt.showArticleFull response = articleServ.addNewArticle(addNew);

        System.out.println("\nArticle was successfully created");
    }

    private static void getAllOrders(OrderServiceGrpc.OrderServiceBlockingStub orderServ){
        ShopProt.showAllShortOrders orders = orderServ.getOrders(ShopProt.Empty.getDefaultInstance());
        List<ShopProt.showShortOrder> orderList = orders.getAllOrdersList();
        System.out.println("Orders: ");
        for(int i=0; i<orderList.size(); i++){
            System.out.printf("===== Order  %d =====\n", i+1);
            System.out.println("ID: " + orderList.get(i).getId());
        }
    }

    private static void findOrderById(OrderServiceGrpc.OrderServiceBlockingStub orderServ, Scanner scn){
        ShopProt.showOrderResponse orderToFind;
        List<ShopProt.showOrderedArticle> articleList;
        System.out.print("Input id to find: ");
        int id = scn.nextInt();

        orderToFind = orderServ.getSingleOrder(ShopProt.Id.newBuilder().setId(id).build());
        articleList = orderToFind.getArticlesList();

        for(int i=0;i<articleList.size(); i++){
            System.out.printf("===== Article %d: \n=====", i+1);
            System.out.println("ID: " + articleList.get(i).getId() + "Value: " + articleList.get(i).getVal());
        }

    }

    private static void addNewOrder(OrderServiceGrpc.OrderServiceBlockingStub orderServ, ArticleListServiceGrpc.ArticleListServiceBlockingStub articleServ, Scanner scn){
        List<ShopProt.newOrder> orderedArticles = new ArrayList<>();
        int id, val, inp;
        System.out.print("Enter number of input: ");
        inp = scn.nextInt();


        for(int i=0; i<inp; i++){
            System.out.print("Enter id of product: ");
            id = scn.nextInt();

            System.out.printf("\nEnter quantity of ID%d: ", id);
            val = scn.nextInt();

            orderedArticles.add(ShopProt.newOrder.newBuilder()
                    .setId(id)
                    .setVal(val)
                    .build());
        }

        ShopProt.addNewOrder addNewOrder = ShopProt.addNewOrder.newBuilder()
                .addAllAddOrder(orderedArticles)
                .build();

        ShopProt.addNewOrderResponse response = orderServ.addOrder(addNewOrder);
        System.out.println("Order created");
    }



}
