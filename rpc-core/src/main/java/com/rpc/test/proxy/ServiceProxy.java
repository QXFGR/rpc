package com.rpc.test.proxy;

import cn.hutool.core.util.IdUtil;
import com.rpc.test.client.NettyRpcClient;
import com.rpc.test.model.RpcRequest;
import com.rpc.test.protocol.ProtocolConstant;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.protocol.ProtocolMessageTypeEnum;
import com.rpc.test.serializer.SerializerEnum;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ServiceProxy 实际的服务代理
 * @date 2025/7/31 20:45
 */
public class ServiceProxy implements InvocationHandler {
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        RpcRequest rpcRequest = RpcRequest.builder()
                .interfaceName(method.getDeclaringClass().getName())
                .methodName(method.getName())
                .args(args)
                .types(method.getParameterTypes())
                .build();
        ProtocolMessage.Header header = new ProtocolMessage.Header();
        header.setMagic(ProtocolConstant.PROTOCOL_MAGIC);
        header.setVersion(ProtocolConstant.PROTOCOL_VERSION);
        header.setSerializer(SerializerEnum.JSON.getKey());
        header.setType((byte) ProtocolMessageTypeEnum.REQUEST.getKey());
        // 生成全局请求 ID
        header.setRequestId(IdUtil.getSnowflakeNextId());

        ProtocolMessage message = new ProtocolMessage(header,rpcRequest);

        return NettyRpcClient.doSendRequest(message).getData();
    }
}
