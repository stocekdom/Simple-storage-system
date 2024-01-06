package cz.cvut.fit.stocedom.semestral.client.api_client;

import cz.cvut.fit.stocedom.semestral.client.dto.UserDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class UserClient implements CrudClient<UserDTO, String>
{
   private final String baseUrl;
   private RestClient userRestClient;

   public UserClient( @Value( "${api.url}" ) String baseUrl )
   {
      this.baseUrl = baseUrl;
      userRestClient = RestClient.create( baseUrl + "/user" );
   }

   @Override
   public List<UserDTO> readAll()
   {
      return Arrays.asList(
            userRestClient.get().accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( UserDTO[].class ).getBody()
      );
   }

   @Override
   public Optional<UserDTO> findById( String id )
   {
      try
      {
         return Optional.of( userRestClient.get().uri( "/" + id ).retrieve().toEntity( UserDTO.class ).getBody() );
      }
      catch( HttpClientErrorException.NotFound e )
      {
         return Optional.empty();
      }
   }

   @Override
   public void create( UserDTO data ) throws HttpClientErrorException.Conflict, HttpClientErrorException.BadRequest
   {
      userRestClient.post().accept( MediaType.APPLICATION_JSON ).contentType( MediaType.APPLICATION_JSON ).
            body( data ).retrieve().toBodilessEntity();
   }

   @Override
   public void update( String id, UserDTO data ) throws HttpClientErrorException.NotFound
   {
      userRestClient.put().uri( "/" + id ).contentType( MediaType.APPLICATION_JSON ).body(
            data ).retrieve().toBodilessEntity();
   }

   @Override
   public void delete( String id )
   {
      userRestClient.delete().uri( "/" + id ).retrieve().toBodilessEntity();
   }
}
