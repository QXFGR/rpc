package com.rpc.test.client;

import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.AttributeKey;

/**
 * @author QianXiang
 * @version 1.0
 * @description: NettyClientHandler 接收服务端返回的消息
 * @date 2025/6/29 21:46
 */
public class NettyClientHandler extends SimpleChannelInboundHandler<ProtocolMessage> {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, ProtocolMessage message) throws Exception {
        // 接收到 message , 给channel设计别名，让 sendRequest 里读取 message
        AttributeKey<ProtocolMessage> key = AttributeKey.valueOf("message");
        ctx.channel().attr(key).set(message);
        ctx.channel().close();
    }
}
