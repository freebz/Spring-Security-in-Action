// 예제 9.8 구성 클래스에 필터 추가

package com.freebz.ssia.config;

import com.freebz.ssia.filters.AuthenticationLoggingFilter;
import com.freebz.ssia.filters.RequestValidationFilter;
import com.freebz.ssia.filters.StaticKeyAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private StaticKeyAuthenticationFilter filter;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.addFilterBefore(
                new RequestValidationFilter(),
                BasicAuthenticationFilter.class)
            .addFilterAfter(
                new AuthenticationLoggingFilter(),
                BasicAuthenticationFilter.class)
            .addFilterAt(filter,
                BasicAuthenticationFilter.class)
            .authorizeRequests()
                .anyRequest().permitAll();
    }
}