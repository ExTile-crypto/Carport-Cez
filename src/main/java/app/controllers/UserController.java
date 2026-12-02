package app.controllers;

import app.entities.User;
import app.exceptions.DatabaseException;
import app.persistence.ConnectionPool;
import app.services.UserService;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;

public class UserController {
    private ConnectionPool connectionPool;
    private UserService userService;

    public UserController(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
        this.userService = new UserService(connectionPool);
    }

    public void setRoutes(JavalinConfig app) {
        app.routes.get("/login", ctx -> showLoginPage(ctx));
        app.routes.post("/login", ctx -> login(ctx));

        app.routes.get("/register", ctx -> showRegisterPage(ctx));
        app.routes.post("/register", ctx -> register(ctx));

        app.routes.get("/", ctx -> showMainPage(ctx));

    }

    private void login(Context ctx) throws DatabaseException {
        String email = ctx.formParam("email");
        String password = ctx.formParam("password");
        try {
            User user = userService.login(email,password);
            ctx.sessionAttribute("currentUser", user);
            ctx.redirect("/");
        } catch (DatabaseException e){

            ctx.render("login");
        }
    }

    private void showLoginPage(Context ctx) {
        ctx.render("login");
    }

    private void showRegisterPage(Context ctx) {
        ctx.render("register");
    }

    private void register(Context ctx) {
        String email = ctx.formParam("email");
        String password = ctx.formParam("password");
        String password2 = ctx.formParam("password2");
        String name = ctx.formParam("name");

        if (password == null || !password.equals(password2)){
            ctx.render("register");
            return;
        }
        try {
            userService.register(email,password,name);
            ctx.redirect("/login");
        } catch (DatabaseException e) {
            throw new RuntimeException(e);
        }
    }
    private void showMainPage(Context ctx){
        ctx.render("/index");

    }

}
