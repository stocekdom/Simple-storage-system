package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;

import java.util.Collection;

public interface CategoryService extends CrudService<Category, String>
{
   public Collection<Product> readAllProductsInCategory( String category );

}
