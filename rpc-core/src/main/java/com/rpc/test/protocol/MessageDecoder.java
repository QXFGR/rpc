package com.rpc.test.protocol;

import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.serializer.Serializer;
import com.rpc.test.serializer.SerializerFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;

import java.util.List;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 消息解码器
 * @date 2025/7/4 19:47
 */
public class MessageDecoder extends ByteToMessageDecoder {
    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {

        // 1.读取消息头
        ProtocolMessage.Header header = new ProtocolMessage.Header();
        header.setMagic(byteBuf.readByte());
        header.setVersion(byteBuf.readByte());
        header.setSerializer(byteBuf.readByte());
        header.setType(byteBuf.readByte());
        header.setStatus(byteBuf.readByte());
        header.setRequestId(byteBuf.readLong());
        header.setBodyLength(byteBuf.readInt());
        check(header);

        // 2.读取消息体 因为没 byteBuf.readBytes(bodyBytes) 导致bug
        byte[] bodyBytes = new byte[header.getBodyLength()];
        byteBuf.readBytes(bodyBytes);

        // 3.选择序列化器，反序列化消息体
        Serializer serializer = SerializerFactory.getSerializer(header.getSerializer());
        ProtocolMessageTypeEnum messageType = ProtocolMessageTypeEnum.getEnumByKey(header.getType());
        if (messageType == null) {
            throw new RuntimeException("序列化消息的类型不存在");
        }
        switch (messageType) {
            case REQUEST:
                RpcRequest request = serializer.deserialize(bodyBytes, RpcRequest.class);
                list.add(new ProtocolMessage<>(header,request));
                break;
            case RESPONSE:
                RpcResponse response = serializer.deserialize(bodyBytes, RpcResponse.class);
                list.add(new ProtocolMessage<>(header,response));
                break;
            case HEART_BEAT:
            case OTHERS:
            default:
                throw new RuntimeException("暂不支持该消息类型");
        }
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
