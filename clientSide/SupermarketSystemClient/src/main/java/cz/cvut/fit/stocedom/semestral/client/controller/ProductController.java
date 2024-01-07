package cz.cvut.fit.stocedom.semestral.client.controller;

import cz.cvut.fit.stocedom.semestral.client.dto.CategoryDTO;
import cz.cvut.fit.stocedom.semestral.client.dto.ProductDTO;
import cz.cvut.fit.stocedom.semestral.client.service.CategoryService;
import cz.cvut.fit.stocedom.semestral.client.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping( "/product" )
public class ProductController
{
   private ProductService productService;
   private CategoryService categoryService;

   public ProductController( ProductService productService, CategoryService categoryService )
   {
      this.productService = productService;
      this.categoryService = categoryService;
   }

   @GetMapping
   public String listAll( Model model )
   {
      model.addAttribute( "allProducts", productService.readAll() );
      return "product";
   }

   @GetMapping( "/add" )
   public String showAddProductForm( Model model )
   {
      model.addAttribute( "product", new ProductDTO() );
      return "addproduct";
   }

   @PostMapping( "/add" )
   public String addProduct( @ModelAttribute( "product" ) ProductDTO product, Model model )
   {
      try
      {
         productService.create( product );
         return "redirect:/product";
      }
      catch( HttpClientErrorException.Conflict e )
      {
         model.addAttribute( "errorMessage", "{Product already exists" );
      }
      catch( HttpClientErrorException.BadRequest e )
      {
         model.addAttribute( "errorMessage", "Invalid product data" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Product contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @GetMapping( "/edit/{id}" )
   public String showEditProductForm( @PathVariable String id, Model model )
   {
      Optional<ProductDTO> productDTO = productService.readById( id );

      if( productDTO.isPresent() )
      {
         model.addAttribute( "product", productDTO.get() );
         return "editproduct";
      }
      else
      {
         model.addAttribute( "errorMessage", "Product not found" );
         return "operror";
      }
   }

   @PostMapping( "/edit/{id}" )
   public String editProduct( @PathVariable String id, @ModelAttribute( "product" ) ProductDTO product, Model model )
   {
      try
      {
         productService.update( id, product );
         return "redirect:/product";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Updated product not found" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute( "errorMessage", "Updated product contains bonds to entities that dont exist" );
      }

      return "operror";
   }

   @PostMapping( "/delete/{id}" )
   public String deleteProduct( @PathVariable String id, Model model )
   {
      productService.delete( id );
      return "redirect:/product";
   }

   @GetMapping( "/list/{id}" )
   public String listProductCategories( @PathVariable String id, Model model )
   {
      model.addAttribute( "allProductCategories", productService.showCategories( id ) );
      return "categorylist";
   }

   @GetMapping( "/{id}/category" )
   public String addToCategoryForm( @PathVariable String id, Model model )
   {
      List<CategoryDTO> categories = categoryService.readAll();
      model.addAttribute("productId", id );
      model.addAttribute( "categories", categories );
      return "selectcategory";
   }

   @PostMapping( "/{id}/category" )
   public String addToCategory( @PathVariable String id, @RequestParam String categoryId, Model model )
   {
      System.out.println(id);
      try
      {
         productService.addToCategory( id, categoryId );
         return "redirect:/product";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Product or category not found" );
      }
      catch( HttpClientErrorException.Conflict e )
      {
         model.addAttribute( "errorMessage", "Product is already in category" );
      }

      return "operror";
   }

   @GetMapping( "/{id}/removecategory" )
   public String removeFromCategoryForm( @PathVariable String id, Model model )
   {
      List<CategoryDTO> categories = productService.showCategories( id );
      model.addAttribute("productId", id );
      model.addAttribute( "categories", categories );
      return "selectcategorytodelete";
   }

   @PostMapping( "/{id}/removecategory" )
   public String removeFromCategory( @PathVariable String id, @RequestParam String categoryId, Model model )
   {
      try
      {
         productService.removeFromCategory( id, categoryId );
         return "redirect:/product";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Product or category not found" );
      }
      catch( HttpClientErrorException.BadRequest e )
      {
         model.addAttribute( "errorMessage", "Product is not in category" );
      }

      return "operror";
   }
}
