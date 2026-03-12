package de.home.vs.model;

import com.sun.xml.internal.bind.v2.schemagen.xmlschema.Particle;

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

	public void setOrder(Article[] newOrder, int[] n)
	{
		Order order = new Order();

			order.addArticle(newOrder, n);
			orderList.add(order);


	}

	public List<Order> getorder(){
		return orderList;
	}

}
