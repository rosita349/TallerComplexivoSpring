package TallerComplexivo.TallerComplexivo.controllers;

import TallerComplexivo.TallerComplexivo.models.User;
import TallerComplexivo.TallerComplexivo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class UserController {
    @Autowired
    UserService userService;

    // optenemos los html
    @GetMapping("/register")
    public String getFormRegister(@ModelAttribute User user, Authentication authentication){
        if(authentication != null && authentication.isAuthenticated()){
            return "redirect:/";
        }
        return "auth/register";
    }
    //
    @PostMapping("/register")
    public RedirectView registerUser(@ModelAttribute User user , Model model){
        try{
            this.userService.save(user); // aqui llama al guardar usuario del servicio
            return  new RedirectView("/login");
        }catch (Exception ex){
            return new RedirectView(("/register?duplicate"));
        }


    }

}
