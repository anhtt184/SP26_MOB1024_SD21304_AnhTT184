package Repositories;

import Entities.Product;

import java.sql.*;
import java.util.ArrayList;

public class ProductRepo {
    public static ArrayList<Product> getAll() {
        Connection cnn = JDBC.getSqlserverConnection();
            try {
            PreparedStatement ps = cnn.prepareStatement("SELECT * FROM Product");
            ResultSet rs = ps.executeQuery();

            ArrayList<Product> stdList = new ArrayList<>();

            while (rs.next()) {
                stdList.add(new Product(
                        rs.getInt("ID"),
                        rs.getString("NAME"),
                        rs.getInt("PRICE"),
                        rs.getInt("QUANTITY")
                ));
            }

            return stdList;

        } catch (SQLException e) {
            System.out.println("Get all Product error: ");
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static void insert(Product prd) {
        Connection cnn = JDBC.getSqlserverConnection();
        String sqlCmd = "INSERT INTO Product (NAME, PRICE, QUANTITY) " +
                "VALUES (?, ?, ?)";
//        String sqlCmd = "{call sp_create_invoice(?,?,?,?,?,?) }";

        try {
            PreparedStatement ps = cnn.prepareStatement(sqlCmd);
//            CallableStatement ps = cnn.prepareCall(sqlCmd);
            ps.setString(1, prd.getName());
            ps.setInt(2, prd.getPrice());
            ps.setInt(3, prd.getQuantity());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Insert Product error: ");
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
