package com.rpc.test.serializer;

import com.rpc.test.spi.SpiLoader;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 序列化器工厂
 * @date 2025/7/4 20:04
 */
public class SerializerFactory {

    static {
        SpiLoader.load(Serializer.class);
    }

    public static Serializer getSerializer(byte key){
        return SpiLoader.getInstance(Serializer.class,SerializerEnum.getEnumByKey(key).getValue());
    }

}
