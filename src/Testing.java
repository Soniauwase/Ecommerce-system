import java.util.ArrayList;
import java.util.List;

public class Testing {
    List< Customer>customers=new ArrayList<>();
     List< Product>products=new ArrayList<>();
     List<Order>orders= new ArrayList<>();
     public void addingCustomer(Customer customer){
         customers.add(customer);
     }

      public  void registeringCustomer( Customer customer){
          for (Customer  C:customers){
              if( C.getId()== customer.getId()){
                  System.out.println( customer.getName()+" customer already registered");
                  break;
              }
          }
          customers.add(customer);
          System.out.println(customer.getName()+ " successfully registered");
      }

    public  void registeringProduct( Product product){
        for (Product P:products){
            if( P.getId()== product.getId()){
                System.out.println( product.getName()+" customer already registered");
                break;
            }
        }
        products.add(product);
        System.out.println(product.getName()+ " successfully registered");
    }


      public void placingOrder( int customerId, int productId, int quantity){
          Customer customer= null;
          Product product=null;
          for ( Customer   currentcCustomer: customers) {
              if (currentcCustomer.getId() == customerId) {
                  customer = currentcCustomer;
                  System.out.println(" customer already exist");
                  break;
              }
          }
              for(Product currentProduct: products){
                  if(currentProduct.getId()== productId){
                      product=currentProduct;
                      System.out.println(" product already exist");
                  }
              }
               if( customer == null){
                   System.out.println("  customer  not found");
               }
               if (product== null){
                   System.out.println(" product not found");
               }
               if (quantity<=0){
                   System.out.println(" quantity can not be zero!");
               }
               if( product.getStockLevel()<quantity){
                   System.out.println(" insufficient stock"+product.getStockLevel()+ " only this is available in stock, you can't exceed!");
               }
               Order order=new Order(customer,product,quantity);
               orders.add(order);
          }
          public  void  displayAllOrder(){
          if( orders.isEmpty()){
              System.out.println("  empty");

          }
              System.out.println("**** all orders******");
          for(Order order:orders)
              System.out.println(order);

          }
      }










