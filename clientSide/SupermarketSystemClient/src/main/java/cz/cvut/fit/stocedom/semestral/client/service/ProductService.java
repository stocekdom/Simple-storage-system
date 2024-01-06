package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.api_client.ProductClient;
import cz.cvut.fit.stocedom.semestral.client.dto.ProductDTO;
import org.springframework.stereotype.Service;

@Service
public class ProductService extends CrudServiceImpl<ProductDTO, String>
{
   ProductClient productClient;

   public ProductService( ProductClient productClient )
   {
      this.productClient = productClient;
   }

   @Override
   protected CrudClient getClient()
   {
      return productClient;
   }
}
