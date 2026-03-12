package de.home.vs.resource;

import de.home.vs.model.Article;
import de.home.vs.model.DataSource;
import de.home.vs.model.Order;
import org.eclipse.jetty.util.ArrayUtil;

import javax.json.Json;
import javax.json.JsonArray;
import javax.json.JsonArrayBuilder;
import javax.json.JsonObject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/orders")
public class OrderService {

    public Article findArtId(JsonObject id){
        int findId = id.getInt("ID");
        List<Article> articleList = DataSource.getInstance().getArticle();
        for(int i=0; i< articleList.size(); i++){
            if(articleList.get(i).getId()==findId) return articleList.get(i);
        }

        return null;
    }

//    public Article findByName(JsonObject obj){
//        String name = obj.getString("Name");
//        List<Article> articleList = DataSource.getInstance().getArticle();
//        for(int i=0; i<articleList.size(); i++){
//            if(articleList.get(i).getName().equals(name)) return articleList.get(i);
//        }
//        return null;
//    }

    public int articleVal(JsonObject id){
        int value;
        return value = id.getInt("Value");
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces (MediaType.TEXT_PLAIN)
    public String addOrder(JsonArray obj){
        //вернуть массив стрингов с оповещением, шо прошло гут, а шо не очень (ид/название товара + статус)
        int sizeOf = obj.size();
        String Status = "";
        Article[] newOrder = new Article[sizeOf];
        int artVal[] = new int[sizeOf];

        for(int i=0; i< newOrder.length; i++){
            newOrder[i] = findArtId((JsonObject) obj.get(i));
        }

        for(int i =0; i< sizeOf; i++) {

            if (newOrder[i] != null) {



                artVal[i] = articleVal((JsonObject) obj.get(i));
                if(artVal[i]!=0) {
                    if (artVal[i] == 1) Status += "Article added(ID: "+ newOrder[i].getId()+")\n";
                    else Status += "Articles added(ID: "+ newOrder[i].getId()+")\n";

                }
                else Status += "Problems occurred with ID" + newOrder[i].getId()+ "(At least one item must be specified)\n";

            }

            else Status += "Problems occurred with ID" + ((JsonObject) obj.get(i)).getInt("ID") + "Article not found\n";




        }
        DataSource.getInstance().setOrder(newOrder, artVal);

        return Status;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public JsonArray showOrders(){
        List<Order> orders = DataSource.getInstance().getorder();
        JsonArrayBuilder arr = Json.createArrayBuilder();
        for(int i=0; i< orders.size(); i++){
            arr.add(orders.get(i).createMinJson());
        }
        return arr.build();
    }

    public Order findByIdOrder(String id){
        List<Order> orders = DataSource.getInstance().getorder();
        for(int i=0; i<orders.size(); i++){
            if(orders.get(i).getId().equals(id)) return orders.get(i);
        }
        return null;
    }
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String findById(@PathParam("id") String id){

        Order find = findByIdOrder(id);
        if(find!=null)return find.createJson().toString();
        else return "order not found";
    }
}
