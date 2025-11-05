package cz.cvut.fit.stocedom.supermarketClient.service;

import cz.cvut.fit.stocedom.supermarketClient.api_client.CrudClient;
import cz.cvut.fit.stocedom.supermarketClient.api_client.OrderUPClient;
import cz.cvut.fit.stocedom.supermarketClient.dto.OrderUPDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;

@Service
public class OrderUPService extends CrudServiceImpl<OrderUPDTO, Long>
{
   OrderUPClient orderUPClient;

   public OrderUPService( OrderUPClient orderUPClient )
   {
      this.orderUPClient = orderUPClient;
   }

   public Collection<OrderUPDTO> ordersByUser( String user )
   {
      return orderUPClient.ordersByUser( user );
   }

   public Collection<OrderUPDTO> ordersForProduct( String prod )
   {
      return orderUPClient.ordersForProduct( prod );
   }

   public Collection<OrderUPDTO> ordersMoreExpensiveThan( BigDecimal value )
   {
      return orderUPClient.ordersMoreExpensiveThan( value );
   }

   public Collection<OrderUPDTO> ordersForProductMoreExpensiveThan( BigDecimal value )
   {
      return orderUPClient.ordersForProductMoreExpensiveThan( value );
   }
   @Override
   protected CrudClient getClient()
   {
      return orderUPClient;
   }
}
