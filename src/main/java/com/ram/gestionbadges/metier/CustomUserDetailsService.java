package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email); // retourne directement un User ou null

        if (user == null) {
            throw new UsernameNotFoundException("Utilisateur non trouvé : " + email);
        }

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())           // email utilisé comme username
                .password(user.getPassword())
                .roles(user.getRole().name())        // rôle sous forme de String
                .build();
    }

}
