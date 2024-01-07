package cz.cvut.fit.stocedom.semestral.client.api_client;

import cz.cvut.fit.stocedom.semestral.client.dto.OrderUPDTO;
import cz.cvut.fit.stocedom.semestral.client.dto.OrderUPDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class OrderUPClient implements CrudClient<OrderUPDTO, Long>
{
   private final String baseUrl;
   private RestClient orderUPRestClient;

   public OrderUPClient( @Value( "${api.url}" ) String baseUrl )
   {
      this.baseUrl = baseUrl;
      orderUPRestClient = RestClient.create( baseUrl + "/order" );
   }

   @Override
   public List<OrderUPDTO> readAll()
   {
      return Arrays.asList(
            orderUPRestClient.get().accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( OrderUPDTO[].class ).getBody()
      );
   }

   @Override
   public Optional<OrderUPDTO> findById( Long id )
   {
      try
      {
         return Optional.of( orderUPRestClient.get().uri( "/" + id ).retrieve().toEntity( OrderUPDTO.class ).getBody() );
      }
      catch( HttpClientErrorException.NotFound e )
      {
         return Optional.empty();
      }
   }

   @Override
   public void create( OrderUPDTO data ) throws HttpClientErrorException.Conflict, HttpClientErrorException.BadRequest
   {
      orderUPRestClient.post().accept( MediaType.APPLICATION_JSON ).contentType( MediaType.APPLICATION_JSON ).
            body( data ).retrieve().toBodilessEntity();
   }

   @Override
   public void update( Long id, OrderUPDTO data ) throws HttpClientErrorException.NotFound
   {
      orderUPRestClient.put().uri( "/" + id ).contentType( MediaType.APPLICATION_JSON ).body(
            data ).retrieve().toBodilessEntity();
   }

   @Override
   public void delete( Long id )
   {
      orderUPRestClient.delete().uri( "/" + id ).retrieve().toBodilessEntity();
   }

   public List<OrderUPDTO> ordersByUser( String user )
   {
      return Arrays.asList(
            orderUPRestClient.get().uri( "/byUser/" + user ).accept( MediaType.APPLICATION_JSON ).retrieve().toEntity(
                  OrderUPDTO[].class ).getBody() );
   }

   public List<OrderUPDTO> ordersForProduct( String prod )
   {
      return Arrays.asList( orderUPRestClient.get().uri( "/forProduct/" + prod ).accept( MediaType.APPLICATION_JSON ).retrieve().toEntity(
            OrderUPDTO[].class ).getBody() );
   }

   public List<OrderUPDTO> ordersMoreExpensiveThan( BigDecimal val )
   {
      return Arrays.asList( orderUPRestClient.get().uri( "/higherThan/" + val ).accept( MediaType.APPLICATION_JSON ).retrieve().toEntity(
            OrderUPDTO[].class ).getBody() );
   }

   public List<OrderUPDTO> ordersForProductMoreExpensiveThan( BigDecimal val )
   {
      return Arrays.asList( orderUPRestClient.get().uri( "/higherProductThan/" + val ).accept( MediaType.APPLICATION_JSON ).retrieve().toEntity(
            OrderUPDTO[].class ).getBody() );
   }
}
