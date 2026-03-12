package de.home.vs.grpc.model;

import java.util.HashMap;
import java.util.Map;

public class Order{
    private Map<Article, Integer> article = new HashMap<Article, Integer>();
    int id;

//    public void addArticle(Article[] article, int[] n){
//        //Article newOrder = article;
//
//        //newOrder.setLink("/rest/orders/"+newOrder.getId());
//        for(int i=0; i<article.length; i++){
//            if(article[i]!=null&&n[i]!=0) {
//                if (this.article.containsKey(article[i]))
//                    this.article.put(article[i], this.article.get(article[i]) + n[i]);
//                else this.article.put(article[i], n[i]);
//            }
//        }
//
//    }

    public void addArticle(Article article, int n) {

            if (article != null && n != 0) {
                if (this.article.containsKey(article))
                    this.article.put(article, this.article.get(article) + n);
                else this.article.put(article, n);
            }

    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public Map<Article, Integer> getArticle() {
        return article;
    }
}
