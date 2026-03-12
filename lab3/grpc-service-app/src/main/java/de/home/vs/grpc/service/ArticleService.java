package de.home.vs.grpc.service;

import de.home.vs.grpc.model.Article;
import de.home.vs.grpc.model.DataSource;
import de.home.vs.grpc.stubs.ArticleListServiceGrpc;
import de.home.vs.grpc.stubs.ShopProt;
import io.grpc.stub.StreamObserver;

import java.util.ArrayList;
import java.util.List;

public class ArticleService extends ArticleListServiceGrpc.ArticleListServiceImplBase {
    @Override
    public void getAllArticles(ShopProt.Empty request, StreamObserver<ShopProt.showAllArticles> observer){
        List<Article> articles = DataSource.getInstance().getArticle();
        List<ShopProt.showShortArticle> collect = new ArrayList<>();
        for (Article article : articles) {
            ShopProt.showShortArticle showShortArticle = ArticleToResponse(article);
            collect.add(showShortArticle);
        }
        ShopProt.showAllArticles ArticleResponse = ShopProt.showAllArticles.newBuilder()
                .addAllItems(collect)
                .build();
        observer.onNext(ArticleResponse);
        observer.onCompleted();
    }


    @Override
    public void getArticle(ShopProt.Id id, StreamObserver<ShopProt.showArticleFull> responseObserver){
        Article articleToFind = DataSource.getInstance().findArticleById(id.getId());
        if(articleToFind!=null){
            responseObserver.onNext(FullArticleToResponse(DataSource.getInstance().findArticleById(id.getId())));
            responseObserver.onCompleted();
        }
    }



    private ShopProt.showShortArticle ArticleToResponse(Article article){
        ShopProt.showShortArticle shortArt = ShopProt.showShortArticle.newBuilder()
                .setId(article.getId())
                .setName(article.getName()).build();
        return  shortArt;
    }


    private ShopProt.showArticleFull FullArticleToResponse(Article article){
        ShopProt.showArticleFull fullArt = ShopProt.showArticleFull.newBuilder()
                .setId(article.getId())
                .setName(article.getName())
                .setDescription(article.getDescript())
                .setPrice(article.getPrice())
                .build();

        return fullArt;
    }


    @Override
    public void addNewArticle(ShopProt.addArticle request, StreamObserver<ShopProt.showArticleFull> responseObserver) {
        Article newArt;
        String name = request.getName();
        int id = DataSource.getInstance().articleSieOf()+1;
        String desc = request.getDescription();
        int price = request.getPrice();

        newArt = new Article(id, desc, price, name);
        DataSource.getInstance().setArticle(newArt);

        responseObserver.onNext(FullArticleToResponse(newArt));
        responseObserver.onCompleted();
    }
}
