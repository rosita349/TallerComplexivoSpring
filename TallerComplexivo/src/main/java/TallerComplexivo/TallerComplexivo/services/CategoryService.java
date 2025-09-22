package TallerComplexivo.TallerComplexivo.services;

import TallerComplexivo.TallerComplexivo.models.Category;
import TallerComplexivo.TallerComplexivo.repository.CategoryRepository;
import TallerComplexivo.TallerComplexivo.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;
    public List<Category> getAllCategories(){
        return categoryRepository.findAll(); // lista para las categorias
    }

}
