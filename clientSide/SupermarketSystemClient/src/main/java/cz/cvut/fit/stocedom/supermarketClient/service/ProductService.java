package cz.cvut.fit.stocedom.supermarketClient.service;

import cz.cvut.fit.stocedom.supermarketClient.api_client.CrudClient;
import cz.cvut.fit.stocedom.supermarketClient.api_client.ProductClient;
import cz.cvut.fit.stocedom.supermarketClient.dto.CategoryDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.ProductDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService extends CrudServiceImpl<ProductDTO, String>
{
   ProductClient productClient;

   public ProductService( ProductClient productClient )
   {
      this.productClient = productClient;
   }

   public void addToCategory( String id, String category )
   {
      productClient.addToCategory( id, category );
   }

   public void removeFromCategory( String id, String category )
   {
      productClient.removeFromCategory( id, category );
   }

   public List<CategoryDTO> showCategories( String product )
   {
      return productClient.showCategories( product );
   }

   @Override
   protected CrudClient getClient()
   {
      return productClient;
   }
}
