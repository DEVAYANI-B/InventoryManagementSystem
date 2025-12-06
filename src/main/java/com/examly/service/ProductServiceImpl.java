package main.java.com.examly.service;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import main.java.com.examly.entity.Product;

import main.java.com.examly.util.DBConnectionUtil;

public class ProductServiceImpl implements ProductService{
    
    


    @Override
    public boolean addProduct(Product product){


        if(product.getProductName()==null || product.getProductName().trim().isEmpty()){
            return false;
        }
        
        String sql="INSERT INTO products(productName,brand,price,stock,type) VALUES(?,?,?,?,?)";
        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,product.getProductName());
            ps.setString(2,product.getBrand());
            ps.setDouble(3,product.getPrice() );
            ps.setInt(4,product.getStock());
            ps.setString(5,product.getType());

            return ps.executeUpdate()>0;

            
        }
        catch(SQLException e){
            e.printStackTrace();

        }
        return false;
    }
    @Override
    public Product getProductById(int productId){
        String sql="SELECT * FROM products WHERE productId=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,productId);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                return new Product(
                    rs.getString("productName"),
                    rs.getString("brand"),
                    rs.getInt("price"),
                    rs.getInt("stock"),
                    rs.getString("type")
                );

            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public List<Product> getAllProducts(){
        String sql="SELECT * FROM products";
        List<Product> list=new ArrayList<>();

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){
                Product p=new Product(
                    rs.getInt("productId"),
                    rs.getString("productName"),
                    rs.getString("brand"),
                    rs.getDouble("price"),
                    rs.getInt("stock"),
                    rs.getString("type")
                );
                list.add(p);
            }

        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public boolean updateStock(int productId,int stock){
        
        String sql="UPDATE products SET stock=? WHERE productId=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,stock);
            ps.setInt(2,productId);

            return ps.executeUpdate()>0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    @Override
    public boolean deleteProduct(int productId){
        String sql="DELETE FROM products WHERE productId=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1, productId);
            return ps.executeUpdate()>0;

        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    @Override
    public List<Product> searchProductsByName(String name){
        List<Product> all=this.getAllProducts();
        List<Product> li=new ArrayList<>();

        for(Product p: all){
            if(p.getProductName().toLowerCase().contains(name)){
                li.add(p);
            }

        }
        return li;
    }
    @Override
    public List<Product> sortProductsByPrice(){
        List<Product> all=this.getAllProducts();
        all.sort(Comparator.comparingDouble(Product::getPrice));
        return all;
    }
    @Override
    public List<Product> filterProductsBypricerange(int mini,int maxi){
        List<Product> all=this.getAllProducts();
        List<Product> li=new ArrayList<>();

        for(Product p: all){
            if(p.getPrice()>mini && p.getPrice()<maxi){
                li.add(p);
            }
        }
        return li;
    }
    




    
}
