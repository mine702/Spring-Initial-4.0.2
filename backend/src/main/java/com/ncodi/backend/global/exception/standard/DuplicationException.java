package com.ncodi.backend.global.exception.standard;

import com.ncodi.backend.global.format.response.ErrorCode;
import lombok.Getter;

@Getter
public class DuplicationException extends RuntimeException {
    private final ErrorCode errorCode;
    private final String clientMessage;

    public DuplicationException() {
        super(ErrorCode.DUPLICATION_ERROR.getMessage());
        this.errorCode = ErrorCode.DUPLICATION_ERROR;
        this.clientMessage = ErrorCode.DUPLICATION_ERROR.getMessage();
    }

    public DuplicationException(String clientMessage) {
        super(clientMessage);
        this.errorCode = ErrorCode.DUPLICATION_ERROR;
        this.clientMessage = clientMessage;
    }

}
