package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.repository.OrderUPRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class OrderUPServiceImpl extends CrudServiceImpl<OrderUP, Long> implements OrderUPService
{
   OrderUPRepository orderUPRepository;

   public OrderUPServiceImpl( OrderUPRepository orderUPRepository )
   {
      this.orderUPRepository = orderUPRepository;
   }

   @Override
   public Collection<OrderUP> readOrdersByUser( String username )
   {
      return orderUPRepository.findByOrderedByUserUsername( username );
   }

   @Override
   public Collection<OrderUP> readOrdersForProduct( String product )
   {
      return orderUPRepository.findByOrderedProductProductName( product );
   }

   @Override
   public Collection<OrderUP> readOrdersMoreExpensiveThan( Double price )
   {
      return orderUPRepository.findOrderUPByPriceHigherThan( price );
   }

   @Override
   public Collection<OrderUP> readOrdersForMoreExpensiveProductsThan( Double productPrice )
   {
      return orderUPRepository.findOrderUPByProductPricePerUnitTypeHigherThan( productPrice );
   }

   @Override
   protected JpaRepository<OrderUP, Long> getRepository()
   {
      return orderUPRepository;
   }
}
