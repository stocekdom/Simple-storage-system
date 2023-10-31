package cz.cvut.fit.stocedom.tjv.semestral;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.Optional;

public class Main
{
   public static void main( String[] args )
   {
      System.out.println( "Starting program!\n" );
      ApplicationContext context = new AnnotationConfigApplicationContext( "cz.cvut.fit.stocedom.tjv.semestral" );
      UserService userService = context.getBean( UserService.class );

      User u1 = new User( "bendo", "Ben", "Dover", LocalDate.of( 2000, 1, 1 ) );
      u1.setWage( 2000 );
      u1.setUserEmail( "bendover@gmail.com" );
      User u2 = new User( "stocedom", "Dominik", "Stocek", LocalDate.of( 2002, 10, 31 ) );
      userService.create( u1 );
      userService.create( u2 );
      Optional<User> user1 = userService.readById( "bendo" );
      Optional<User> user2 = userService.readById( "stocedom" );

      System.out.println( ( user1.isEmpty() ? "New user not in the database!" : user1.get() ) );
      System.out.println( ( user2.isEmpty() ? "New user not in the database!" : user2.get() ) );

   }
}