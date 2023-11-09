package cz.cvut.fit.stocedom.tjv.semestral;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

   public static void main(String[] args) {
      SpringApplication.run(Main.class, args);
   }
/*
   @Bean
   public CommandLineRunner run(UserService userService, OrderUPService orderUPService) {
      return args -> {
         System.out.println("Starting program!\n");

         // create users
         User u1 = new User("bendo", "Ben", "Dover", LocalDate.of(2000, 1, 1));
         u1.setWage(2000);
         u1.setUserEmail("bendover@gmail.com");
         User u2 = new User("stocedom", "Dominik", "Stocek", LocalDate.of(2002, 10, 31));
         userService.create(u1);
         userService.create(u2);

         // check users
         Optional<User> user1 = userService.readById("stocedom");
         Optional<User> user2 = userService.readById("bendo");
         System.out.println((user1.isEmpty() ? "User1 not in the database!" : user1.get()));
         System.out.println((user2.isEmpty() ? "User2 not in the database!" : user2.get()));

         // Create orders
         OrderUP or1 = new OrderUP(1L, LocalDateTime.now(), 1, user1.get());
         OrderUP or2 = new OrderUP(2L, LocalDateTime.now(), 14, user1.get());
         OrderUP or3 = new OrderUP(3L, LocalDateTime.now(), 13, user2.get());

         orderUPService.create(or1);
         orderUPService.create(or2);
         orderUPService.create(or3);

         var res = orderUPService.ordersByUser("stocedom");
         System.out.println(res.size() == 2 ? res : "Number of orders by stocedom doesn't match");
      };
   }
   */
}