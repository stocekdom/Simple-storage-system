package cz.cvut.fit.stocedom.tjv.semestral.controller.converter;

import cz.cvut.fit.stocedom.tjv.semestral.controller.DTOIllegalArgumentException;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.ProductDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.service.CategoryService;
import cz.cvut.fit.stocedom.tjv.semestral.service.OrderUPService;
import org.springframework.stereotype.Component;

@Component
public class ProductDTOConvertor implements DTOConvertor<ProductDTO, Product>
{
   private final OrderUPService orderUPService;
   private final CategoryService categoryService;

   public ProductDTOConvertor( OrderUPService orderUPService, CategoryService categoryService )
   {
      this.orderUPService = orderUPService;
      this.categoryService = categoryService;
   }

   @Override
   public ProductDTO toDTO( Product product )
   {
      return new ProductDTO(
            product.getProductName(),
            product.getPricePerUnitType(),
            product.getCurrency(),
            product.getUnitType(),
            product.getManufacturer(),
            product.getProductCategories() == null ? null : product.getProductCategories().stream().map(
                  Category::getId ).toList(),
            product.getOrdersForProduct() == null ? null : product.getOrdersForProduct().stream().map( OrderUP::getId ).toList()
      );
   }

   @Override
   public Product toEntity( ProductDTO productDTO ) throws DTOIllegalArgumentException
   {
      return new Product(
            productDTO.getProductName(),
            productDTO.getPricePerUnitType(),
            productDTO.getCurrency(),
            productDTO.getUnitType(),
            productDTO.getManufacturer(),
            productDTO.getProductCategories() == null ? null : productDTO.getProductCategories().stream().map(
                  categoryService::readById ).map( ( cat )->cat.orElseThrow(
                  ()->new DTOIllegalArgumentException( "Received list contains category that doesn't exist" ) ) ).toList(),
            productDTO.getOrdersForProduct() == null ? null : productDTO.getOrdersForProduct().stream().map(
                  orderUPService::readById ).map( ( order )->order.orElseThrow(
                  ()->new IllegalArgumentException( "Received list contains order that doesn't exist" ) ) ).toList()
      );
   }
}
