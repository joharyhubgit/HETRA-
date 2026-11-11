package com.example.Utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class connection {
    private static String url;
    private static String username;
    private static String password;

    static{
        try(InputStream input = connection.class.getClassLoader().getResourceAsStream("db.properties")) {
            Properties pro = new  Properties();
            if(input == null){
                throw new RuntimeException("fichier introvable");
            }
            pro.load(input);
            url = pro.getProperty("db.url");
            username = pro.getProperty("db.username");
            password = pro.getProperty("db.password");
        }catch (Exception e){
            System.out.println("erreur de configuration");
        }
    }

    public static Connection getconnection() throws SQLException {
        return DriverManager.getConnection(url,username,password);
    }
}
