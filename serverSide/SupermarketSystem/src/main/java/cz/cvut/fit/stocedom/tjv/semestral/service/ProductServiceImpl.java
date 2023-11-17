package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.repository.ProductRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl extends CrudServiceImpl<Product, String> implements ProductService
{
   private ProductRepository productRepository;

   public ProductServiceImpl( ProductRepository productRepository )
   {
      this.productRepository = productRepository;
   }

   @Override
   protected CrudRepository<Product, String> getRepository()
   {
      return this.productRepository;
   }
}
