package com.rpc.test.protocol;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ProtocolConstant 自定义协议用到的常量
 * @date 2025/6/29 18:48
 */
public interface ProtocolConstant {

    /**
     * 消息头长度
     */
    int MESSAGE_HEADER_LENGTH = 17;

    /**
     * 协议魔数
     */
    byte PROTOCOL_MAGIC = 0x1;

    /**
     * 协议版本号
     */
    byte PROTOCOL_VERSION = 0x1;

}
