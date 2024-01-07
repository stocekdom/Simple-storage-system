package cz.cvut.fit.stocedom.tjv.semestral.controller;

import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.CategoryDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.ProductDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.CategoryDTO;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.ProductDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductAlreadyInCategory;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductNotInCategory;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

@RestController
@RequestMapping( value = "/product", produces = MediaType.APPLICATION_JSON_VALUE )
public class ProductController
{
   private final ProductService productService;
   private final ProductDTOConvertor productDTOConvertor;
   private final CategoryDTOConvertor categoryDTOConvertor;

   public ProductController( ProductService productService, ProductDTOConvertor productDTOConvertor,
                             CategoryDTOConvertor categoryDTOConvertor )
   {
      this.productService = productService;
      this.productDTOConvertor = productDTOConvertor;
      this.categoryDTOConvertor = categoryDTOConvertor;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate product name" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field" ),
         @ApiResponse( responseCode = "200", description = "Product created successfully" ),
         @ApiResponse( responseCode = "422", description = "Received entity contains ID's that are not in the database" ) } )
   public ProductDTO create( @RequestBody ProductDTO prod )
   {
      try
      {
         return productDTOConvertor.toDTO( productService.create( productDTOConvertor.toEntity( prod ) ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
      catch( NullArgumentEntered e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
      catch( DTOIllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.UNPROCESSABLE_ENTITY );
      }
   }

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Product updated successfully" ),
         @ApiResponse( responseCode = "422", description = "Received entity contains ID's that are not in the database" ) } )
   public void update( @PathVariable String id, @RequestBody ProductDTO prod )
   {
      try
      {
         productService.update( id, productDTOConvertor.toEntity( prod ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
      catch( DTOIllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.UNPROCESSABLE_ENTITY );
      }
   }

   @PostMapping( "/{id}/category" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product or category not found" ),
         @ApiResponse( responseCode = "409", description = "Product is already in this category" ),
         @ApiResponse( responseCode = "200", description = "Product added to category successfully" ) } )
   public void addProductToCategory( @PathVariable String id, @RequestBody String categoryName )
   {
      try
      {
         productService.addToCategory( id, categoryName );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
      catch( ProductAlreadyInCategory e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
   }

   @DeleteMapping( "/{id}/category/{category}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product or category not found" ),
         @ApiResponse( responseCode = "400", description = "Product is not in this category" ),
         @ApiResponse( responseCode = "200", description = "Product removed from category successfully" ) } )
   public void removeProductFromCategory( @PathVariable String id, @PathVariable String category )
   {
      try
      {
         productService.removeFromCategory( id, category );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
      catch( ProductNotInCategory e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
   }

   @DeleteMapping( "/{id}" )
   @ResponseStatus( HttpStatus.NO_CONTENT )
   public void deleteById( @PathVariable( "id" ) String productName )
   {
      productService.deleteById( productName );
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Product found successfully" ) } )
   public ProductDTO readProduct( @PathVariable( "id" ) String productName )
   {
      Optional<Product> prod = productService.readById( productName );

      if( prod.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return productDTOConvertor.toDTO( prod.get() );
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all products" ) } )
   public Collection<ProductDTO> readAllProducts()
   {
      return productService.readAll().stream().map( productDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "/{id}/categories" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Categories found successfully" ) } )
   public Collection<CategoryDTO> readProductCategories( @PathVariable( "id" ) String productName )
   {
      try
      {
         return productService.readAllProductCategories( productName ).stream().map( categoryDTOConvertor::toDTO ).toList();
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }
}
