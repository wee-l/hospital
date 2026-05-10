package com.hospital.appointment.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {
    public static LoginUser current() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof LoginUser u)) {
            return null;
        }
        return u;
    }

    public static Long currentUserId() {
        LoginUser u = current();
        return u == null ? null : u.userId();
    }
}
