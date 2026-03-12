package com.dev;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CustomerDAO {
    ArrayList<Customer> getAllCustomers() throws ClassNotFoundException, SQLException;
    boolean addCustomer(Customer customer) throws ClassNotFoundException, SQLException;

    boolean updateCustomer(int id, Customer customer) throws ClassNotFoundException, SQLException;
    boolean deleteCustomer(int id) throws ClassNotFoundException, SQLException;

}
