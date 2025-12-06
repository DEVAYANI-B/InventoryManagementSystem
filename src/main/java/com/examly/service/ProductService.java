package main.java.com.examly.service;
import main.java.com.examly.entity.*;
import java.util.*;

public interface ProductService {
   
    boolean addProduct(Product product);
    Product getProductById(int productId);
    List<Product> getAllProducts();
    boolean updateStock(int productId,int stock);
    boolean deleteProduct(int productId);
    List<Product> searchProductsByName(String productName);
    List<Product> sortProductsByPrice();
    List<Product> filterProductsBypricerange(int mini,int maxi);

}
