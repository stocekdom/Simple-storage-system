package cz.cvut.fit.stocedom.supermarketClient.api_client;

import cz.cvut.fit.stocedom.supermarketClient.dto.CategoryDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class CategoryClient implements CrudClient<CategoryDTO, String>
{
   private final String baseUrl;
   private RestClient categoryRestClient;

   public CategoryClient( @Value( "${api.url}" ) String baseUrl )
   {
      this.baseUrl = baseUrl;
      categoryRestClient = RestClient.create( baseUrl + "/category" );
   }

   @Override
   public List<CategoryDTO> readAll()
   {
      return Arrays.asList(
            categoryRestClient.get().accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( CategoryDTO[].class ).getBody()
      );
   }

   @Override
   public Optional<CategoryDTO> findById( String id )
   {
      try
      {
         return Optional.of( categoryRestClient.get().uri( "/" + id ).retrieve().toEntity( CategoryDTO.class ).getBody() );
      }
      catch( HttpClientErrorException.NotFound e )
      {
         return Optional.empty();
      }
   }

   @Override
   public void create( CategoryDTO data ) throws HttpClientErrorException.Conflict, HttpClientErrorException.BadRequest
   {
      categoryRestClient.post().accept( MediaType.APPLICATION_JSON ).contentType( MediaType.APPLICATION_JSON ).
            body( data ).retrieve().toBodilessEntity();
   }

   @Override
   public void update( String id, CategoryDTO data ) throws HttpClientErrorException.NotFound
   {
      categoryRestClient.put().uri( "/" + id ).contentType( MediaType.APPLICATION_JSON ).body(
            data ).retrieve().toBodilessEntity();
   }

   @Override
   public void delete( String id )
   {
      categoryRestClient.delete().uri( "/" + id ).retrieve().toBodilessEntity();
   }

   public List<ProductDTO> showProducts( String id ) throws HttpClientErrorException.NotFound
   {
      return Arrays.asList(
            categoryRestClient.get().uri( "/" + id + "/products" ).accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( ProductDTO[].class ).getBody()
      );
   }
}
