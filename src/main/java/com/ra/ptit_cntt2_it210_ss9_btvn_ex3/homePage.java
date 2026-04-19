package com.ra.ptit_cntt2_it210_ss9_btvn_ex3;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class homePage {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("site_theme", theme);


        int expiryTime = 30 * 24 * 60 * 60;
        themeCookie.setMaxAge(expiryTime);

        themeCookie.setHttpOnly(true);

        themeCookie.setPath("/");

        response.addCookie(themeCookie);

        return "redirect:/";
    }
}
