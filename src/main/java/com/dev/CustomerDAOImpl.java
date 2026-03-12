package com.dev;

import java.sql.*;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {
    @Override
    public boolean addCustomer(Customer customer) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "INSERT INTO customers (name, email) VALUES (?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, customer.getName());
        preparedStatement.setString(2, customer.getEmail());
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public  boolean updateCustomer(int id, Customer customer) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, customer.getName());
        preparedStatement.setString(2, customer.getEmail());
        preparedStatement.setInt(3, id);
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteCustomer(int id) throws ClassNotFoundException, SQLException {
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        String query = "DELETE FROM customers WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        int rowsAffected = preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
        return rowsAffected > 0;
    }

    @Override
    public ArrayList<Customer> getAllCustomers() throws ClassNotFoundException, SQLException {
        ArrayList<Customer> customers = new ArrayList<>();
        DBConfig dbConfig = new DBConfig();
        Connection connection = dbConfig.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM customers");
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            String email = resultSet.getString("email");
            customers.add(new Customer(id, name, email));
        }
        resultSet.close();
        preparedStatement.close();
        connection.close();
        return customers;
    }
}
