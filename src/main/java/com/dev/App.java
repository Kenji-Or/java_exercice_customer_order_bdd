package com.dev;

import java.sql.SQLException;

import java.util.Date;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        App app = new App();
        Scanner scanner = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== MENU CUSTOMER ===");
            System.out.println("1. Ajouter un client");
            System.out.println("2. Ajouter une commande");
            System.out.println("3. Afficher les commandes");
            System.out.println("4. Afficher la commande dont le total est le plus élevé");
            System.out.println("5. Afficher les 3 clients qui ont effectué les commandes les plus chères");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choix) {
                    case 1:
                        System.out.print("Nom : ");
                        String nom = scanner.nextLine();
                        System.out.print("Email : ");
                        String email = scanner.nextLine();
                        app.addCustomer(new Customer(0, nom, email));
                        System.out.println("Client ajouté avec succès.");
                        break;

                    case 2:
                        System.out.print("Liste des clients disponibles : \n");
                        app.getAllCustomers();
                        System.out.print("Veullez choisir un id client pour cette commande : ");
                        int customerId = scanner.nextInt();
                        System.out.print("Montant total de la commande : ");
                        float totalAmount = scanner.nextFloat();
                        scanner.nextLine();
                        app.addOrder(new Order(0, customerId, new Date(), totalAmount));
                        System.out.println("Commande ajoutée avec succès.");
                        break;

                    case 3:
                        System.out.println("Liste des commandes :");
                        app.getAllOrders();
                        break;

                    case 4:
                        System.out.println("La commande dont le total est le plus élevé :");
                        app.getOrdersAmount();
                        break;

                     case 5:
                        System.out.println("Les 3 clients qui ont effectué les commandes les plus chères :");
                        app.getCustomersBuyMoreOrders();
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        }

        scanner.close();
    }

    public void getAllCustomers() throws ClassNotFoundException, SQLException
    {
        CustomerDAO customerDAO = new CustomerDAOImpl();
        for(Customer customer : customerDAO.getAllCustomers())
        {
            System.out.println(customer.toString());
        }
    }

    public void addCustomer(Customer customer) throws ClassNotFoundException, SQLException
    {
        CustomerDAO customerDAO = new CustomerDAOImpl();
        customerDAO.addCustomer(customer);
    }

    public boolean updateCustomer(int id, Customer customer) throws ClassNotFoundException, SQLException
    {
        CustomerDAO customerDAO = new CustomerDAOImpl();
        return customerDAO.updateCustomer(id, customer);
    }

    public void deleteCustomer(int id) throws ClassNotFoundException, SQLException
    {
        CustomerDAO customerDAO = new CustomerDAOImpl();
        customerDAO.deleteCustomer(id);
    }

    public void addOrder(Order order) throws ClassNotFoundException, SQLException
    {
        OrderDAO orderDAO = new OrderDAOImpl();
        orderDAO.addOrder(order);
    }

    public void getAllOrders() throws ClassNotFoundException, SQLException
    {
        OrderDAO orderDAO = new OrderDAOImpl();
        for(Order order : orderDAO.getAllOrders())
        {
            System.out.println(order.toString());
        }
    }

    public void getOrdersAmount() throws ClassNotFoundException, SQLException
    {
        OrderDAO orderDAO = new OrderDAOImpl();
        System.out.println(orderDAO.getOrdersAmount().toString());
    }

     public void getCustomersBuyMoreOrders() throws ClassNotFoundException, SQLException
    {
        OrderDAO orderDAO = new OrderDAOImpl();
        for(Customer customer : orderDAO.getCustomersBuyMoreOrders())
        {
            System.out.println(customer.toString());
        }
     }
}
