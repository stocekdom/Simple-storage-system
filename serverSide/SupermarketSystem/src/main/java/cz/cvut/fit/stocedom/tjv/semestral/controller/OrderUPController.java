package cz.cvut.fit.stocedom.tjv.semestral.controller;


import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

public class OrderUPController
{
   private final OrderUPService orderUPService;

   public OrderUPController( OrderUPService orderUPService )
   {
      this.orderUPService = orderUPService;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate order id" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field" ),
         @ApiResponse( responseCode = "200", description = "Order created successfully" ) } )
   public OrderUP create( @RequestBody OrderUP order )
   {
      try
      {
         return orderUPService.create( order );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
      catch( NullArgumentEntered e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
   }

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Order not found" ),
         @ApiResponse( responseCode = "200", description = "Order updated successfully" ) } )
   public void update( @PathVariable Long id, @RequestBody OrderUP order )
   {
      try
      {
         orderUPService.update( id, order );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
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
   public OrderUP readOrderUP( @PathVariable( "id" ) Long orderId )
   {
      Optional<OrderUP> order = orderUPService.readById( orderId );

      if( order.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return order.get();
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all orders" ) } )
   public Iterable<OrderUP> readAllOrders()
   {
      return orderUPService.readAll();
   }

   @GetMapping( "/byUser/{id}" )
   public Collection<OrderUP> readOrdersByUser( @PathVariable String id )
   {
      return orderUPService.readOrdersByUser( id );
   }

   @GetMapping( "/forProduct/{id}" )
   public Collection<OrderUP> readOrdersForProduct( @PathVariable String id )
   {
      return orderUPService.readOrdersForProduct( id );
   }


}
