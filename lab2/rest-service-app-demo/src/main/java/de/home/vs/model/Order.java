package de.home.vs.model;

import javax.json.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Order{
    private Map<Article, Integer> article = new HashMap<Article, Integer>();
    String id = UUID.randomUUID().toString();
    String link;

    public void addArticle(Article[] article, int[] n){
        //Article newOrder = article;

        //newOrder.setLink("/rest/orders/"+newOrder.getId());
        for(int i=0; i<article.length; i++){
            if(article[i]!=null&&n[i]!=0) {
                if (this.article.containsKey(article[i]))
                    this.article.put(article[i], this.article.get(article[i]) + n[i]);
                else this.article.put(article[i], n[i]);
            }
        }

    }


    public String getId(){
        return id;
    }


    public JsonObject createMinJson(){
        JsonObjectBuilder jsonArray = Json.createObjectBuilder();
        int i=1;
        link = "/rest/orders/" + getId();
        jsonArray.add("ID", getId())
                .add("Link", link);
        for (Article articles : article.keySet()) {

            String KeyName= "Article"+i;
            String KeyVal = "Value" +i;
            jsonArray.add(KeyName, articles.buildMinJson())
                    .add(KeyVal, this.article.get(articles));

            i++;
        }



        return jsonArray.build();
    }


    public JsonObject createJson() {
        JsonObjectBuilder jsonArray = Json.createObjectBuilder();
        int i=1;
        link = "/rest/orders/" + getId();
        jsonArray.add("ID", getId())
                .add("Link", link);
        for (Article articles : article.keySet()) {

            String KeyName= "Article"+i;
            String KeyVal = "Value" +i;
            jsonArray.add(KeyName, articles.buildJsonID())
                    .add(KeyVal, this.article.get(articles));

            i++;
        }



        return jsonArray.build();
    }
}
