package com.gec.zhs.aspect;

import com.gec.zhs.exception.ZhsException;
import com.gec.zhs.utils.ResultCodeEnum;
import com.gec.zhs.utils.UserIdContextHolder;
import dev.langchain4j.agent.tool.P;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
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
 * @date 2025-06-03 登陆认证+api耗时统计
 * @description
 */
@Component
@Aspect
@Slf4j
public class ZhsAspect {

//    @Autowired
//    private RedisTemplate redisTemplate;

    /**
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
     *       bug
     *       Error creating bean with name 'projectingArgumentResolverBeanPostProcessor' defined in class path resource [org/springframework/data/web/config/ProjectingArgumentResolverRegistrar.class]: BeanPostProcessor before instantiation of bean failed
     *       不知道什么bug，springboot2这种写法没有问题，springboot3中有bug，spring-boot-starter-aop的依赖
     *       后续再来修改
     *       zhs
     *       2025.6.3
     *      Spring Boot 3 + Spring AOP + @Around 带注解参数匹配 机制配合 AspectJ 在 CGLIB 代理生成时的反射 bug 或冲突 所导致的。
     *      这种方式要求 AOP 在织入时使用 反射获取注解对象 ZhsLogin，但在 Spring Boot 3 + Jakarta + Proxy-based AOP 环境下，对注解参数解析有较强依赖的方式不再稳定兼容，尤其在 Bean 初始化阶段有 BeanPostProcessor、事务相关类被切入时。
     *
     *     这会触发内部 Spring AOP 在初始化阶段尝试织入所有 bean，如果有解析不了注解参数，直接导致Error creating bean with name 'org.springframework.transaction.annotation.ProxyTransactionManagementConfiguration'
     */
//    @Around("execution(* com.gec.zhs.controller.*(..))&&@annotation(zhsLogin)")
//    public Object login(ProceedingJoinPoint joinPoint, ZhsLogin zhsLogin) throws Throwable {
//        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
//        HttpServletRequest request = requestAttributes.getRequest();
//        String token = request.getHeader("token");
//        if (token == null) {
//            throw new ZhsException(ResultCodeEnum.LOGIN_AUTH);
//        }
//        Integer userId = (Integer) redisTemplate.opsForValue().get(token);
//        if (userId == null) {
//            throw new ZhsException(ResultCodeEnum.TOEKN_ERROR);
//        }
//        UserIdContextHolder.setUserId(userId);
//        return joinPoint.proceed();
//    }

    /**
     * zhs
     * 2025.6.4
     * 修改切点表达式的写法
     *
     * @param joinPoint
     * @return
     * @throws Throwable
     */
    @Around("execution(* com.gec.zhs.controller.*(..))&&@annotation(com.gec.zhs.aspect.ZhsLogin)")
    public Object login(ProceedingJoinPoint joinPoint) throws Throwable {
        //从强依赖注入改成手动获取 自定义注解
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        ZhsLogin zhsLogin = method.getAnnotation(ZhsLogin.class);
        if (zhsLogin != null) {
            ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = requestAttributes.getRequest();
            String token = request.getHeader("token");
            if (token == null) {
                throw new ZhsException(ResultCodeEnum.LOGIN_AUTH);
            }
//         Integer userId = (Integer) redisTemplate.opsForValue().get(token);
//         if (userId == null) {
//             throw new ZhsException(ResultCodeEnum.TOEKN_ERROR);
//         }
            //UserIdContextHolder.setUserId(userId);
        }
        return joinPoint.proceed();
    }
}
