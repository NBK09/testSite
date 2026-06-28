package kz.zhyldam.platform.auth.service;


import kz.zhyldam.platform.auth.exceptions.EmailAlreadyExistsException;
import kz.zhyldam.platform.auth.exceptions.InvalidCredentialsException;
import kz.zhyldam.platform.auth.security.JwtService;
import kz.zhyldam.platform.users.DTO.response.AuthResponse;
import kz.zhyldam.platform.users.DTO.request.LoginRequest;
import kz.zhyldam.platform.users.DTO.request.RegisterRequest;
import kz.zhyldam.platform.users.Role;
import kz.zhyldam.platform.users.model.AppUser;
import kz.zhyldam.platform.users.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        String passwordHash = passwordEncoder.encode(request.password());

        AppUser user = new AppUser(
                email,
                passwordHash,
                Role.USER
        );

        AppUser savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser);

        return AuthResponse.bearer(token);
    }

    public AuthResponse login(LoginRequest request) {
        String email = normalizeEmail(request.email());

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        boolean passwordMatches = passwordEncoder.matches(
                request.password(),
                user.getPasswordHash()
        );

        if (!passwordMatches || !user.isActive()) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user);

        return AuthResponse.bearer(token);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}