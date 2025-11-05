package cz.cvut.fit.stocedom.supermarket.repository;

import cz.cvut.fit.stocedom.supermarket.entities.Category;
import cz.cvut.fit.stocedom.supermarket.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

//@Repository
public interface ProductRepository extends JpaRepository<Product, String>
{
   //@Query( "SELECT c FROM Product p JOIN p.productCategories c WHERE p.productName = :productName" )
   @Query( "SELECT p.productCategories FROM Product p WHERE p.productName = :productName" )
   Collection<Category> findProductCategoriesByProductName( @Param( "productName" ) String productName );
}
