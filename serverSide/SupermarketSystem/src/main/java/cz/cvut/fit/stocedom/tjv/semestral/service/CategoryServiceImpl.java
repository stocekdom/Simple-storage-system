package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends CrudServiceImpl<Category, String> implements CategoryService
{
   CategoryRepository categoryRepository;

   public CategoryServiceImpl( CategoryRepository categoryRepository )
   {
      this.categoryRepository = categoryRepository;
   }

   @Override
   protected CrudRepository<Category, String> getRepository()
   {
      return categoryRepository;
   }
}
