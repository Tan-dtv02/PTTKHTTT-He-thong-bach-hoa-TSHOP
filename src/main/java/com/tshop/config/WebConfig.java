package com.tshop.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /** Thu muc luu anh mat hang tren o dia may chu (canh thu muc project) */
    public static final String THU_MUC_ANH = "uploads";

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uri = Paths.get(THU_MUC_ANH).toAbsolutePath().toUri().toString();
        registry.addResourceHandler("/uploads/**").addResourceLocations(uri).setCacheControl(CacheControl.noStore());
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Khach hang phai dang nhap moi dung gio hang, dat hang
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object h) throws Exception {
                HttpSession s = req.getSession();
                if (s.getAttribute(PhienDangNhap.MA_KHACH_HANG) == null) {
                    res.sendRedirect("/dang-nhap?can=khach");
                    return false;
                }
                return true;
            }
        }).addPathPatterns("/gio-hang/**", "/dat-hang/**");

        // Nhan vien quan ly
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object h) throws Exception {
                if (req.getSession().getAttribute(PhienDangNhap.QUAN_LY) == null) {
                    res.sendRedirect("/dang-nhap?can=quanly");
                    return false;
                }
                return true;
            }
        }).addPathPatterns("/quan-ly/**");
    }
}
