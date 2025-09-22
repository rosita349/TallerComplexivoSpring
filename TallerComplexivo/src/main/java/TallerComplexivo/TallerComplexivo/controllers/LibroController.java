package TallerComplexivo.TallerComplexivo.controllers;

import TallerComplexivo.TallerComplexivo.models.Libro;
import TallerComplexivo.TallerComplexivo.services.CategoryService;
import TallerComplexivo.TallerComplexivo.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.stream.Collectors;

@Controller
public class LibroController {
@Autowired
    CategoryService categoryService;
@Autowired
    LibroService libroService;

    @GetMapping("/")
    public  String home(Model model, Authentication authentication){
        // obtenemos el rol
        String role=authentication.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                                .collect(Collectors.joining(","));
        model.addAttribute("role",role);
        model.addAttribute("libros", libroService.getAllLibros());
        return  "libros/home";
    }

    @GetMapping("/agre-libro")
    public String getFormLibro(@ModelAttribute Libro libro, Model model){
        // envio a la vista de categorias
        model.addAttribute("categories", categoryService.getAllCategories());

        return "Libros/agre-libro";
    }

    @PostMapping("/agre-libro")
    public  String agreLibro(@ModelAttribute Libro libro){
        libroService.saveLibro(libro);
        return "redirect:/";

    }

    @GetMapping("/libro/edit/{id}")
    public String getFormLibroEdit(@PathVariable Long id,Model model){
        // Capturando el libro del id que coincide
        Libro libro = libroService.getLibroById(id).orElseThrow();
        model.addAttribute("libro", libro);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "libros/agre-libro";
    }

    @PostMapping("/libro/edit/{id}")
    public String updateLibro( @PathVariable  Long id, @ModelAttribute Libro libro){
        libro.setId(id);
        libroService.saveLibro(libro);
        return "redirect:/";
    }

    @PostMapping("/libro/delete/{id}")
    public  String deleteLibro(@PathVariable Long id){
        libroService.deleteLibro(id);
        return  "redirect:/";
    }


}
