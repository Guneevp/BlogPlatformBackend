package org.guneev.blogplatform.security;

import lombok.RequiredArgsConstructor;
import org.guneev.blogplatform.domain.entities.User;
import org.guneev.blogplatform.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


@RequiredArgsConstructor
public class BlogUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Could not find user with email: " + email));

        return new BlogUserDetails(user);
    }
}
