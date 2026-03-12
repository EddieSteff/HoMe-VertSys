package de.home.vs.resource;

import de.home.vs.model.Article;
import de.home.vs.model.DataSource;

import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonArrayBuilder;
import javax.json.JsonObject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;


@Path("/articles")
public class ArticleService {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public JsonArray showArt(){


        List<Article> articleList = DataSource.getInstance().getArticle();

        JsonArrayBuilder arr = Json.createArrayBuilder();

        for(int i=0; i< articleList.size(); i++){
            arr.add(articleList.get(i).buildMinJson());
        }

        return arr.build();
    }

    public static Article findId(int id){
        List<Article> articleList = DataSource.getInstance().getArticle();
        for(int i=0; i< articleList.size(); i++){
            if(articleList.get(i).getId()==id) return articleList.get(i);
        }
        return null;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String findById(@PathParam("id") int id){
        Article find = findId(id);
        if(find!=null)return find.buildJsonID().toString();
        else return "article not found";
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response create_new(JsonObject obj){
        Article newArticle = new Article(obj.getInt("ID"),
                obj.getString("Description"),
                obj.getInt("Price"),
                obj.getString("Name"));
        DataSource.getInstance().setArticle(newArticle);
        return Response.status(200).build();
    }
}