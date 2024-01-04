package cz.cvut.fit.stocedom.tjv.semestral.unit;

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
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

@SpringBootTest
@ActiveProfiles("test")
public class CategoryAndProductServiceUnitTest
{
   @Autowired
   ProductService productService;
   @Autowired
   CategoryService categoryService;
   @MockBean
   CategoryRepository categoryRepository;
   @MockBean
   ProductRepository productRepository;

   Product prod1;
   Product prod2;
   Product prod3;
   Category cat1;
   Category cat2;
   Category cat3;

   @BeforeEach
   void initData()
   {
      prod1 = new Product( "Yogurt", 30D, "Kc", "Ks", "Activia" );
      prod2 = new Product( "Banana", 14D, "Kc", "Kg", "Africa" );
      prod3 = new Product( "Kiwi", 2D, "Eur", "Kg", "Africa" );
      cat1 = new Category( "Milk products" );
      cat2 = new Category( "Yogurts" );
      cat3 = new Category( "Exotic fruit" );
      prod1.getProductCategories().add( cat1 );
   }

   @Test
   void missingCategory()
   {
      Mockito.when( categoryRepository.findById( cat1.getId() ) ).thenReturn( Optional.empty() );
      Mockito.when( productRepository.findById( prod1.getId() ) ).thenReturn( Optional.of( prod1 ) );

      Assertions.assertThrows( IllegalArgumentException.class,
            ()->productService.addToCategory( prod1.getProductName(), cat1.getCategoryName() ) );

      Mockito.verify( productRepository, Mockito.never() ).save( Mockito.any() );
      Mockito.verify( categoryRepository, Mockito.never() ).save( Mockito.any() );
   }

   @Test
   void missingProduct()
   {
      Mockito.when( categoryRepository.findById( cat1.getId() ) ).thenReturn( Optional.of( cat1 ) );
      Mockito.when( productRepository.findById( prod1.getId() ) ).thenReturn( Optional.empty() );

      Assertions.assertThrows( IllegalArgumentException.class,
            ()->productService.addToCategory( prod1.getProductName(), cat1.getCategoryName() ) );

      Mockito.verify( productRepository, Mockito.never() ).save( Mockito.any() );
      Mockito.verify( categoryRepository, Mockito.never() ).save( Mockito.any() );
   }

   @Test
   void productAlreadyInCategory()
   {
      Mockito.when( categoryRepository.findById( cat1.getId() ) ).thenReturn( Optional.of( cat1 ) );
      Mockito.when( productRepository.findById( prod1.getId() ) ).thenReturn( Optional.of( prod1 ) );

      Assertions.assertThrows( ProductAlreadyInCategory.class, ()->productService.addToCategory( prod1.getId(), cat1.getId() ) );

      Mockito.verify( productRepository, Mockito.never() ).save( Mockito.any() );
      Mockito.verify( categoryRepository, Mockito.never() ).save( Mockito.any() );
   }

   @Test
   void addProductToCategory()
   {
      Mockito.when( categoryRepository.findById( cat2.getId() ) ).thenReturn( Optional.of( cat2 ) );
      Mockito.when( productRepository.findById( prod1.getId() ) ).thenReturn( Optional.of( prod1 ) );

      productService.addToCategory( prod1.getId(), cat2.getId() );

      Assertions.assertTrue( prod1.getProductCategories().contains( cat2 ) );
      Assertions.assertTrue( cat2.getProductsInCategory().contains( prod1 ) );

      Mockito.verify( productRepository, Mockito.times( 1 ) ).save( prod1 );
      Mockito.verify( categoryRepository, Mockito.times( 1 ) ).save( cat2 );
   }
}
