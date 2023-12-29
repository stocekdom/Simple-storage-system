package cz.cvut.fit.stocedom.tjv.semestral.controller.converter;

import cz.cvut.fit.stocedom.tjv.semestral.controller.DTOIllegalArgumentException;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.CategoryDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import org.springframework.stereotype.Component;

@Component
public class CategoryDTOConvertor implements DTOConvertor<CategoryDTO, Category>
{
   private final ProductService productService;

   public CategoryDTOConvertor( ProductService productService )
   {
      this.productService = productService;
   }

   @Override
   public CategoryDTO toDTO( Category category )
   {
      return new CategoryDTO(
            category.getCategoryName(),
            category.getDescription(),
            category.getProductsInCategory() == null ? null : category.getProductsInCategory().stream().map(
                  Product::getId ).toList()
      );
   }

   @Override
   public Category toEntity( CategoryDTO categoryDTO ) throws DTOIllegalArgumentException
   {
      return new Category(
            categoryDTO.getCategoryName(),
            categoryDTO.getDescription(),
            categoryDTO.getProductsInCategory() == null ? null : categoryDTO.getProductsInCategory().stream().map(
                  productService::readById ).map( ( prod )->prod.orElseThrow(
                  ()->new DTOIllegalArgumentException( "Received list contains product that doesn't exist" ) ) ).toList()
      );
   }
}
