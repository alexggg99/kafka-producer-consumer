package com.gashchuk.domain;

import java.time.LocalDateTime;

public record OrderEvent(String orderId, String email, LocalDateTime localDateTime) {}
