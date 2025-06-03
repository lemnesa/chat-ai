package com.gec.zhs.aspect;

import com.gec.zhs.exception.ZhsException;
import com.gec.zhs.utils.ResultCodeEnum;
import com.gec.zhs.utils.UserIdContextHolder;
import dev.langchain4j.agent.tool.P;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03 登陆认证切片+api耗时统计
 * @description
 */
@Component
@Aspect
@Slf4j
public class ZhsAspect {

//    @Autowired
//    private RedisTemplate redisTemplate;

    /**
     *
     * @param joinPoint
     * @return
     * @throws Throwable
     */
    @Around("execution(* com.gec.zhs.*.*(..))")
    public Object timeConsuming(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object proceed = joinPoint.proceed();
        long end = System.currentTimeMillis();
        String name = joinPoint.getSignature().getName();
        long time = end - start;
        log.info("方法:" + name + "耗时:" + time);
        return proceed;
    }

     /**
     *  * 登陆认证的
      *      * bug
      *      * Error creating bean with name 'projectingArgumentResolverBeanPostProcessor' defined in class path resource [org/springframework/data/web/config/ProjectingArgumentResolverRegistrar.class]: BeanPostProcessor before instantiation of bean failed
      *      * 不知道什么bug，springboot2这种写法没有问题，springboot3中有bug，spring-boot-starter-aop的依赖
      *      * 后续再来修改
      *      * zhs
      *      * 2025.6.3
     */
//    @Around("execution(* com.gec.zhs.controller.*(..))&&@annotation(zhsLogin)")
//    public Object login(ProceedingJoinPoint joinPoint, ZhsLogin zhsLogin) throws Throwable {
//        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
//        HttpServletRequest request = requestAttributes.getRequest();
//        String token = request.getHeader("token");
//        if (token == null) {
//            throw new ZhsException(ResultCodeEnum.LOGIN_AUTH);
//        }
////        Integer userId = (Integer) redisTemplate.opsForValue().get(token);
////        if (userId == null) {
////            throw new ZhsException(ResultCodeEnum.TOEKN_ERROR);
////        }
//        //UserIdContextHolder.setUserId(userId);
//        return joinPoint.proceed();
//    }
}
