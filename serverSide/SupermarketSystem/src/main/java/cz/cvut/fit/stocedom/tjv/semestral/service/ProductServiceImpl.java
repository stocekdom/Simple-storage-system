package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class ProductServiceImpl extends CrudServiceImpl<Product, String> implements ProductService
{
   private ProductRepository productRepository;
   private CategoryRepository categoryRepository;

   private Product getProductHelper( String product )
   {
      Optional<Product> optProduct = productRepository.findById( product );

      if( optProduct.isEmpty() )
      {
         throw new IllegalArgumentException( "Product " + product + " is not in the database" );
      }

      return optProduct.get();
   }

   private Category getCategoryHelper( String category )
   {
      Optional<Category> optCategory = categoryRepository.findById( category );

      if( optCategory.isEmpty() )
      {
         throw new IllegalArgumentException( "Category " + category + " is not in the database" );
      }

      return optCategory.get();
   }

   public ProductServiceImpl( ProductRepository productRepository, CategoryRepository categoryRepository )
   {
      this.productRepository = productRepository;
      this.categoryRepository = categoryRepository;
   }

   @Transactional
   public void addToCategory( String product, String category ) throws IllegalArgumentException, ProductAlreadyInCategory
   {
      Category realCategory = getCategoryHelper( category );
      Product realProduct = getProductHelper( product );

      if( realProduct.getProductCategories().contains( realCategory ) )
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
   public void removeFromCategory( String product, String category )
   {
      Category realCategory = getCategoryHelper( category );
      Product realProduct = getProductHelper( product );

      if( !realProduct.getProductCategories().contains( realCategory ) )
      {
         throw new ProductNotInCategory(
               "Product " + realProduct.getId() + " is not in category " + realCategory.getId() );
      }

      realProduct.getProductCategories().remove( realCategory );
      realCategory.getProductsInCategory().remove( realProduct );

      productRepository.save( realProduct );
      categoryRepository.save( realCategory );
   }

   public Collection<Category> readAllProductCategories( String product ) throws IllegalArgumentException
   {
      Product prod = getProductHelper( product );

      return productRepository.findProductCategoriesByProductName( product );
   }

   @Override
   protected JpaRepository<Product, String> getRepository()
   {
      return this.productRepository;
   }
}
