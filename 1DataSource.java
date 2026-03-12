package de.home.vs.jms.model;

import java.util.ArrayList;
import java.util.List;

public class DataSource {
	private List<Item> items = new ArrayList<Item>();
	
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
		Item item = null;
		for (int i=0; i<5; i++) {
			item = new Item(i, "Product " + i, 20 + (i*4.15));
			this.items.add(item);
		}
	}

	public List<Item> getAllItems() {
		return this.items;
	}
}
