package com.rpc.test.server;

import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolConstant;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.protocol.ProtocolMessageTypeEnum;
import com.rpc.test.registry.LocalRegistry;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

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

       // 统一在 编解码器 里面验证消息是否合法

        RpcRequest request = message.getBody();
        Object service = LocalRegistry.get(request.getInterfaceName());
        Method method = service.getClass().getMethod(request.getMethodName(),request.getTypes());
        Object invoke = method.invoke(service, request.getArgs());
        RpcResponse<Object> response = RpcResponse.success(invoke);
        response.setDataType(method.getReturnType());
        header.setType((byte) ProtocolMessageTypeEnum.RESPONSE.getKey());
        ctx.writeAndFlush(new ProtocolMessage<>(header,response));
        ctx.close();
    }
}
