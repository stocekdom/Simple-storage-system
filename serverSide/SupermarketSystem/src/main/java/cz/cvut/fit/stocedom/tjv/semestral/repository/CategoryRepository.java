package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface CategoryRepository extends CrudRepository<Category, String>
{
   @Query( "SELECT p.productName FROM Category c JOIN c.productsInCategory p WHERE c.categoryName = :categoryName" )
   Collection<String> findProductsInCategoryByCategoryName( @Param( "categoryName" ) String categoryName );
}
