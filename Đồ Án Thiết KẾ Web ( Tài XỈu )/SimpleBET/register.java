package com.simplebet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterAction")
public class register extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String game = request.getParameter("favorite_game");
        String country = request.getParameter("country");
        String currency = request.getParameter("currency");
        String language = request.getParameter("language");
        boolean isSuccess = false;
        
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String url = "jdbc:sqlserver://localhost:1433;databaseName=simplebet;encrypt=true;trustServerCertificate=true;";
            Connection con = DriverManager.getConnection(url, "sa", "123");
            PreparedStatement ps = con.prepareStatement("INSERT INTO users (email, phone, username, password, favorite_game, country, currency, language) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            
            ps.setString(1, email);
            ps.setString(2, phone);
            ps.setString(3, username);
            ps.setString(4, password);
            ps.setString(5, game);
            ps.setString(6, country);
            ps.setString(7, currency);
            ps.setString(8, language);
            
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                isSuccess = true;
            }
            
            ps.close();
            con.close();
        } catch (Exception e) {
            isSuccess = false;
        }
        
        if (isSuccess) {
            response.sendRedirect("login.html");
        } else {
            response.sendRedirect("register.html?error=1");
        }
    }
}