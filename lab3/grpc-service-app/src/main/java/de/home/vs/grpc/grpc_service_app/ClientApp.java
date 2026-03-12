package de.home.vs.grpc.grpc_service_app;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import de.home.vs.grpc.stubs.ShopServiceGrpc;
import de.home.vs.grpc.stubs.Shop.Empty;
import de.home.vs.grpc.stubs.Shop.ItemRequest;
import de.home.vs.grpc.stubs.Shop.ItemResponse;
import de.home.vs.grpc.stubs.Shop.ItemsResponse;
import de.home.vs.grpc.stubs.ShopServiceGrpc.ShopServiceBlockingStub;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class ClientApp {

	public static void main(String[] args) {
		System.out.println("Running gRPC Shop client");

		ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 8080).usePlaintext().build();

		ShopServiceBlockingStub itemServiceStub = ShopServiceGrpc.newBlockingStub(channel);
		Scanner scanner = null;
		try {
			scanner = new Scanner(System.in);
			boolean finish = false;
			while (!finish) {
				System.out.println("\r\nEnter operation code (1: ask for specific item; 2: fetch all items; 3: exit)");
				Integer opr = scanner.nextInt();
				switch (opr) {
				case 1:
					System.out.println("Enter item id:");
					String itemId = scanner.next();
					ItemRequest itemRequest = ItemRequest.newBuilder().setItemId(itemId).build();
					ItemResponse itemResponse = itemServiceStub.getItem(itemRequest);

					System.out.println("Response: " + itemResponse); //!!!
					break;
				case 2:
					Empty itemsRequest = Empty.newBuilder().build();
					ItemsResponse itemsResponse = itemServiceStub.getAllItems(itemsRequest);
					for (int i=0; i<itemsResponse.getItemsCount(); i++) {
						System.out.println("==================================");
						System.out.println("Item-ID: " + itemsResponse.getItems(i).getItemId());
						System.out.println("Item-Name: " + itemsResponse.getItems(i).getItemName());
						System.out.println("Item-Description: " + itemsResponse.getItems(i).getItemDescription());
					}
					//System.out.println("Response: " + itemsResponse); //!!!
					break;
				default:
					finish = true;
					break;
				}
			}
		} finally {
			if (scanner != null)
				scanner.close();
		}
		
		try {
			channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
