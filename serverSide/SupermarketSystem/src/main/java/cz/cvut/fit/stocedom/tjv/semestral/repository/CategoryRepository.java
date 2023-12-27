package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface CategoryRepository extends CrudRepository<Category, String>
{
   @Query( "SELECT c.productsInCategory FROM Category c WHERE c.categoryName = :categoryName" )
   Collection<Product> findProductsInCategoryByCategoryName( @Param( "categoryName" ) String categoryName );
}
