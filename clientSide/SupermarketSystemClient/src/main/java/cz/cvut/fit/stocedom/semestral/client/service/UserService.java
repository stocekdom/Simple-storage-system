package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.dto.UserDTO;
import cz.cvut.fit.stocedom.semestral.client.api_client.UserClient;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class UserService extends CrudServiceImpl<UserDTO, String>
{
   private final UserClient userClient;

   public UserService( UserClient userClient )
   {
      this.userClient = userClient;
   }

   public List<UserDTO> readOne()
   {
      return userClient.readAll();
   }

   public Collection<UserDTO> readAll()
   {
      return userClient.readAll();
   }

   public void create( UserDTO data )
   {
      userClient.create( data );
   }

   public Optional<UserDTO> readById( String id )
   {
      return userClient.findById( id );
   }

   public void update( String id, UserDTO userDto )
   {
      userClient.update( id, userDto );
   }

   public void delete( String id )
   {
      userClient.delete( id );
   }

   @Override
   protected CrudClient getClient()
   {
      return userClient;
   }
}
