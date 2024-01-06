package cz.cvut.fit.stocedom.tjv.semestral.controller.converter;

import cz.cvut.fit.stocedom.tjv.semestral.controller.DTOIllegalArgumentException;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.OrderUPDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import org.springframework.stereotype.Component;

@Component
public class OrderUPDTOConvertor implements DTOConvertor<OrderUPDTO, OrderUP>
{
   private final UserService userService;
   private final ProductService productService;

   public OrderUPDTOConvertor( UserService userService, ProductService productService )
   {
      this.userService = userService;
      this.productService = productService;
   }

   @Override
   public OrderUPDTO toDTO( OrderUP orderUP )
   {
      return new OrderUPDTO(
            orderUP.getOrderId(),
            orderUP.getTimeOfOrder(),
            orderUP.getAmount(),
            orderUP.getOrderedProduct().getCurrency(),
            orderUP.getOrderedProduct().getPricePerUnitType() * orderUP.getAmount(),
            orderUP.getOrderedByUser().getId(),
            orderUP.getOrderedProduct().getId()
      );
   }

   @Override
   public OrderUP toEntity( OrderUPDTO orderUPDTO ) throws DTOIllegalArgumentException
   {
      Product prod = productService.readById( orderUPDTO.getOrderedProduct() ).orElseThrow(
            ()->new DTOIllegalArgumentException( "Ordered product doesn't exist" ) );

      return new OrderUP(
            orderUPDTO.getOrderId(),
            orderUPDTO.getTimeOfOrder(),
            orderUPDTO.getAmount(),
            prod.getCurrency(),
            prod.getPricePerUnitType() * orderUPDTO.getAmount(),
            userService.readById( orderUPDTO.getOrderedByUser() ).orElseThrow(
                  ()->new DTOIllegalArgumentException( "User making this order doesn't exist" ) ),
            prod
      );
   }
}
