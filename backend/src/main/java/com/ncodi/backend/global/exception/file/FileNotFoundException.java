package com.ncodi.backend.global.exception.file;

import com.ncodi.backend.global.format.response.ErrorCode;
import lombok.Getter;

@Getter
public class FileNotFoundException extends RuntimeException {
    private final ErrorCode errorCode;

    public FileNotFoundException() {
        super(ErrorCode.FILE_NOT_FOUND.getMessage());
        this.errorCode = ErrorCode.FILE_NOT_FOUND;
    }
}

