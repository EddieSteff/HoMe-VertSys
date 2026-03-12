package de.home.vs.model;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonObjectBuilder;
import java.util.List;

public class Article {
    private int id;
    private String descript;
    private int price;
    private String name;
    private String link;

    public Article(int id, String descript, int price, String name) {
        this.id = id;
        this.descript = descript;
        this.price = price;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescript() {
        return descript;
    }

    public void setDescript(String descript) {
        this.descript = descript;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLink(String link){this.link = link;}

    public String getLink(){return link;}



    public static Article findId(int id){
        List<Article> article = DataSource.getInstance().getArticle();
        for(int i=0; i< article.size(); i++){
            if(article.get(i).getId()==id) return article.get(i);
        }
        return null;
    }

    public JsonObject buildMinJson(){
        setLink("/rest/articles/"+getId());
        return Json.createObjectBuilder()
                .add("Name", getName())
                .add("ID", getId())
                .add("Link", getLink())
                .build();

    }

    public JsonObject buildJsonID() {
        setLink("/rest/articles/"+getId());
        return Json.createObjectBuilder()
                .add("Name", getName())
                .add("ID", getId())
                .add("Link", getLink())
                .add("Description", getDescript())
                .add("Price", getPrice())
                .build();
    }
}
