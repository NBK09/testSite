package kz.zhyldam.platform.users;

import kz.zhyldam.platform.common.exception.UserNotFoundException;
import kz.zhyldam.platform.users.model.AppUser;
import kz.zhyldam.platform.users.repository.AppUserRepository;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CurrentUserService {

    private final AppUserRepository userRepository;

    public CurrentUserService(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AppUser getCurrentUser(Jwt jwt) {
        String email = jwt.getSubject();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}