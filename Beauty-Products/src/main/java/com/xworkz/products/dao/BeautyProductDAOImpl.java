package com.xworkz.products.dao;

import com.xworkz.products.DBConst;
import com.xworkz.products.dto.BeautyProductDTO;

import java.sql.*;
import java.util.Optional;

public class BeautyProductDAOImpl implements BeautyProductDAO {


    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver Loaded");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver not found!", e);
        }
    }

    @Override
    public boolean save(BeautyProductDTO beautyProductDTO) {

        String sql = "INSERT INTO beauty_prodt(name,brand,price,category,description) VALUES(?,?,?,?,?)";

        try (Connection connection = DriverManager.getConnection(
                DBConst.Url.getProperty(),
                DBConst.Username.getProperty(),
                DBConst.Secret.getProperty());
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, beautyProductDTO.getName());
            ps.setString(2, beautyProductDTO.getBrand());
            ps.setDouble(3, beautyProductDTO.getPrice());
            ps.setString(4, beautyProductDTO.getCategory());
            ps.setString(5, beautyProductDTO.getDescription());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public Optional<BeautyProductDTO> findByName(String name) {

        String sql = "SELECT * FROM beauty_prodt WHERE name = ?";

        try (Connection con = DriverManager.getConnection(DBConst.Url.getProperty(),
                DBConst.Username.getProperty(), DBConst.Secret.getProperty());
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, name);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                BeautyProductDTO dto = new BeautyProductDTO(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("brand"),
                        rs.getDouble("price"),
                        rs.getString("category"),
                        rs.getString("description")
                );

                return Optional.of(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }
}