package TallerComplexivo.TallerComplexivo.services;

import TallerComplexivo.TallerComplexivo.models.Rol;
import TallerComplexivo.TallerComplexivo.models.User;
import TallerComplexivo.TallerComplexivo.repository.RolRepository;
import TallerComplexivo.TallerComplexivo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    RolRepository rolRepository;

    // metodo para guardar usuario
    public User save(User user) throws Exception{
        if (userRepository.findByUsername(user.getUsername()).isPresent())
            throw  new Exception(" El usuario ya existe");
        //incriptar la contraseña
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));// solo esta linea es para incriptar la contraseña
        Rol userRole = rolRepository.findByName("ROLE_USER")
                .orElseGet(()->{
                    Rol newRol=new Rol();
                    newRol.setName("ROLE_USER");
                    return rolRepository.save(newRol);
                });
        user.getRoles().add(userRole);
        return this.userRepository.save(user);

    }
}
