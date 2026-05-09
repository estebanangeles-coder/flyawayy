package com.example.flyawayy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseAuthDTO {
    private String token;

    public ResponseAuthDTO(String token) {
        this.token = token;
    }
}
