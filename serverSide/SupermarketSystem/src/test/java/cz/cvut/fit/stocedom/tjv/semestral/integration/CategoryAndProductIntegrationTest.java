package cz.cvut.fit.stocedom.tjv.semestral.integration;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.ProductRepository;
import cz.cvut.fit.stocedom.tjv.semestral.service.CategoryService;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductAlreadyInCategory;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collection;
import java.util.List;

@SpringBootTest
public class CategoryAndProductIntegrationTest
{
   @Autowired
   CategoryRepository categoryRepository;
   @Autowired
   ProductRepository productRepository;
   @Autowired
   ProductService productService;
   @Autowired
   CategoryService categoryService;

   Product prod1;
   Product prod2;
   Product prod3;
   Product prod4;
   Category cat1;
   Category cat2;
   Category cat3;
   Category cat4;
   Category cat5;

   @BeforeEach
   void initData()
   {
      productRepository.deleteAll();
      categoryRepository.deleteAll();

      prod1 = new Product( "Yogurt", 30D, "Kc", "Ks", "Activia", List.of( cat1, cat2 ), List.of() );
      prod2 = new Product( "Banana", 14D, "Kc", "Kg", "Africa", List.of( cat3 ), List.of() );
      prod3 = new Product( "Kiwi", 2D, "Eur", "Kg", "Africa", List.of( cat3 ), List.of() );
      prod4 = new Product( "Dummy", 1D, "Kc", "Kg", "Dummy" );
      cat1 = new Category( "Milk products", "", List.of( prod1 ) );
      cat2 = new Category( "Yogurts", "", List.of( prod1 ) );
      cat3 = new Category( "Exotic fruit", "", List.of( prod2, prod3 ) );
      cat4 = new Category( "Fruit" );
      cat5 = new Category( "Dummy" );
      productRepository.save( prod1 );
      productRepository.save( prod2 );
      productRepository.save( prod3 );
      categoryRepository.save( cat1 );
      categoryRepository.save( cat2 );
      categoryRepository.save( cat3 );
      categoryRepository.save( cat4 );
   }

   @Test
   void addAndRead()
   {
      Category res1 = null;
      Product res2 = null;

      try
      {
         res1 = categoryService.create( cat5 );
         res2 = productService.create( prod4 );
      }
      catch( Exception e )
      {
         Assertions.fail();
      }
      finally
      {
         Assertions.assertEquals( cat5, res1 );
         Assertions.assertEquals( prod3, res2 );
      }
   }

   @Test
   void badCategoryId()
   {
      Assertions.assertThrows( IllegalArgumentException.class,
            ()->productService.addToCategory( prod1.getId(), cat1.getId() ) );
   }

   @Test
   void badProductId()
   {
      Assertions.assertThrows( IllegalArgumentException.class,
            ()->productService.addToCategory( prod1.getId(), cat1.getId() ) );
   }

   @Test
   void productAlreadyInCategory()
   {
      Assertions.assertThrows( ProductAlreadyInCategory.class, ()->productService.addToCategory( prod1.getId(), cat1.getId() ) );
   }

   @Test
   void getProductCategories()
   {
      Collection<Category> res = null;

      try
      {
         res = productService.readAllProductCategories( prod1.getId() );
      }
      catch( Exception e )
      {
         Assertions.fail();
      }
      finally
      {
         Assertions.assertEquals( List.of( cat1, cat2 ), res );
      }
   }

   @Test
   void getProductsInCategory()
   {
      Collection<Product> res = null;

      try
      {
         res = categoryService.readAllProductsInCategory( cat3.getId() );
      }
      catch( Exception e )
      {
         Assertions.fail();
      }
      finally
      {
         Assertions.assertEquals( List.of( prod2, prod3 ), res );
      }
   }

   @Test
   void addProductToCategory()
   {
      try
      {
         productService.addToCategory( prod2.getId(), cat4.getId() );
         productService.addToCategory( prod3.getId(), cat4.getId() );
      }
      catch( Exception e )
      {
         Assertions.fail();
      }

      Assertions.assertEquals( List.of( cat4, cat3 ), productService.readAllProductCategories( prod2.getId() ) );
      Assertions.assertEquals( List.of( cat4, cat3 ), productService.readAllProductCategories( prod3.getId() ) );
      Assertions.assertEquals( List.of( prod2, prod3 ), categoryService.readAllProductsInCategory( cat4.getId() ) );
   }
}