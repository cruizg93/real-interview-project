package com.real.interview.shared.utils;

import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.time.ZoneId;

@UtilityClass
public class DateUtils {

    public static LocalDateTime getNow() {
        return LocalDateTime.now(ZoneId.of("UTC"));
    }
}
