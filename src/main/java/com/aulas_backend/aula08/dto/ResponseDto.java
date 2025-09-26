package com.aulas_backend.aula08.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

public class ResponseDto<T> {
    private String msg;
    private T content;

    public ResponseDto(T content, String msg) {
        this.msg = msg;
        this.content = content;
    }

    public ResponseDto(String msg) {
        this.msg = msg;
    }

    public ResponseDto(T content) {
        this.content = content;
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }
}
