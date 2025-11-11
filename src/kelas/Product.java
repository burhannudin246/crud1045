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
public class Product extends koneksi {
    private String productDescription,productName;
    private int productId, productCategory, productPrice;
    
    private final Connection cn ;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
     public Product() {
        this.cn = super.configDB();
    }
    
    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }
    public ResultSet TampilProduct(){
       try {
           query = " SELECT * FROM product";
           
           st = cn.createStatement();
           rs = st.executeQuery(query);
           
       } catch (SQLException e) {
           System.out.println("Gagal menampilkan data: " + e.getMessage());
       }
       return rs;
       
   }
     public void TambahProduct(){
       query = "INSERT INTO product (productId, productName, productCategory, productDescription, productPrice) VALUES (?, ?, ?, ?, ?)";
       try{
          
           
           ps = cn.prepareStatement(query);
           ps.setInt(1, productId);
           ps.setString(2, productName);
           ps.setInt(3, productCategory);
           ps.setString(4, productDescription);
           ps.setInt(5, productPrice);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "data berhasil ditambahkan");

       } catch(SQLException e){
System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal menambahkan data: " + e.getMessage());
       }
   
     }
   public void DeleteProduct(){
       query = "DELETE FROM product WHERE productId = ?";
       try{
           
           
           ps = cn.prepareStatement(query);
           ps.setInt(1, productId);
           ps.executeUpdate();
           ps.close();
           
       JOptionPane.showMessageDialog(null, "data berhasil dihapus");    
       } catch(SQLException e){
           System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
       }
   
   }
   public void UbahProduct(){
           query = "UPDATE product SET productName=?, productCategory=?, productDescription=?, productPrice=? WHERE productId=?";
          try{ 
           ps = cn.prepareStatement(query);
           ps.setString(1, productName);
           ps.setInt(2, productCategory);
           ps.setString(3, productDescription);
           ps.setInt(4, productPrice);
           ps.setInt(5, productId);
           ps.executeUpdate();
           ps.close();
           JOptionPane.showMessageDialog(null, "Data produk berhasil diubah!");
    } catch (SQLException e){
        System.out.println(e);
        JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
    }
   }
}


