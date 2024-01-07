package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.api_client.ProductClient;
import cz.cvut.fit.stocedom.semestral.client.dto.CategoryDTO;
import cz.cvut.fit.stocedom.semestral.client.dto.ProductDTO;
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
