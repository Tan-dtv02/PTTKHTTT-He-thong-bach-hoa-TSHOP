package com.tshop.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/** Lay session moi sau khi da huy session cu (tranh dung lai session cu khi dang nhap) */
final class HttpSessionHolder {
    private HttpSessionHolder() {
    }

    static HttpSession moi() {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        return attr.getRequest().getSession(true);
    }
}
