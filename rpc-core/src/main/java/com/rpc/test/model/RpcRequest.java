package com.rpc.test.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcRequest 请求 向注册中心发送
 * @date 2025/6/28 18:29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RpcRequest implements Serializable {

    private String interfaceName;

    private String methodName;

    private Object[] args;

    private Class<?>[] types;


}
