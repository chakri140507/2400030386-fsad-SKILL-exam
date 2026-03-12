package com.klu.fsad.exam;

import java.sql.*;
import java.util.Date;

public class ClientDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/fsadexam";
    private static final String USER = "root";      
    private static final String PASSWORD = "root";  

    public static void insertVehicle(Vehicle vehicle) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "INSERT INTO vehicle (name, description, date, status) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, vehicle.getName());
        ps.setString(2, vehicle.getDescription());

        java.sql.Date sqlDate = new java.sql.Date(vehicle.getDate().getTime());
        ps.setDate(3, sqlDate);

        ps.setString(4, vehicle.getStatus());

        int rows = ps.executeUpdate();
        System.out.println(rows + " record(s) inserted.");
        con.close();
    }

    
    public static void updateVehicleStatus(int id, String newStatus) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "UPDATE vehicle SET status=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newStatus);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " record(s) updated.");
        con.close();
    }

    
    public static void updateVehicleName(int id, String newName) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "UPDATE vehicle SET name=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newName);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " record(s) updated.");
        con.close();
    }

    
    public static void displayAllVehicles() throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "SELECT * FROM vehicle";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("---- Vehicle Records ----");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println("Date: " + rs.getDate("date"));
            System.out.println("Status: " + rs.getString("status"));
            System.out.println("-------------------------");
        }
        con.close();
    }

    
    public static void main(String[] args) {
        try {
            System.out.println("Running Vehicle Demo...");

            
            Vehicle v = new Vehicle("Bike", "Sports Bike", new Date(), "Available");
            insertVehicle(v);

            
            updateVehicleStatus(1, "Sold");

            
            updateVehicleName(1, "Luxury Bike");

            
            displayAllVehicles();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}