import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Testing testing=new Testing();
        boolean running=true;
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.println(" ***** Welcome to ecommerce system *******");
            System.out.println(" 1. registering customer");
            System.out.println(" 2.  registering product");
            System.out.println(" 3.  placing order");
            System.out.println("4.  view all customers");
            System.out.println(" 5. view all products");
            System.out.println(" 6. view all orders");
            System.out.println(" 7. exit");


            int choices= sc.nextInt();
            switch (choices){
                case 1:
                    System.out.println(" enter your id:");
                    int customerId= sc.nextInt();
                    System.out.println(" enter your name: ");
                    String customerName= sc.next();
                    System.out.println(" enter your email:");
                    String email= sc.next();
                    System.out.println(" enter your age:");
                    int age= sc.nextInt();
                    System.out.println(" enter your phoneNumber");
                     int phone= sc.nextInt();
                     Customer customer=new Customer(customerName,email,customerId,phone);
                     testing.registeringCustomer(new Customer(customerName, email,customerId,phone));




                     break;
                case 2:
                    System.out.println("enter product id");
                    int productId= sc.nextInt();
                    System.out.println(" enter product name");
                    String productName= sc.next();
                    System.out.println(" enter category");
                    String category= sc.next();
                    System.out.println(" enter quantity");
                    int quantity= sc.nextInt();
                    System.out.println(" enter the price");
                    double price= sc.nextDouble();
                    System.out.println(" enter your current stock");
                    int stock= sc.nextInt();
                    Product product =new Product(productId,productName,price,category,stock);
                    testing.registeringProduct(product);
                    break;
                case 3:



//






            }
        }

    }
}