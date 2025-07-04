package com.rpc.test.protocol;

import com.rpc.test.serializer.Serializer;
import com.rpc.test.serializer.SerializerFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 消息编码器
 * @date 2025/7/4 19:41
 */
public class MessageEncoder extends MessageToByteEncoder {

    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, Object msg, ByteBuf byteBuf) throws Exception {
        if( ! (msg instanceof ProtocolMessage)){
            throw new RuntimeException("发送错误消息！");
        }

        ProtocolMessage.Header header = ((ProtocolMessage<?>) msg).getHeader();
        check(header);  // 验证

        byteBuf.writeByte(header.getMagic());
        byteBuf.writeByte(header.getVersion());
        byteBuf.writeByte(header.getSerializer());
        byteBuf.writeByte(header.getType());
        byteBuf.writeByte(header.getStatus());
        byteBuf.writeLong(header.getRequestId());

        Serializer serializer = SerializerFactory.getSerializer(header.getSerializer());
        byte[] bodyBytes = serializer.serialize(((ProtocolMessage<?>) msg).getBody());
        byteBuf.writeInt(bodyBytes.length); // 17bytes
        byteBuf.writeBytes(bodyBytes);

    }
    public void check(ProtocolMessage.Header header){
        // 验证 是否符合 后续可以增加
        if(header.getMagic() != ProtocolConstant.PROTOCOL_MAGIC){
            throw new RuntimeException(" 消息 -- 魔数错误");
        }
        if(header.getVersion() != ProtocolConstant.PROTOCOL_VERSION){
            throw new RuntimeException(" 消息 -- 版本错误");
        }
    }
}
