package cz.cvut.fit.stocedom.supermarket.service;

import cz.cvut.fit.stocedom.supermarket.entities.Category;
import cz.cvut.fit.stocedom.supermarket.entities.Product;

import java.util.Collection;

public interface CategoryService extends CrudService<Category, String>
{
   public Collection<Product> readAllProductsInCategory( String category );

}
