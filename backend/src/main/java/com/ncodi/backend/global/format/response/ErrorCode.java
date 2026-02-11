package com.ncodi.backend.global.format.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // 글로벌 예외 처리
    GLOBAL_UNEXPECTED_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "처리 중 예기치 않은 서버 오류가 발생했습니다."),
    JSON_PARSER_ERROR(HttpStatus.BAD_REQUEST, "Json 변환에 실패했습니다."),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "유효성 검사에 실패했습니다."),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "해당 사용자를 찾을 수 없습니다."),
    PASS_WORD_INCORRECT(HttpStatus.NOT_FOUND, "비밀번호가 일치 하지 않습니다."),
    FILE_NOT_FOUND(HttpStatus.NOT_FOUND, "해당 파일을 찾을 수 없습니다."),
    DUPLICATION_ERROR(HttpStatus.CONFLICT, "이미 존재하는 데이터입니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "권한이 없습니다.");
    private final HttpStatus status;
    private final String message;
}
