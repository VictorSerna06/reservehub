package com.reservehub.api.dtos.error;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(int statusCode, String message,
                            List<String> details, LocalDateTime timestamp) {}
