
import java.util.*;


import main.java.com.examly.entity.Product;
import main.java.com.examly.service.*;




public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ProductService service=new ProductServiceImpl();
        while(true){

        System.out.println("===WELCOME TO INVENTORY MANAGEMENT SYSTEM");
        System.out.println("1.Add product");
        System.out.println("2.View product By Id");
        System.out.println("3.view all products");
        System.out.println("4.update price");
        System.out.println("5.delete product");
        System.out.println("6.search products by name");
        System.out.println("7.sort products by price");
        System.out.println("8.filter products by price range");
        System.out.println("9.Exit");
        System.out.print("Enter choice: ");

        int ch=sc.nextInt();
        sc.nextLine();
        
        switch(ch){
            
            case 1:
                System.out.print("Enter product name: ");
                String name=sc.nextLine();
                System.out.print("Enter brand: ");
                String brand=sc.nextLine();
                System.out.print("Enter price: ");
                Double price=sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter stock: ");
                int stock=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter type: ");
                String type=sc.nextLine();
                Product p=new Product(name,brand,price,stock,type);
                System.out.println(service.addProduct(p) ? "Product added successfully" :"Cannot add product");
                break;
            case 2:
                System.out.print("Enter id: ");
                int id=sc.nextInt();
                sc.nextLine();
                Product gp=service.getProductById(id);
                System.out.println(gp==null ? "Product not found" : gp.getProductName()+"|"+gp.getBrand()+"|"+gp.getPrice()+"|"+gp.getStock()+"|"+gp.getType());
                break;
            case 3:
                for(Product ap : service.getAllProducts()){
                    System.out.println(ap.getProductId()+"|"+ap.getProductName());
                }
                break;
            case 4:
                System.out.print("Enter prod id: ");
                int uid=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new stock");
                int ustock=sc.nextInt();
                sc.nextLine();
                System.out.println(service.updateStock(uid, ustock) ? "Stock updated successfully":"Failed to update stock");
                break;
            case 5:
                System.out.print("Enter product id to be delete: ");
                int did=sc.nextInt();
                sc.nextLine();
                System.out.println(service.deleteProduct(did)?"Deleted successfully":"Failed to delete");
                break;
            case 6:
                System.out.print("Enter name");
                String sname=sc.nextLine();
                for(Product sli: service.searchProductsByName(sname)){
                    System.out.println(sli.getProductId()+"|"+sli.getBrand()+"|"+sli.getPrice());
                }
                break;
            case 7: 
                for(Product sop: service.sortProductsByPrice()){
                    System.out.println(sop.getProductId()+"|"+sop.getProductName()+"|"+sop.getBrand());
                }
                break;
            case 8:
                System.out.print("Enter min range");
                int mini=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter maxi range");
                int maxi=sc.nextInt();
                sc.nextLine();
                for(Product fp: service.filterProductsBypricerange(mini, maxi)){
                    System.out.println(fp.getProductId()+"|"+fp.getProductName()+"|"+fp.getBrand());
                }
                break;
            case 9:
                System.exit(0);
            default:
                System.out.println("Invalid choice");            
            
                

            }
           
               

        }
        

    }
}
