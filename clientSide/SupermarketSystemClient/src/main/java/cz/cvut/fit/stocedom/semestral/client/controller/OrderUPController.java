package cz.cvut.fit.stocedom.semestral.client.controller;

import cz.cvut.fit.stocedom.semestral.client.dto.OrderUPDTO;
import cz.cvut.fit.stocedom.semestral.client.service.OrderUPService;
import cz.cvut.fit.stocedom.semestral.client.service.UserService;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;
import java.util.Optional;

@Controller
@RequestMapping( "/order" )
public class OrderUPController
{
   private OrderUPService orderUPService;
   private UserService userService;

   public OrderUPController( OrderUPService orderUPService, UserService userService )
   {
      this.orderUPService = orderUPService;
      this.userService = userService;
   }

   @GetMapping
   public String listAll( Model model )
   {
      model.addAttribute( "allOrders", orderUPService.readAll() );
      return "order";
   }

   @GetMapping( "/byUser/{id}" )
   public String listAllByUser( @PathVariable String id, Model model )
   {
      model.addAttribute( "allOrdersByUser", orderUPService.ordersByUser( id ) );
      return "order";
   }

   @GetMapping( "/list" )
   public String listOrders( @RequestParam( name = "userId", required = false ) String userId,
                             @RequestParam( name = "productId", required = false ) String productId,
                             @RequestParam(name = "minTotalPrice", required = false) BigDecimal minTotalPrice,
                             @RequestParam(name = "minProductPrice", required = false) BigDecimal minProductPrice,
                             Model model )
   {
      if( userId != null )
      {
         model.addAttribute( "allOrdersList", orderUPService.ordersByUser( userId ) );
      }
      else if( productId != null )
      {
         model.addAttribute( "allOrdersList", orderUPService.ordersForProduct( productId ) );
      }
      else if( minTotalPrice != null )
      {
         model.addAttribute("allOrdersList", orderUPService.ordersMoreExpensiveThan( minTotalPrice ) );
      }
      else if( minProductPrice != null )
      {
         model.addAttribute("allOrdersList", orderUPService.ordersForProductMoreExpensiveThan( minProductPrice ) );
      }
      else
      {
         model.addAttribute( "errorMessage", "Error when listing orders" );
      }

      return "orderlist";
   }

   @GetMapping( "/add" )
   public String showAddOrderForm( @RequestParam String productId, Model model )
   {
      OrderUPDTO order = new OrderUPDTO();
      order.setOrderedProduct( productId );
      model.addAttribute( "order", order );
      model.addAttribute("allUsers", userService.readAll());
      return "addorder";
   }

   @PostMapping( "/add" )
   public String addOrder( @ModelAttribute( "order" ) OrderUPDTO order, Model model )
   {
      try
      {
         orderUPService.create( order );
         return "redirect:/order";
      }
      catch( HttpClientErrorException.Conflict e )
      {
         model.addAttribute( "errorMessage", "Order already exists" );
      }
      catch( HttpClientErrorException.BadRequest e )
      {
         model.addAttribute( "errorMessage", "Invalid order data" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Order contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @GetMapping( "/edit/{id}" )
   public String showEditOrderForm( @PathVariable Long id, Model model )
   {
      Optional<OrderUPDTO> orderUPDTO = orderUPService.readById( id );

      if( orderUPDTO.isPresent() )
      {
         model.addAttribute( "order", orderUPDTO.get() );
         return "editorder";
      }
      else
      {
         model.addAttribute( "errorMessage", "Order not found" );
         return "operror";
      }
   }

   @PostMapping( "/edit/{id}" )
   public String editOrder( @PathVariable Long id, @ModelAttribute( "order" ) OrderUPDTO order, Model model )
   {
      try
      {
         orderUPService.update( id, order );
         return "redirect:/order";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Updated order not found" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Updated order contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @PostMapping( "/delete/{id}" )
   public String deleteUser( @PathVariable Long id, Model model )
   {
      orderUPService.delete( id );
      return "redirect:/order";
   }
}
