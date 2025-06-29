package com.rpc.test.protocol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ProtocolMessage 自定义协议实体
 * @date 2025/6/29 18:36
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProtocolMessage<T> implements Serializable {


    private Header header;

    private T body;


    @Data
    public static class Header implements Serializable{

        // 魔数
        private byte magic;

        // 版本
        private byte version;

        //序列化器
        private byte serializer;

        // 消息类型
        private byte type;

        // 状态
        private byte status;

        // 请求ID
        private long requestId;

        // 消息体长度
        private int bodyLength;

    }

}
