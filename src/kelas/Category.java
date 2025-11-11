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
public class Category extends koneksi {
    int categoryId;
    String categoryName;
    
    private final Connection cn ;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
     public Category() {
        this.cn = super.configDB();
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

   
   public ResultSet TampilCategory(){
       try {
           query = " SELECT * FROM category";
           
           st = cn.createStatement();
           rs = st.executeQuery(query);
           
       } catch (SQLException e) {
           System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
       }
       return rs;
       
   }
     public void TambahCategory(){
       query = "INSERT INTO category (categoryId, categoryName) VALUES (?, ?)";
       try{
          
           
           ps = cn.prepareStatement(query);
           ps.setInt(1, categoryId);
           ps.setString(2, categoryName);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "data berhasil ditambahkan");

       } catch(SQLException e){
System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal menambahkan data: " + e.getMessage());
       }
   }
   
   public void DeleteCategory(){
       query = "DELETE FROM category WHERE categoryId = ?";
       try{
           
           
           ps = cn.prepareStatement(query);
           ps.setInt(1, categoryId);
           ps.executeUpdate();
           ps.close();
           
       JOptionPane.showMessageDialog(null, "data berhasil dihapus");    
       } catch(SQLException e){
           System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
       }
   }
   
   public void UbahCategory(){
           query = "UPDATE category SET categoryName = ? WHERE categoryId = ?";
          try{ 
           ps = cn.prepareStatement(query);
           
           ps.setString(1, categoryName);
           ps.setInt(2, categoryId);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "Data kategori berhasil diubah!");
    } catch (SQLException e){
        System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
    }
   }
}       
         
       

   
 
