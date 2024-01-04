package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class CategoryServiceImpl extends CrudServiceImpl<Category, String> implements CategoryService
{
   CategoryRepository categoryRepository;

   public CategoryServiceImpl( CategoryRepository categoryRepository )
   {
      this.categoryRepository = categoryRepository;
   }

   @Override
   public Collection<Product> readAllProductsInCategory( String category ) throws IllegalArgumentException
   {
      Optional<Category> optCategory = categoryRepository.findById( category );

      if( optCategory.isEmpty() )
      {
         throw new IllegalArgumentException( "Category " + category + " is not in the database" );
      }

      return categoryRepository.findProductsInCategoryByCategoryName( category );
   }

   @Override
   protected JpaRepository<Category, String> getRepository()
   {
      return categoryRepository;
   }
}
