package cz.cvut.fit.stocedom.supermarketClient.controller;

import cz.cvut.fit.stocedom.supermarketClient.dto.CategoryDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.UserDTO;
import cz.cvut.fit.stocedom.supermarketClient.service.CategoryService;
import cz.cvut.fit.stocedom.supermarketClient.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;
import java.util.Optional;

@Controller
@RequestMapping( "/category" )
public class CategoryController
{
   private CategoryService categoryService;

   public CategoryController( CategoryService categoryService )
   {
      this.categoryService = categoryService;
   }

   @GetMapping
   public String listAll( Model model )
   {
      model.addAttribute( "allCategories", categoryService.readAll() );
      return "category";
   }

   @GetMapping( "/add" )
   public String showAddCategoryForm( Model model )
   {
      model.addAttribute( "category", new CategoryDTO() );
      return "addcategory";
   }

   @PostMapping( "/add" )
   public String addCategory( @ModelAttribute( "category" ) CategoryDTO category, Model model )
   {
      try
      {
         categoryService.create( category );
         return "redirect:/category";
      }
      catch( HttpClientErrorException.Conflict e )
      {
         model.addAttribute( "errorMessage", "Category already exists" );
      }
      catch( HttpClientErrorException.BadRequest e )
      {
         model.addAttribute( "errorMessage", "Invalid category data" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Category contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @GetMapping( "/edit/{id}" )
   public String showEditCategoryForm( @PathVariable String id, Model model )
   {
      Optional<CategoryDTO> categoryDTO = categoryService.readById( id );

      if( categoryDTO.isPresent() )
      {
         model.addAttribute( "category", categoryDTO.get() );
         return "editcategory";
      }
      else
      {
         model.addAttribute( "errorMessage", "Category not found" );
         return "operror";
      }
   }

   @PostMapping( "/edit/{id}" )
   public String editCategory( @PathVariable String id, @ModelAttribute( "category" ) CategoryDTO category, Model model )
   {
      try
      {
         categoryService.update( id, category );
         return "redirect:/category";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Updated category not found" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Updated category contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @PostMapping( "/delete/{id}" )
   public String deleteCategory( @PathVariable String id, Model model )
   {
      categoryService.delete( id );
      return "redirect:/category";
   }

   @GetMapping( "/listprod/{id}" )
   public String listProductsInCategory( @PathVariable String id, Model model )
   {
      model.addAttribute( "allProductsInCategory", categoryService.showProducts( id ) );
      return "productlist";
   }

   @GetMapping( "/updateprices/{id}" )
   public String showUpdatePricesForm( @PathVariable String id, Model model )
   {
      model.addAttribute( "categoryId", id );
      return "updateprices";
   }

   @PostMapping( "/updateprices/{id}" )
   public String updatePrices( @PathVariable String id, @RequestParam BigDecimal percentage, Model model )
   {
      try
      {
         categoryService.updatePricesInCategory( id, percentage );
         return "redirect:/category";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Category not found" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Updated product contains bonds to entities that dont exist" );
      }

      return "operror";
   }

}