package de.home.vs.grpc.model;



import java.util.ArrayList;
import java.util.List;

public class DataSource {

	List<Article> articleList= new ArrayList<Article>();
	List<Order> orderList = new ArrayList<Order>();
	private static DataSource instance = null;
	
	private DataSource() {
	}
	
	public static DataSource getInstance() {
		if (instance == null) {
			instance = new DataSource();
		}
		return instance;
	}
	
	public void prefillData() {
		articleList.add(new Article(01, "Description", 300, "Art1"));
		articleList.add(new Article(02, "Description", 255, "Art2"));
		articleList.add(new Article(03, "Description", 31, "Art3"));


	}

	public void setArticle(Article newArt){
		articleList.add(newArt);
	}
	public List<Article> getArticle() {
		return articleList;
	}


	public void setOrder(Order order){
		orderList.add(order);
	}
	public List<Order> getorder(){
		return orderList;
	}
	public Article findArticleById(int id){

		for(int i=0; i< articleList.size(); i++){
			if(articleList.get(i).getId()==id) return articleList.get(i);
		}
		return null;
	}

	public Order findOrderById(int id){

		for(int i=0; i< orderList.size(); i++){
			if(orderList.get(i).getId()==id) return orderList.get(i);
		}
		return null;
	}

	public int orderSizeOf(){
		return orderList.size();
	}

	public int articleSieOf(){
		return articleList.size();
	}
}
