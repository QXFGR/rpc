package com.rpc.test.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ServiceMetaInfo 向注册中心 注册服务的元数据
 * @date 2025/6/29 19:50
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceMetaInfo {

    private String serviceName;

    private Object clazz;

    private String serviceHost;

    private Integer servicePort;

    public ServiceMetaInfo(String serviceName, Object clazz) {
        this.serviceName = serviceName;
        this.clazz = clazz;
    }
}
