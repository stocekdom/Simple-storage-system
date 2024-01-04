package cz.cvut.fit.stocedom.tjv.semestral.unit;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CategoryRepository;
import cz.cvut.fit.stocedom.tjv.semestral.service.CategoryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class CategoryServiceUnitTest
{
   @Autowired
   CategoryService categoryService;
   @MockBean
   CategoryRepository categoryRepository;
   Product prod1;
   Product prod2;
   Category cat1;

   @BeforeEach
   void initData()
   {
      prod1 = new Product( "Yogurt", 30D, "Kc", "Ks", "Yogobela" );
      prod2 = new Product( "Fat milk", 20D, "Kc", "Ks", "Madeta" );
      cat1 = new Category( "Milk products" );
      cat1.getProductsInCategory().add( prod1 );
      cat1.getProductsInCategory().add( prod2 );
   }

   @Test
   void invalidCategoryId()
   {
      Mockito.when( categoryRepository.findById( cat1.getId() ) ).thenReturn( Optional.empty() );

      Assertions.assertThrows( IllegalArgumentException.class, ()->categoryService.readAllProductsInCategory( cat1.getId() ) );

      Mockito.verify( categoryRepository, Mockito.never() ).findProductsInCategoryByCategoryName( Mockito.any() );
   }

   @Test
   void productsInCategory()
   {
      Collection<Product> expected = List.of( prod1, prod2 );
      Mockito.when( categoryRepository.findById( cat1.getId() ) ).thenReturn( Optional.of( cat1 ) );
      Mockito.when( categoryRepository.findProductsInCategoryByCategoryName( cat1.getId() ) ).thenReturn( expected );

      Assertions.assertEquals( expected, categoryService.readAllProductsInCategory( cat1.getId() ) );
      Mockito.verify( categoryRepository, Mockito.times( 1 ) ).findProductsInCategoryByCategoryName( cat1.getId() );
   }
}
