package com.petslab.auth_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private String mensaje;

    private String razonSocial;

    private String rol;

    private String token;

}