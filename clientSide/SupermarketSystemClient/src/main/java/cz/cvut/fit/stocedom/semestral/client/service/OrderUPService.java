package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.api_client.OrderUPClient;
import cz.cvut.fit.stocedom.semestral.client.dto.OrderUPDTO;
import org.springframework.stereotype.Service;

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

   @Override
   protected CrudClient getClient()
   {
      return orderUPClient;
   }
}
