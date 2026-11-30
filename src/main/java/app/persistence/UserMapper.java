package app.persistence;

import app.entities.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserMapper {
    ConnectionPool connectionPool;

    public UserMapper(ConnectionPool connectionPool){
        this.connectionPool=connectionPool;

    }

    public User login(String email, String password){
        User user =


    }

    public User getUserByEmail(String email){
        String query = "SELECT user_id, email, password,   FROM users WHERE email = ?";

        try (Connection connection = connectionPool.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);

            try (ResultSet resultSet = ps.executeQuery()){
                if (!resultSet.next()){
                    return null;
                }
                String user_id = resultSet.getString("user_id");
                String password = resultSet.getString("password")



            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } ;

    }

}
