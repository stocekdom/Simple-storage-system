package cz.cvut.fit.stocedom.tjv.semestral;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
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
   public CommandLineRunner run( UserService userService, OrderUPService orderUPService, ProductService productService )
   {
      return args->{
         System.out.println( "Starting program!\n" );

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

         //userService.create( u1 );
         //userService.create( u2 );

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

/*
         // Create orders
         OrderUP or1 = new OrderUP( 1L, LocalDateTime.now(), 1, user1.get() );
         OrderUP or2 = new OrderUP( 2L, LocalDateTime.now(), 14, user1.get() );
         OrderUP or3 = new OrderUP( 3L, LocalDateTime.now(), 13, user2.get() );

         orderUPService.create( or1 );
         orderUPService.create( or2 );
         orderUPService.create( or3 );

         var res = orderUPService.ordersByUser( "stocedom" );
         System.out.println( res.size() == 2 ? res : "Number of orders by stocedom doesn't match" );
  */
      };
   }
}