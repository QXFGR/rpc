package com.rpc.test.annotation;

import com.rpc.test.bootstrap.ConsumerBootstrap;
import com.rpc.test.bootstrap.ProviderBootstrap;
import com.rpc.test.bootstrap.RpcInitBootstrap;
import org.springframework.context.annotation.Import;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author 86157
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Import({RpcInitBootstrap.class, ProviderBootstrap.class, ConsumerBootstrap.class})
public @interface EnableMyRpc {

    boolean isServer() default true;

}
