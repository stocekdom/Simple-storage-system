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
public class UserClient
{
   private String baseUrl;
   private RestClient userRestClient;

   public UserClient( @Value( "${api.url}" ) String baseUrl )
   {
      this.baseUrl = baseUrl;
      userRestClient = RestClient.create( baseUrl + "/user" );
   }

   public List<UserDTO> readAll()
   {
      return Arrays.asList(
            userRestClient.get().accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( UserDTO[].class ).getBody()
      );
   }

   public void create( UserDTO data )
   {
      userRestClient.post().accept( MediaType.APPLICATION_JSON ).contentType( MediaType.APPLICATION_JSON ).
            body( data ).retrieve().toBodilessEntity();
   }

   public void update( String id, UserDTO userDto )
   {
      userRestClient.put().uri( baseUrl + id ).contentType( MediaType.APPLICATION_JSON ).body( userDto ).retrieve().toBodilessEntity();
   }
}
