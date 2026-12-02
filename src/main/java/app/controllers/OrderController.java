package app.controllers;

import app.calculators.CarportCalculator;
import app.entities.Material;
import app.entities.Order;
import app.entities.OrderLine;
import app.entities.User;
import app.exceptions.DatabaseException;
import app.persistence.ConnectionPool;
import app.persistence.OrderMapper;
import app.services.MaterialService;
import app.services.OrderService;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

import java.util.List;


public class OrderController {

    private ConnectionPool connectionPool;
    private MaterialService materialService;
    private OrderService orderService;

    public OrderController(ConnectionPool connectionPool){
        this.connectionPool=connectionPool;
        this.materialService = new MaterialService(connectionPool);
        this.orderService = new OrderService(new OrderMapper(connectionPool), connectionPool);

    }

    public void setRoutes(JavalinConfig app){
        app.routes.post("/request", ctx ->  sendRequest(ctx));


    }

    public void sendRequest(Context ctx) throws DatabaseException {
        User user = ctx.sessionAttribute("currentUser");
        if (user != null){
        int carportwidth = Integer.parseInt(ctx.formParam("width"));
        int carportlength = Integer.parseInt(ctx.formParam("length"));

        Order order = new Order (null, user.getUserId(), null,
                carportwidth,carportlength,"request", null,null);

        List<Material> materials = materialService.getAllMaterials();
        List<OrderLine> lines = new CarportCalculator(materials).calcPartsList(carportwidth,carportlength);
        orderService.createOrder(order, lines);
        ctx.redirect("/customer/orders");
        }else {
            ctx.redirect("/login");
        }


    }

}
