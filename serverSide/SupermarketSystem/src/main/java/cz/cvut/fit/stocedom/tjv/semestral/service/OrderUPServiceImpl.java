package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CrudRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.OrderUPRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class OrderUPServiceImpl extends CrudServiceImpl<OrderUP, Long> implements OrderUPService
{
   OrderUPRepository orderUPRepository;
   UserRepository userRepository;

   public OrderUPServiceImpl( OrderUPRepository orderUPRepository, UserRepository userRepository )
   {
      this.orderUPRepository = orderUPRepository;
      this.userRepository = userRepository;
   }

   @Override
   protected CrudRepository<OrderUP, Long> getRepository()
   {
      return orderUPRepository;
   }


   @Override
   public ArrayList<OrderUP> ordersByUser( String username )
   {
      if( username == null )
      {
         throw new IllegalArgumentException( "ordersByUser: Parameter is null!" );
      }
      else
      {
         return orderUPRepository.findOrdersByUser( username );
      }
   }
}
