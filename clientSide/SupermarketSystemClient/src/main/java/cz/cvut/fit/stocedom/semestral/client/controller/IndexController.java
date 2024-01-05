package cz.cvut.fit.stocedom.semestral.client.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
//   private UserService userService;

  // public IndexController(UserService userService) {
  //    this.userService = userService;
  // }

   @GetMapping("/")
   public String showIndex() {
      return "index";
   }
}