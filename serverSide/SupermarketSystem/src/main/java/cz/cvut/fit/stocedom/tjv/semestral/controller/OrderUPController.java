package cz.cvut.fit.stocedom.tjv.semestral.controller;


import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.OrderUPDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.OrderUPDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Optional;

@RestController
@RequestMapping( value = "/order", produces = MediaType.APPLICATION_JSON_VALUE )
public class OrderUPController
{
   private final OrderUPService orderUPService;
   private final OrderUPDTOConvertor orderUPDTOConvertor;

   public OrderUPController( OrderUPService orderUPService, OrderUPDTOConvertor orderUPDTOConvertor )
   {
      this.orderUPService = orderUPService;
      this.orderUPDTOConvertor = orderUPDTOConvertor;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate order id" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field" ),
         @ApiResponse( responseCode = "200", description = "Order created successfully" ),
         @ApiResponse( responseCode = "422", description = "Received entity contains ID's that are not in the database" ) } )
   public OrderUPDTO create( @RequestBody OrderUPDTO order )
   {
      System.out.println( order.getCurrency() );
      System.out.println( order.getTotalPrice() );
      try
      {
         return orderUPDTOConvertor.toDTO( orderUPService.create( orderUPDTOConvertor.toEntity( order ) ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
      catch( NullArgumentEntered e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
      catch( DTOIllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.UNPROCESSABLE_ENTITY );
      }
   }

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Order not found" ),
         @ApiResponse( responseCode = "200", description = "Order updated successfully" ),
         @ApiResponse( responseCode = "422", description = "Received entity contains ID's that are not in the database" ) } )
   public void update( @PathVariable Long id, @RequestBody OrderUPDTO order )
   {
      try
      {
         orderUPService.update( id, orderUPDTOConvertor.toEntity( order ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
      catch( DTOIllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.UNPROCESSABLE_ENTITY );
      }
   }

   @DeleteMapping( "/{id}" )
   @ResponseStatus( HttpStatus.NO_CONTENT )
   public void deleteById( @PathVariable( "id" ) Long orderId )
   {
      orderUPService.deleteById( orderId );
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Order not found" ),
         @ApiResponse( responseCode = "200", description = "Order found successfully" ) } )
   public OrderUPDTO readOrderUP( @PathVariable( "id" ) Long orderId )
   {
      Optional<OrderUP> order = orderUPService.readById( orderId );

      if( order.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return orderUPDTOConvertor.toDTO( order.get() );
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all orders" ) } )
   public Collection<OrderUPDTO> readAllOrders()
   {
      return orderUPService.readAll().stream().map( orderUPDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "/byUser/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all orders by user" ) } )
   public Collection<OrderUPDTO> readOrdersByUser( @PathVariable String id )
   {
      return orderUPService.readOrdersByUser( id ).stream().map( orderUPDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "/forProduct/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all orders for product" ) } )
   public Collection<OrderUPDTO> readOrdersForProduct( @PathVariable String id )
   {
      return orderUPService.readOrdersForProduct( id ).stream().map( orderUPDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "/higherThan/{value}" )
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all orders more expensive than parameter" ) } )
   public Collection<OrderUPDTO> readOrdersMoreExpensiveThan( @PathVariable BigDecimal value )
   {
      return orderUPService.readOrdersMoreExpensiveThan( value.doubleValue() ).stream().map(
            orderUPDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "higherProductThan/{value}" )
   @ApiResponses( {
         @ApiResponse( responseCode = "200", description = "Returned all orders for product thats more expensive than parameter" ) } )
   public Collection<OrderUPDTO> readOrdersForMoreExpensiveProductsThan( @PathVariable BigDecimal value )
   {
      return orderUPService.readOrdersForMoreExpensiveProductsThan( value.doubleValue() ).stream().map(
            orderUPDTOConvertor::toDTO ).toList();
   }
}