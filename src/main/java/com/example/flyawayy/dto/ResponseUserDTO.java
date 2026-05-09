package com.example.flyawayy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseUserDTO {
    private Long id;

    public ResponseUserDTO(Long id) {
        this.id = id;
    }
}
