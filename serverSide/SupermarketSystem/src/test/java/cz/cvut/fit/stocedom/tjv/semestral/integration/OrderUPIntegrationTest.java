package cz.cvut.fit.stocedom.tjv.semestral.integration;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.OrderUPRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.ProductRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class OrderUPIntegrationTest
{
   @Autowired
   OrderUPService orderUPService;
   @Autowired
   ProductRepository productRepository;
   @Autowired
   UserRepository userRepository;
   @Autowired
   OrderUPRepository orderUPRepository;

   OrderUP order1P1U1;
   OrderUP order2P1U2;
   OrderUP order3MoreThanP2U2;
   OrderUP orderNew;
   OrderUP orderUpdate;
   User user1;
   User user2;
   Product prod1;
   Product prod2;

   @BeforeEach
   void initData()
   {
      productRepository.deleteAll();
      userRepository.deleteAll();
      orderUPRepository.deleteAll();

      user1 = new User( "tester", "Mr", "Tester", LocalDate.of( 1997, 7, 12 ) );
      user2 = new User( "buyer", "Mr", "Buyer", LocalDate.of( 1965, 12, 23 ) );
      prod1 = new Product( "Yogurt", 15D, "Kc", "Ks", "Yogobela" );
      prod2 = new Product( "Fat milk", 25D, "Kc", "Ks", "Madeta" );
      order1P1U1 = new OrderUP( LocalDateTime.of( 2023, 1, 1, 10, 30 ), 2,
            prod1.getCurrency(), 2 * prod1.getPricePerUnitType(), user1, prod1 );
      order2P1U2 = new OrderUP( LocalDateTime.of( 2023, 1, 1, 10, 30 ), 4,
            prod1.getCurrency(), 4 * prod1.getPricePerUnitType(), user2, prod1 );
      order3MoreThanP2U2 = new OrderUP( LocalDateTime.of( 2023, 1, 1, 10, 30 ), 10,
            prod2.getCurrency(), 10 * prod2.getPricePerUnitType(), user2, prod2 );
      orderNew = new OrderUP( LocalDateTime.of( 2023, 1, 4, 10, 30 ), 1,
            prod2.getCurrency(), 1 * prod2.getPricePerUnitType(), user1, prod2 );
      orderUpdate = new OrderUP( LocalDateTime.of( 2023, 1, 1, 14, 30 ), 2,
            prod2.getCurrency(), 2 * prod2.getPricePerUnitType(), user1, prod2 );

      userRepository.save( user1 );
      userRepository.save( user2 );
      productRepository.save( prod1 );
      productRepository.save( prod2 );
      orderUPRepository.save( order1P1U1 );
      orderUPRepository.save( order2P1U2 );
      orderUPRepository.save( order3MoreThanP2U2 );
   }

   @Test
   void ordersForProduct()
   {
      Collection<OrderUP> res = orderUPService.readOrdersForProduct( prod1.getId() );
      System.out.println( res );
      Assertions.assertEquals( List.of( order1P1U1, order2P1U2 ), res );
   }

   @Test
   void ordersByUser()
   {
      Collection<OrderUP> res = orderUPService.readOrdersByUser( user2.getId() );
      //System.out.println( res );
      Assertions.assertEquals( List.of( order2P1U2, order3MoreThanP2U2 ), res );
   }

   @Test
   void ordersMoreExpensiveThan()
   {
      Collection<OrderUP> res1 = orderUPService.readOrdersMoreExpensiveThan( 249D );
      Assertions.assertEquals( res1, List.of( order3MoreThanP2U2 ) );
      Collection<OrderUP> res2 = orderUPService.readOrdersMoreExpensiveThan( 250D );
      Assertions.assertTrue( res2.isEmpty() );
   }

   @Test
   void ordersForMoreExpensiveProductThan()
   {
      Collection<OrderUP> res1 = orderUPService.readOrdersForMoreExpensiveProductsThan( 24D );
      Assertions.assertEquals( res1, List.of( order3MoreThanP2U2 ) );
      Collection<OrderUP> res2 = orderUPService.readOrdersForMoreExpensiveProductsThan( 25D );
      Assertions.assertTrue( res2.isEmpty() );
   }

   @Test
   void addOrderAndRead()
   {
      OrderUP res = orderUPService.create( orderNew );

      Assertions.assertEquals( res, orderNew );
      Optional<OrderUP> search = orderUPService.readById( orderNew.getId() );
      Assertions.assertFalse( search.isEmpty() );
      Assertions.assertEquals( search.get(), res );
   }

   @Test
   void updateAndDelete()
   {
      OrderUP res = orderUPService.create( orderUpdate );
      res.setTimeOfOrder( LocalDateTime.of( 2024, 1, 2, 22, 45 ) );
      orderUPService.update( res.getId(), res );

      Optional<OrderUP> search = orderUPService.readById( res.getId() );

      Assertions.assertFalse( search.isEmpty() );
      Assertions.assertEquals( search.get(), res );
      Assertions.assertEquals( search.get().getTimeOfOrder(), LocalDateTime.of( 2024, 1, 2, 22, 45 ) );
   }
}