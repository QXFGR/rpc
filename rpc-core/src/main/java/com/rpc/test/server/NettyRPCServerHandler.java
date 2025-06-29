package com.rpc.test.server;

import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolConstant;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.registry.LocalRegistry;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.AllArgsConstructor;

import java.lang.reflect.Method;

/**
 * @author QianXiang
 * @version 1.0
 * @description: NettyRPCServerHandler
 * @date 2025/6/29 21:29
 */

public class NettyRPCServerHandler extends SimpleChannelInboundHandler<ProtocolMessage<RpcRequest>> {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, ProtocolMessage<RpcRequest> message) throws Exception {

        ProtocolMessage.Header header = message.getHeader();

        byte magic = header.getMagic();
        if(magic != ProtocolConstant.PROTOCOL_MAGIC){
            throw new RuntimeException(" 消息 -- 魔数错误");
        }

        RpcRequest request = message.getBody();

        Object service = LocalRegistry.get(request.getInterfaceName());
        Method method = service.getClass().getMethod(request.getMethodName(),request.getTypes());
        Object invoke = method.invoke(service, request.getArgs());

        ctx.writeAndFlush(RpcResponse.success(invoke));
        ctx.close();
    }
}
