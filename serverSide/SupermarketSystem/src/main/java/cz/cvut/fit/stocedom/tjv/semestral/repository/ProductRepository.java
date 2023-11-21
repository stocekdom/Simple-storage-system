package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

//@Repository
public interface ProductRepository extends CrudRepository<Product, String>
{
   @Query( "SELECT c.categoryName FROM Product p JOIN p.productCategories c WHERE p.productName = :productName" )
   Collection<String> findProductCategoriesByProductName( @Param( "productName" ) String productName );
}
