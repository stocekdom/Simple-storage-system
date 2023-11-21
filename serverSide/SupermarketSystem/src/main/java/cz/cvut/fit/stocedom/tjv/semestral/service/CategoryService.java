package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;

import java.util.Collection;

public interface CategoryService extends CrudService<Category, String>
{
   public Collection<String> readAllProductsInCategory( String category );

}
