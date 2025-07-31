package com.rpc.test.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author 86157
 * 服务消费者注解
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface MyRpcReference {

    Class<?> interfaceClass() default void.class;

    String serviceVersion() default "1.0";

}
