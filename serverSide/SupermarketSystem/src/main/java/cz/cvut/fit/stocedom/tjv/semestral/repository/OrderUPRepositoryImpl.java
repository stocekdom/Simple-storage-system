package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class OrderUPRepositoryImpl extends InMemoryRepository<OrderUP, Long> implements OrderUPRepository
{
   @Override
   public ArrayList<OrderUP> findOrdersByUser( String username )
   {
      ArrayList<OrderUP> result = new ArrayList<>();
      for( var order : findAll() )
      {
         if( order.getOrderedByUser().getUsername().equals( username ) )
         {
            result.add( order );
         }
      }
      return result;
   }
}
