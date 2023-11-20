package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;

@Service
public class ProductServiceImpl extends CrudServiceImpl<Product, String> implements ProductService
{
   private ProductRepository productRepository;
   private CategoryRepository categoryRepository;

   public ProductServiceImpl( ProductRepository productRepository, CategoryRepository categoryRepository )
   {
      this.productRepository = productRepository;
      this.categoryRepository = categoryRepository;
   }

   // TODO ask if transactional is better than method in repo
   @Transactional
   public void addToCategory( String product, String category ) throws IllegalArgumentException
   {
      Optional<Product> optProduct = productRepository.findById( product );
      Optional<Category> optCategory = categoryRepository.findById( category );

      if( optCategory.isEmpty() )
      {
         throw new IllegalArgumentException( "Category " + category + " is not in the database" );
      }

      if( optProduct.isEmpty() )
      {
         throw new IllegalArgumentException( "Product " + product + " is not in the database" );
      }

      Product realProduct = optProduct.get();
      Category realCategory = optCategory.get();

      if( optProduct.get().getProductCategories().contains( realCategory ) )
      {
         throw new ProductAlreadyInCategory(
               "Product " + realProduct.getId() + " is already in category " + realCategory.getId() );
      }

      realProduct.getProductCategories().add( realCategory );
      realCategory.getProductsInCategory().add( realProduct );

      productRepository.save( realProduct );
      categoryRepository.save( realCategory );

   }

   @Transactional
   public Collection<String> readAllCategories( String product )
   {
      Optional<Product> optProduct = productRepository.findById( product );

      if( optProduct.isEmpty() )
      {
         throw new IllegalArgumentException( "Product " + product + " is not in the database" );
      }

      Collection<String> result = new HashSet<>();
      Collection<Category> source = optProduct.get().getProductCategories();

      for( Category category : source )
      {
         result.add( category.getId() );
      }

      return result;
   }

   @Override
   protected CrudRepository<Product, String> getRepository()
   {
      return this.productRepository;
   }
}
