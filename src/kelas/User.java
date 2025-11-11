/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import kelas.koneksi;
import kelas.Section;

/**
 *
 * @author P15s
 */
public class User extends koneksi{

    private String userName, userEmail, userPassword, userFullName;
    private int userStatus;

    private final Connection cn;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;

    public User() {
        this.cn = super.configDB();
    }
    
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

   
    public void setUserStatuss(int userStatuss) {
        this.userStatus = userStatuss;
    }                 

    public int getUserStatuss() {
        return userStatus;
    }

   public void TambahUser(){
       query = "INSERT Into user VALUES (?, ?, MD5(?), ?, ?)";
       try{
          
           
           ps = cn.prepareStatement(query);
           ps.setString(1, this.userName);
           ps.setString(2, this.userEmail);
           ps.setString(3, this.userPassword);
           ps.setString(4, this.userFullName);
           ps.setInt(5, this.userStatus);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "data berhasil ditambahkan");
           
       } catch(SQLException e){
           System.out.println(e);
           JOptionPane.showMessageDialog(null, "data gagal ditambahkan");
       }
   }
   
   public void DeleteData(){
       query = " DELETE FROM user WHERE userName = ?";
       try{
           
           
           ps = cn.prepareStatement(query);
           ps.setString(1, this.userName);
           ps.executeUpdate();
           ps.close();
           
       JOptionPane.showMessageDialog(null, "data berhasil dihapus");    
       } catch(SQLException e){
           System.out.println(e);
           JOptionPane.showMessageDialog(null, "data gagal dihapus");
       }
   }
   
   public void UbahUser(){
       if ("".equals(userPassword)) {
           query = "UPDATE user SET userEmail = ?, userFullName = ?, userStatus = ? WHERE userName = ?";
          try{ 
           ps = cn.prepareStatement(query);
           
           ps.setString(1, this.userEmail);
           ps.setString(2, this.userFullName);
           ps.setInt(3, this.userStatus);
           ps.setString(4, this.userName);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "data berhasil diubah");
       } catch(SQLException e){
       System.out.println(e);
           JOptionPane.showMessageDialog(null, "data gagal diubah");
       }
   }else{
    
    query = "UPDATE user SET userEmail = ?, userPassword=MD5(?), userFullName = ?, userStatus = ? WHERE userName = ?";
    try{ 
           ps = cn.prepareStatement(query);
           ps.setString(1, this.userEmail);
           ps.setString(2, this.userPassword);
           ps.setString(3, this.userFullName);
           ps.setInt(4, this.userStatus);
           ps.setString(5, this.userName);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "data berhasil diubah");
       } catch(SQLException e){
       System.out.println(e);
           JOptionPane.showMessageDialog(null, "data gagal diubah");
       }
       }
}
   
   public ResultSet ShowData(){
       try {
           query = " SELECT * FROM user";
           
           st = cn.createStatement();
           rs = st.executeQuery(query);
           
       } catch (SQLException e) {
           JOptionPane.showMessageDialog(null, "data gagal ditampilkan : ");
       }
       return rs;
       
   }

    public void login() {
        query = " SELECT * FROM user WHERE UserName = ? AND UserPassword = MD5(?) ";
        try {
            ps = cn.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userPassword);
            rs = ps.executeQuery();
            if (rs.next()) {
                Section.setUserName(rs.getString("UserName"));
                Section.setUserEmail(rs.getString("UserEmail"));
                Section.setUserFullName(rs.getString("UserFullName"));
                Section.setUserStatus("Active");
            } else {
                Section.setUserStatus("In-active");
                JOptionPane.showMessageDialog(null, "Anda Gagal Login ");

            }
            
        } catch (SQLException e) {
             System.out.println(e);
        }

    }

    public void logOut() {
        Section.setUserName("");
        Section.setUserEmail("");
        Section.setUserFullName("");
        Section.setUserStatus("");
    }
}


