package com.example.flyawayy.auth;

import com.example.flyawayy.domain.User;
import com.example.flyawayy.dto.RequestAuthDTO;
import com.example.flyawayy.dto.ResponseAuthDTO;
import com.example.flyawayy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public ResponseAuthDTO login(RequestAuthDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Unknown email: " + dto.getEmail()));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }
        return new ResponseAuthDTO(jwtService.generateToken(user));
    }
}