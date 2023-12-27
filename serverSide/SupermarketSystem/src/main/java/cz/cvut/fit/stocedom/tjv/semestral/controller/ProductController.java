package cz.cvut.fit.stocedom.tjv.semestral.controller;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductAlreadyInCategory;
import cz.cvut.fit.stocedom.tjv.semestral.service.ProductService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

// TODO update return classes to DTO
@RestController
@RequestMapping( value = "/product", produces = MediaType.APPLICATION_JSON_VALUE )
public class ProductController
{
   private final ProductService productService;

   public ProductController( ProductService productService )
   {
      this.productService = productService;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate product name" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field", content = @Content ),
         @ApiResponse( responseCode = "200", description = "Product created successfully" ) } )
   public Product create( @RequestBody Product prod )
   {
      try
      {
         return productService.create( prod );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
      catch( NullArgumentEntered e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
   }

   @PostMapping( "/{id}/category" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product or category not found" ),
         @ApiResponse( responseCode = "409", description = "Product is already in this category" ),
         @ApiResponse( responseCode = "200", description = "Product added to category successfully" ) } )
   public void addCategoryToProduct( @PathVariable String id, @RequestBody String categoryName )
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

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Product updates successfully" ) } )
   public void update( @PathVariable String id, @RequestBody Product prod )
   {
      try
      {
         productService.update( id, prod );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }

   // TODO ask if delete should return 404 if user is not in database
   @DeleteMapping( "/{id}" )
   @ResponseStatus( HttpStatus.NO_CONTENT )
   public void deleteById( @PathVariable( "id" ) String productName )
   {
      productService.deleteById( productName );
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Product found successfully" ) } )
   public Product readProduct( @PathVariable( "id" ) String productName )
   {
      Optional<Product> prod = productService.readById( productName );

      if( prod.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return prod.get();
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all products" ) } )
   public Iterable<Product> readAllProducts()
   {
      return productService.readAll();
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Product not found" ),
         @ApiResponse( responseCode = "200", description = "Categories found successfully" ) } )
   public Collection<Category> readProductCategories( String productName )
   {
      try
      {
         return productService.readAllProductCategories( productName );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }
}
