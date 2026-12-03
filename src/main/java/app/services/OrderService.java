package app.services;

import app.entities.Order;
import app.entities.OrderLine;
import app.exceptions.DatabaseException;
import app.persistence.ConnectionPool;
import app.persistence.OrderMapper;

import java.util.List;
import java.util.UUID;

public class OrderService {
    OrderMapper orderMapper;
    private ConnectionPool connectionPool;


    public OrderService(OrderMapper orderMapper, ConnectionPool connectionPool) {
        this.orderMapper = orderMapper;
        this.connectionPool = connectionPool;
    }

    public void createOrder(Order order, List<OrderLine> lines) throws DatabaseException {
        UUID orderid = orderMapper.createOrder(order);
        orderMapper.createOrderLines(orderid, lines);
    }
    public void getAllOrder() throws DatabaseException {
        orderMapper.getAllOrders();
    }
    public void updateRequestStatus(UUID orderid, String status) throws DatabaseException {
        orderMapper.updateRequestStatus(orderid,status);
    }

}
