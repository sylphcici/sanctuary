package com.sylph.sanctuary.config;

import com.sylph.sanctuary.controller.login.CheckLoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 配置类
 */
@Configuration
public class LoginConfiguration implements WebMvcConfigurer {

    //注册一个拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        CheckLoginInterceptor interceptor = new CheckLoginInterceptor();
        InterceptorRegistration interceptorRegistration = registry.addInterceptor(interceptor);

        //拦截路径
        interceptorRegistration.addPathPatterns("/**");
        // 排除路径
        interceptorRegistration.excludePathPatterns("/defaultKaptcha/**");
        interceptorRegistration.excludePathPatterns("/login");
        interceptorRegistration.excludePathPatterns("/register_check");
        interceptorRegistration.excludePathPatterns("/register");
        interceptorRegistration.excludePathPatterns("/mail");
        interceptorRegistration.excludePathPatterns("/getCheckCode");
        interceptorRegistration.excludePathPatterns("/check_mail");
        interceptorRegistration.excludePathPatterns("/");
        interceptorRegistration.excludePathPatterns("/article/list");
        interceptorRegistration.excludePathPatterns("/article/get");
//        interceptorRegistration.excludePathPatterns("/leacotsUi/**");
//        interceptorRegistration.excludePathPatterns("/leacots/save");
        interceptorRegistration.excludePathPatterns("/noticeUi/list");
        interceptorRegistration.excludePathPatterns("/noticeUi/get");
//        interceptorRegistration.excludePathPatterns("/super/notice/save");
//        interceptorRegistration.excludePathPatterns("/noticeUiAdd");
//        interceptorRegistration.excludePathPatterns("/teacher/notice/save");
        interceptorRegistration.excludePathPatterns("/login_check");
        interceptorRegistration.excludePathPatterns("/loginout");
        // 排除资源请求
        interceptorRegistration.excludePathPatterns("/layuiadmin/**");
        interceptorRegistration.excludePathPatterns("/res/**");
    }
}
