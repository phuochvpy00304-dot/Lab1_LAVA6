package com.example.lab1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        String password = passwordEncoder.encode("123");
        UserDetails user = User.withUsername("user@gmail.com").password(password).roles("USER").build();
        UserDetails admin = User.withUsername("admin@gmail.com").password(password).roles("ADMIN").build();
        UserDetails user3 = User.withUsername("both@gmail.com").password(password).roles("BOTH").build();
        return new InMemoryUserDetailsManager(user, admin, user3);
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //Bỏ cấu hình mặc định CSRF và CROS
        http.csrf(config ->config.disable()).cors(config -> config.disable());
        //Phân quyền sử dụng
        http.authorizeHttpRequests(config -> {config.anyRequest().permitAll();});

        //Form đăng nhập mặc định
        //http.formLogin(config ->config.permitAll());
        //Ghi nhớ tài khoản
        //http.rememberMe(config->{config.tokenValiditySeconds(3*24*60*60);});
        //Đăng xuất
        //http.logout(Customizer.withDefaults());


        //Dành cho bài 3
        //Form đăng nhập
        http.formLogin(config ->{
            config.loginPage("/login/form");
            config.loginProcessingUrl("/login/check");
            config.usernameParameter("username");
            config.passwordParameter("password");
            config.defaultSuccessUrl("/",false); // mặc định theo đề là /login/succes khi đăng nhập thành công nhưng đã thay thành "/" để trở về trang chủ cho chuẩn logic web
            config.failureUrl("/login/failure");
            config.permitAll();
        });
        //Ghi nhớ tài khoản
        http.rememberMe(config->{
           config.tokenValiditySeconds(3*24*60*60);
           config.rememberMeParameter("remember-me");
           config.rememberMeCookieName("rememberMe");
        });

        //Đăng xuất
        http.logout(config ->{
            config.logoutUrl("/logout");
            config.logoutSuccessUrl("/login/exit");
            config.clearAuthentication(true);
            config.invalidateHttpSession(true);
            config.deleteCookies("remember-me");
        });

        return http.build();
    }
}
