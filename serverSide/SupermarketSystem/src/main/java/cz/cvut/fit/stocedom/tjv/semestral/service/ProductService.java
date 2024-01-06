package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;

import java.util.Collection;

public interface ProductService extends CrudService<Product, String>
{
   public void addToCategory( String product, String category );
   public void removeFromCategory( String product, String category );
   public Collection<Category> readAllProductCategories( String product );
}
