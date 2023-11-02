package cz.cvut.fit.stocedom.tjv.semestral;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

public class Main
{
   public static void main( String[] args )
   {
      System.out.println( "Starting program!\n" );
      ApplicationContext context = new AnnotationConfigApplicationContext( "cz.cvut.fit.stocedom.tjv.semestral" );
      UserService userService = context.getBean( UserService.class );
      OrderUPService orderUPService = context.getBean( OrderUPService.class );

      // create users
      User u1 = new User( "bendo", "Ben", "Dover", LocalDate.of( 2000, 1, 1 ) );
      u1.setWage( 2000 );
      u1.setUserEmail( "bendover@gmail.com" );
      User u2 = new User( "stocedom", "Dominik", "Stocek", LocalDate.of( 2002, 10, 31 ) );
      userService.create( u1 );
      userService.create( u2 );
      // check users
      Optional<User> user1 = userService.readById( "stocedom" );
      Optional<User> user2 = userService.readById( "bendo" );
      System.out.println( ( user1.isEmpty() ? "User1 not in the database!" : user1.get() ) );
      System.out.println( ( user2.isEmpty() ? "User2 not in the database!" : user2.get() ) );
      // Create orders
      OrderUP or1 = new OrderUP( 1L, LocalDateTime.now(), 1, user1.get() );

      OrderUP or2 = new OrderUP( 2L, LocalDateTime.now(), 14, user1.get() );
      OrderUP or3 = new OrderUP( 3L, LocalDateTime.now(), 13, user2.get() );

      orderUPService.create( or1 );
      orderUPService.create( or2 );
      orderUPService.create( or3 );

      var res = orderUPService.ordersByUser( "stocedom" );
      System.out.println( res.size() == 2 ? res : "Number of orders by stocedom doesn't match" );
   }
}