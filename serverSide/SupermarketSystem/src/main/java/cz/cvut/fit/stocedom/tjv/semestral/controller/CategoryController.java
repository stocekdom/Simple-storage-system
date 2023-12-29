package cz.cvut.fit.stocedom.tjv.semestral.controller;

import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.CategoryDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.ProductDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.CategoryDTO;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.ProductDTO;
import cz.cvut.fit.stocedom.tjv.semestral.entities.Category;
import cz.cvut.fit.stocedom.tjv.semestral.service.CategoryService;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping( value = "/category", produces = MediaType.APPLICATION_JSON_VALUE )
public class CategoryController
{
   private final CategoryService categoryService;
   private final CategoryDTOConvertor categoryDTOConvertor;
   private final ProductDTOConvertor productDTOConvertor;

   public CategoryController( CategoryService categoryService, CategoryDTOConvertor categoryDTOConvertor,
                              ProductDTOConvertor productDTOConvertor )
   {
      this.categoryService = categoryService;
      this.categoryDTOConvertor = categoryDTOConvertor;
      this.productDTOConvertor = productDTOConvertor;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate category name" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field" ),
         @ApiResponse( responseCode = "200", description = "Category created successfully" ) } )
   public CategoryDTO create( @RequestBody CategoryDTO cat )
   {
      try
      {
         return categoryDTOConvertor.toDTO( categoryService.create( categoryDTOConvertor.toEntity( cat ) ) );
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

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Category not found" ),
         @ApiResponse( responseCode = "200", description = "Category updated successfully" ) } )
   public void update( @PathVariable String id, @RequestBody CategoryDTO cat )
   {
      try
      {
         categoryService.update( id, categoryDTOConvertor.toEntity( cat ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }

   @DeleteMapping( "/{id}" )
   @ResponseStatus( HttpStatus.NO_CONTENT )
   public void deleteById( @PathVariable( "id" ) String categoryName )
   {
      categoryService.deleteById( categoryName );
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Category not found" ),
         @ApiResponse( responseCode = "200", description = "Category found successfully" ) } )
   public CategoryDTO readCategory( @PathVariable( "id" ) String categoryName )
   {
      Optional<Category> cat = categoryService.readById( categoryName );

      if( cat.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return categoryDTOConvertor.toDTO( cat.get() );
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all categories" ) } )
   public List<CategoryDTO> readAllCategories()
   {
      return categoryService.readAll().stream().map( categoryDTOConvertor::toDTO ).toList();
   }

   @GetMapping( "/{id}/products" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "Category not found" ),
         @ApiResponse( responseCode = "200", description = "Categories found successfully" ) } )
   public Collection<ProductDTO> readProductsInCategory( @PathVariable( "id" ) String categoryName )
   {
      try
      {
         return categoryService.readAllProductsInCategory( categoryName ).stream().map( productDTOConvertor::toDTO ).toList();
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }
}
