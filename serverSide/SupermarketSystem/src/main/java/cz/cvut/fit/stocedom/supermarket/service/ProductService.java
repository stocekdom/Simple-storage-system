package cz.cvut.fit.stocedom.supermarket.service;

import cz.cvut.fit.stocedom.supermarket.entities.Category;
import cz.cvut.fit.stocedom.supermarket.entities.Product;

import java.util.Collection;

public interface ProductService extends CrudService<Product, String>
{
   public void addToCategory( String product, String category );
   public void removeFromCategory( String product, String category );
   public Collection<Category> readAllProductCategories( String product );
}
