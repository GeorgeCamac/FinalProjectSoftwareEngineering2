package com.FifaDatabase;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Statement;


public class database {
    private int playersID = 0;
    public database(){

    }

    public void addToPlayers(String name, String team, String position,String rating){
        String url="jdbc:mysql://localhost:3306/FifaDatabase";
        String username="root";
        String password = "7865";
        playersID +=1;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();
            String query1 = "INSERT INTO players values('"+ playersID +"', '"+ name + "', '"+ team +"', '"+position+"', '"+ rating +"')";
             statement.executeUpdate(query1);
            

            connection.close();

        }
        catch (Exception e){
            System.out.println(e);
        }
        
    }
    public void searchFunction(){

    }
}

