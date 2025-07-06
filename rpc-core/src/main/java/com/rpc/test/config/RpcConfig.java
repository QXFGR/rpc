package com.rpc.test.config;

import com.rpc.test.loadbalancer.LoadBalancerConstant;
import com.rpc.test.registry.RegistryConstant;
import com.rpc.test.serializer.SerializerEnum;
import lombok.Data;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcConfig 全局配置
 * @date 2025/7/6 16:46
 */
@Data
public class RpcConfig {

    /**
     * 名称
     */
    private String name = "myRpc";

    /**
     * 版本号
     */
    private String version = "1.0";

    /**
     * 服务器主机名
     */
    private String serverHost = "localhost";

    /**
     * 服务器端口号
     */
    private Integer port = 8080;

    /**
     * 序列化器
     */
    private String serializer = SerializerEnum.JDK.getValue();

    /**
     * 负载均衡器
     */
    private String loadBalancer = LoadBalancerConstant.ROUND_ROBIN;

    /**
     * 注册中心
     */
    private String registry = RegistryConstant.NACOS;

    /**
     * 注册中心 ip
     */
    private String registryIp = "localhost";

    /**
     * 注册中心 port
     */
    private Integer registryPort = 8848;



}
