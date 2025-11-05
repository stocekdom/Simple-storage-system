package cz.cvut.fit.stocedom.supermarketClient.api_client;

import cz.cvut.fit.stocedom.supermarketClient.dto.CategoryDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.ProductDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.UserDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class ProductClient implements CrudClient<ProductDTO, String>
{
   private final String baseUrl;
   private RestClient productRestClient;

   public ProductClient( @Value( "${api.url}" ) String baseUrl )
   {
      this.baseUrl = baseUrl;
      productRestClient = RestClient.create( baseUrl + "/product" );
   }

   @Override
   public List<ProductDTO> readAll()
   {
      return Arrays.asList(
            productRestClient.get().accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( ProductDTO[].class ).getBody()
      );
   }

   @Override
   public Optional<ProductDTO> findById( String id )
   {
      try
      {
         return Optional.of( productRestClient.get().uri( "/" + id ).retrieve().toEntity( ProductDTO.class ).getBody() );
      }
      catch( HttpClientErrorException.NotFound e )
      {
         return Optional.empty();
      }
   }

   @Override
   public void create( ProductDTO data ) throws HttpClientErrorException.Conflict, HttpClientErrorException.BadRequest
   {
      productRestClient.post().accept( MediaType.APPLICATION_JSON ).contentType( MediaType.APPLICATION_JSON ).
            body( data ).retrieve().toBodilessEntity();
   }

   @Override
   public void update( String id, ProductDTO data ) throws HttpClientErrorException.NotFound
   {
      productRestClient.put().uri( "/" + id ).contentType( MediaType.APPLICATION_JSON ).body(
            data ).retrieve().toBodilessEntity();
   }

   @Override
   public void delete( String id )
   {
      productRestClient.delete().uri( "/" + id ).retrieve().toBodilessEntity();
   }

   public void addToCategory( String product, String category ) throws HttpClientErrorException.Conflict, HttpClientErrorException.NotFound
   {
      productRestClient.post().uri( "/" + product + "/category" ).accept( MediaType.APPLICATION_JSON ).contentType(
            MediaType.APPLICATION_JSON ).body( category ).retrieve().toBodilessEntity();
   }

   public void removeFromCategory( String product, String category ) throws HttpClientErrorException.BadRequest, HttpClientErrorException.NotFound
   {
      productRestClient.delete().uri( "/" + product + "/category/" + category ).accept(
            MediaType.APPLICATION_JSON ).retrieve().toBodilessEntity();
   }

   public List<CategoryDTO> showCategories( String product ) throws HttpClientErrorException.UnprocessableEntity, HttpClientErrorException.NotFound
   {
      return Arrays.asList(
            productRestClient.get().uri( "/" + product + "/categories" ).accept( MediaType.APPLICATION_JSON ).retrieve().
                  toEntity( CategoryDTO[].class ).getBody()
      );
   }
}
