package com.temi.book_library.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ApiResponse {
    private final String message;
    private  final  Object data;
}
