package TallerComplexivo.TallerComplexivo.services;

import TallerComplexivo.TallerComplexivo.models.Libro;
import TallerComplexivo.TallerComplexivo.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    LibroRepository libroRepository;

 // guardar libros
    public Libro saveLibro(Libro libro){
        return libroRepository.save(libro);
    }
    // listar libros
    public List<Libro>getAllLibros(){
        return libroRepository.findAll();
    }
    // Actualizar libros
    public Optional<Libro>getLibroById(Long id){
        return libroRepository.findById(id);
    }

    // eliminar Libro
    public void deleteLibro(Long id){
        libroRepository.deleteById(id);
    }

}
