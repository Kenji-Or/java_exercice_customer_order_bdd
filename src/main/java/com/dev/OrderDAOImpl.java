package com.dev;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;

public class OrderDAOImpl implements OrderDAO {
    @Override
    public boolean addOrder(Order order) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "INSERT INTO orders (customer_id, order_date, total_amount) VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, order.getCustomerId());
        preparedStatement.setDate(2, new Date(order.getOrderDate().getTime()));
        preparedStatement.setDouble(3, order.getTotalAmount());
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public boolean updateOrder(int id, Order order) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "UPDATE orders SET customer_id = ?, total_amount = ? WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, order.getCustomerId());
        preparedStatement.setDouble(2, order.getTotalAmount());
        preparedStatement.setInt(3, id);
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteOrder(int id) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "DELETE FROM orders WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public ArrayList<Order> getAllOrders() throws ClassNotFoundException, java.sql.SQLException {
        ArrayList<Order> orders = new ArrayList<>();
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM orders ORDER BY total_amount DESC");
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            int customerId = resultSet.getInt("customer_id");
            Date orderDate = resultSet.getDate("order_date");
            float totalAmount = resultSet.getFloat("total_amount");
            orders.add(new Order(id, customerId, orderDate, totalAmount));
        }
        preparedStatement.close();
        connection.close();
        return orders;
    }


    // Cette méthode récupère la commande la plus chère.
    @Override
    public Order getOrdersAmount() throws ClassNotFoundException, java.sql.SQLException {
        Order order = null;
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM orders ORDER BY total_amount DESC LIMIT 1");
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            int customerId = resultSet.getInt("customer_id");
            Date orderDate = resultSet.getDate("order_date");
            float totalAmount = resultSet.getFloat("total_amount");
            order = new Order(id, customerId, orderDate, totalAmount);
        }
        preparedStatement.close();
        connection.close();
        return order;
    }


    // Cette méthode récupère les 3 clients qui ont effectué les commandes les plus chères.
    @Override
    public ArrayList<Customer> getCustomersBuyMoreOrders() throws ClassNotFoundException, java.sql.SQLException {
        ArrayList<Customer> customers = new ArrayList<>();
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(
                "SELECT c.id, c.name, c.email " +
                "FROM customers c " +
                "JOIN orders o ON c.id = o.customer_id " +
                "GROUP BY c.id, c.name, c.email " +
                "ORDER BY SUM(o.total_amount) DESC " +
                "LIMIT 3"
        );
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            String email = resultSet.getString("email");
            customers.add(new Customer(id, name, email));
        }
        preparedStatement.close();
        connection.close();
        return customers;
    }
}
