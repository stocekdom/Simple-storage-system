package cz.cvut.fit.stocedom.supermarket.controller.converter;

import cz.cvut.fit.stocedom.supermarket.controller.DTOIllegalArgumentException;
import cz.cvut.fit.stocedom.supermarket.controller.dto.UserDTO;
import cz.cvut.fit.stocedom.supermarket.entities.OrderUP;
import cz.cvut.fit.stocedom.supermarket.entities.User;
import cz.cvut.fit.stocedom.supermarket.service.OrderUPService;
import org.springframework.stereotype.Component;

@Component
public class UserDTOConvertor implements DTOConvertor<UserDTO, User>
{
   private final OrderUPService orderUPService;

   public UserDTOConvertor( OrderUPService orderUPService )
   {
      this.orderUPService = orderUPService;
   }

   @Override
   public UserDTO toDTO( User user )
   {
      return new UserDTO(
            user.getUsername(),
            user.getFirstName(),
            user.getLastName(),
            user.getDateOfBirth(),
            user.getUserEmail(),
            user.getPhoneNumber(),
            user.getWage(),
            user.getCreatedOrders().stream().map( OrderUP::getId ).toList() );
   }

   @Override
   public User toEntity( UserDTO userDTO ) throws DTOIllegalArgumentException
   {
      return new User(
            userDTO.getUsername(),
            userDTO.getFirstName(),
            userDTO.getLastName(),
            userDTO.getDateOfBirth(),
            userDTO.getUserEmail(),
            userDTO.getPhoneNumber(),
            userDTO.getWage(),
            userDTO.getCreatedOrders().stream().map( orderUPService::readById ).map( ( order )->order.orElseThrow(
                  ()->new DTOIllegalArgumentException( "Received list contains order that doesn't exist" ) ) ).toList() );
   }
}
