package de.home.vs.grpc.service;


import de.home.vs.grpc.stubs.Shop.Empty;
import de.home.vs.grpc.stubs.Shop.ItemRequest;
import de.home.vs.grpc.stubs.Shop.ItemResponse;
import de.home.vs.grpc.stubs.Shop.ItemsResponse;
import de.home.vs.grpc.stubs.ShopServiceGrpc.ShopServiceImplBase;
import io.grpc.stub.StreamObserver;

public class ShopService extends ShopServiceImplBase {

	@Override
	public void getItem(ItemRequest request, StreamObserver<ItemResponse> responseObserver) {
		String itemId = request.getItemId();
		System.out.println("received request for item: " + itemId);
		try{
			ItemResponse.Builder itemBuilder = ItemResponse.newBuilder();
			ItemResponse itemResponse = itemBuilder.setItemId("I-003")
					                               .setItemName("Taschenlampe")
					                               .setItemDescription("Tolle Outddor-Taschenlampe")
					                               .build();
			responseObserver.onNext(itemResponse);
			responseObserver.onCompleted();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void getAllItems(Empty request, StreamObserver<ItemsResponse> responseObserver) {
		System.out.println("received request for all items");
		try{
			ItemsResponse.Builder itemsBuilder = ItemsResponse.newBuilder();
			ItemResponse.Builder itemBuilder= ItemResponse.newBuilder();
			ItemResponse itemResponse = null;
			
			/* add multiple item entries to itemsBuilder */
			for(int i=0; i<5; i++ ) {
				itemResponse = itemBuilder.setItemId("I-00" + i)
						                  .setItemName("Taschenlampe Variante " + i)
						                  .setItemDescription("Tolle Outddor-Taschenlampe")
						                  .build();
				
				itemsBuilder.addItems(itemResponse);
			}
			ItemsResponse itemsResponse = itemsBuilder.build();

			responseObserver.onNext(itemsResponse);
			responseObserver.onCompleted();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}


}
