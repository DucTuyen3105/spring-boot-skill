package com.example.TayJava.Configuration;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterRegistration;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.util.List;

//@Configuration
//public class AppConfig implements WebMvcConfigurer {
    //cách 1
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**").allowCredentials(true).allowedOrigins("http://127.0.0.1:5500")
//                .allowedMethods("*")
//                .allowedHeaders("*");
//    }
    //cách 2
//    @Bean
//    public WebMvcConfigurer corsFilter()
//    {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/**").allowCredentials(true).allowedOrigins("http://127.0.0.1:5500")
//            .allowedMethods("*")
//            .allowedHeaders("*");
//            }
//        };
//    }
    //cách 3
//    @Bean
//    public FilterRegistrationBean<CorsFilter> corsFilter()
//    {
//        UrlBasedCorsConfigurationSource source= new UrlBasedCorsConfigurationSource();
//        CorsConfiguration config = new CorsConfiguration();
//        config.setAllowCredentials(true);
//        config.setAllowedOrigins(List.of("http://127.0.0.1:5500"));
//        config.setAllowedMethods(List.of("GET","POST","PUT","DELETE"));
//        config.setAllowedHeaders(List.of("*"));
//        //resource domain được phép sử dụng
//        source.registerCorsConfiguration("/**",config);
//        FilterRegistrationBean bean = new FilterRegistrationBean<>(new CorsFilter(source));
//        //xác định thứ tự chạy
//        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
//        return bean;
//    }
//}
// cách t4
@Component
public class AppConfig extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin","http://127.0.0.1:5500");
        filterChain.doFilter(request,response);
    }
}
