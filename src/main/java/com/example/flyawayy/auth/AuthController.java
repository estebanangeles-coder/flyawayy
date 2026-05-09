package com.example.flyawayy.auth;

import com.example.flyawayy.dto.RequestAuthDTO;
import com.example.flyawayy.dto.ResponseAuthDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ResponseAuthDTO> login(@Valid @RequestBody RequestAuthDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
