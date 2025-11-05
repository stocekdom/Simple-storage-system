package cz.cvut.fit.stocedom.supermarketClient.service;

import cz.cvut.fit.stocedom.supermarketClient.api_client.CrudClient;
import cz.cvut.fit.stocedom.supermarketClient.dto.UserDTO;
import cz.cvut.fit.stocedom.supermarketClient.api_client.UserClient;
import org.springframework.stereotype.Service;

@Service
public class UserService extends CrudServiceImpl<UserDTO, String>
{
   private final UserClient userClient;

   public UserService( UserClient userClient )
   {
      this.userClient = userClient;
   }

   @Override
   protected CrudClient getClient()
   {
      return userClient;
   }
}
