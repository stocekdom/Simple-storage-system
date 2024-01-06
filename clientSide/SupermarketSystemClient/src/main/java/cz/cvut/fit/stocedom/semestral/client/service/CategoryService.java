package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CategoryClient;
import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;
import cz.cvut.fit.stocedom.semestral.client.dto.CategoryDTO;
import org.springframework.stereotype.Service;

@Service
public class CategoryService extends CrudServiceImpl<CategoryDTO, String>
{
   CategoryClient categoryClient;

   public CategoryService( CategoryClient categoryClient )
   {
      this.categoryClient = categoryClient;
   }

   @Override
   protected CrudClient getClient()
   {
      return categoryClient;
   }
}
