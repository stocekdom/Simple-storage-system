package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CategoryClient;
import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.dto.CategoryDTO;
import cz.cvut.fit.stocedom.semestral.client.dto.ProductDTO;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CategoryService extends CrudServiceImpl<CategoryDTO, String>
{
   CategoryClient categoryClient;

   public CategoryService( CategoryClient categoryClient )
   {
      this.categoryClient = categoryClient;
   }

   public Collection<ProductDTO> showProducts( String id )
   {
      return categoryClient.showProducts( id );
   }

   @Override
   protected CrudClient getClient()
   {
      return categoryClient;
   }
}
