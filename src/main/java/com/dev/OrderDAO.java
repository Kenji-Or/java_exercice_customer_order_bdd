package com.dev;

import java.sql.SQLException;
import java.util.ArrayList;

public interface OrderDAO {
    boolean addOrder(Order order) throws ClassNotFoundException, SQLException;
    boolean updateOrder(int id, Order order) throws ClassNotFoundException, SQLException;
    boolean deleteOrder(int id) throws ClassNotFoundException, SQLException;

    ArrayList<Order> getAllOrders() throws ClassNotFoundException, SQLException;
    Order getOrdersAmount() throws ClassNotFoundException, SQLException;
    ArrayList<Customer> getCustomersBuyMoreOrders() throws ClassNotFoundException, SQLException;
}
