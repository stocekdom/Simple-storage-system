package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends CrudRepository<Category, String>
{
}
