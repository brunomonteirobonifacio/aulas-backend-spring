package com.aulas_backend.aula08.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponseDto<T> extends ResponseDto<T> {

    public ErrorResponseDto(String msg) {
        super(msg);
    }
}
