package com.rpc.test.utils;

import cn.hutool.setting.dialect.Props;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ConfigUtils 配置文件 读取 工具类
 * @date 2025/7/6 17:02
 */
public class ConfigUtils {

    public static <T> T loadConfig(Class<T> tClass, String prefix){
        Props props = new Props(new String("application.properties"));
        return props.toBean(tClass, prefix);
    }

}
