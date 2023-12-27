package cz.cvut.fit.stocedom.tjv.semestral;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.Optional;

@SpringBootApplication
public class Main
{

   public static void main( String[] args )
   {
      SpringApplication.run( Main.class, args );
   }


   @Bean
   public CommandLineRunner run( UserService userService, OrderUPService orderUPService, ProductService productService,
                                 CategoryService categoryService )
   {
      return args->{
         System.out.println( "Starting basic testing!\n" );

         //null user
         User u3 = new User();
         u3.setUsername( "blbyuser" );
         u3.setFirstName( "Jirka" );
         // create users
         User u1 = new User( "bendo", "Ben", "Dover", LocalDate.of( 1969, 2, 4 ) );
         u1.setWage( 2000 );
         u1.setUserEmail( "bendover@gmail.com" );
         User u2 = new User( "stocedom", "Dominik", "Stocek", LocalDate.of( 2002, 10, 31 ) );

         try
         {
            userService.create( u1 );
            userService.create( u2 );
            userService.create( u3 );
         }
         catch( NullArgumentEntered e )
         {
            System.out.println( e.getMessage() );
         }

         // check users
         Optional<User> user1 = userService.readById( "stocedom" );
         Optional<User> user2 = userService.readById( "bendo" );
         System.out.println( ( user1.isEmpty() ? "User1 not in the database!" : user1.get() ) );
         System.out.println( ( user2.isEmpty() ? "User2 not in the database!" : user2.get() ) );

         Product p1 = new Product( "Banana", 15, "Kc", "kg" );
         Product p2 = new Product( "Yogurt", 30, "Kc", "ks" );
         productService.create( p1 );
         productService.create( p2 );

         Optional<Product> prod1 = productService.readById( "Banana" );
         Optional<Product> prod2 = productService.readById( "Yogurt" );
         System.out.println( ( prod1.isEmpty() ? "Prod1 not in the database!" : prod1.get() ) );
         System.out.println( ( prod2.isEmpty() ? "Prod2 not in the database!" : prod2.get() ) );

         Category c1 = new Category( "Milk product" );
         Category c2 = new Category( "Fruit" );
         Category c3 = new Category( "Fruit from Africa" );
         c2.setDescription( "Product categorized as fruits" );

         categoryService.create( c1 );
         categoryService.create( c2 );
         categoryService.create( c3 );

         Optional<Category> cat1 = categoryService.readById( "Milk product" );
         Optional<Category> cat2 = categoryService.readById( "Fruit" );
         Optional<Category> cat3 = categoryService.readById( "Fruit from Africa" );

         System.out.println( ( cat1.isEmpty() ? "Cat1 not in the database!" : cat1.get() ) );
         System.out.println( ( cat2.isEmpty() ? "Cat2 not in the database!" : cat2.get() ) );
         System.out.println( ( cat2.isEmpty() ? "Cat3 not in the database!" : cat3.get() ) );

         productService.addToCategory( "Banana", "Fruit" );
         productService.addToCategory( "Banana", "Fruit from Africa" );

         System.out.println(
               "Product: Banana is in categories: " + productService.readAllProductCategories( "Banana" ) );
         System.out.println( "Products in category Fruit: " + categoryService.readAllProductsInCategory( "Fruit" ) );
         System.out.println( "Product Banana in categories:" + productService.readAllProductCategories( "Banana" ) );
/*
         // Create orders
         OrderUP o1 = new OrderUP( LocalDateTime.now(), 1, user1.get(), prod1.get() );
         OrderUP o2 = new OrderUP( LocalDateTime.now(), 14, user1.get(), prod2.get() );
         OrderUP o3 = new OrderUP( LocalDateTime.now(), 13, user2.get(), prod1.get() );

         orderUPService.create( o1 );
         orderUPService.create( o2 );
         orderUPService.create( o3 );

         Optional<OrderUP> ord1 = orderUPService.readById( 1L );
         Optional<OrderUP> ord2 = orderUPService.readById( 2L );
         Optional<OrderUP> ord3 = orderUPService.readById( 3L );

         System.out.println( ( ord1.isEmpty() ? "Order1 not in the database!" : ord1.get() ) );
         System.out.println( ( ord2.isEmpty() ? "Order2 not in the database!" : ord2.get() ) );
         System.out.println( ( ord3.isEmpty() ? "Order3 not in the database!" : ord3.get() ) );

         var res = orderUPService.readOrdersByUser( "stocedom" );
         System.out.println( res.size() == 2 ? res : "Number of orders by stocedom doesn't match" );
         var res1 = orderUPService.readOrdersForProduct( "Banana" );
         System.out.println( res1.size() == 2 ? res1 : "Number of orders for banana doesn't match" );

         var res2 = orderUPService.readOrdersMoreExpensiveThan( 300D );
         System.out.println( res2 );*/
      };
   }

}