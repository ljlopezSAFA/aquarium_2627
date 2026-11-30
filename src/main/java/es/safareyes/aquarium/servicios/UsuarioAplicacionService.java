package es.safareyes.aquarium.servicios;


import es.safareyes.aquarium.repositorios.IUsuarioAplicacionRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UsuarioAplicacionService implements UserDetailsService {

    private IUsuarioAplicacionRepository repository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findUsuarioAplicacionByEmail(username);
    }
}
