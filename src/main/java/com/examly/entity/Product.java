package main.java.com.examly.entity;

public class Product {
    private int productId;
    private String productName;
    private String brand;
    private double price;
    private int stock;
    private String type;

    public Product(int productId, String productName, String brand, double price, int stock, String type) {
        this.productId = productId;
        this.productName = productName;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
        this.type = type;
    }
      public Product( String productName, String brand, double price, int stock, String type) {
       
        this.productName = productName;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
        this.type = type;
    }
    public Product() {
    }
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName + ", brand=" + brand + ", price="
                + price + ", stock=" + stock + ", type=" + type + "]";
    }
    
    
    


    
}
