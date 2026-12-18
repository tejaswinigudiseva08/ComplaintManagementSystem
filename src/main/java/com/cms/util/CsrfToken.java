package com.cms.util;

import java.util.UUID;
import javax.servlet.http.HttpSession;

public final class CsrfToken {
    private static final String KEY = "CMS_CSRF_TOKEN";
    private CsrfToken() { }
    public static String ensure(HttpSession session) {
        String token = (String) session.getAttribute(KEY);
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute(KEY, token);
        }
        return token;
    }
    public static boolean isValid(HttpSession session, String supplied) {
        if (session == null || supplied == null) return false;
        Object expected = session.getAttribute(KEY);
        return expected instanceof String && ((String) expected).equals(supplied);
    }
}
