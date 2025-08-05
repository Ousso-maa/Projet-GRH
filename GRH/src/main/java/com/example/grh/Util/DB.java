package com.example.grh.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DB {
    Scanner sc = new Scanner(System.in);
    Connection conn=null;
    private PreparedStatement pst;
    private ResultSet rs;
    private int ok;

    public PreparedStatement getPst() {
        return pst;
    }

    public void setPst(PreparedStatement pst) {
        this.pst = pst;
    }
    public void Getconnection()
    {
        try{
            String url="jdbc:mysql://127.0.0.1:3306/grh";
            String user="root";
            String password="";

            Class.forName("com.mysql.jdbc.Driver");
            conn= DriverManager.getConnection(url,user,password);

            if (conn!=null)
            {
                System.out.println("Connected");
            }
            else
            {
                System.out.println("Not Connected");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void iniPrepare(String sql)
    {
        try {
            Getconnection();
            pst=conn.prepareStatement(sql);
        } catch (Exception e) {

        }
    }
    public ResultSet executSelect()
    {
        rs=null;
        try {
            rs= pst.executeQuery();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    public int executeMaj()
    {
        try {
            ok=pst.executeUpdate();
        }
        catch (Exception e){

        }
        return ok;
    }
    public void closeConnection()
    {
        try {
            if (conn!=null){
                conn.close();
            }
        }
        catch (Exception e) {

        }
    }
}
