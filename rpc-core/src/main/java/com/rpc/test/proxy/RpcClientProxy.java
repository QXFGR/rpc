package com.rpc.test.proxy;

import cn.hutool.core.util.IdUtil;
import com.rpc.test.client.NettyRpcClient;
import com.rpc.test.client.RpcClient;
import com.rpc.test.model.RpcRequest;
import com.rpc.test.client.SocketRpcClient;
import com.rpc.test.protocol.ProtocolConstant;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.protocol.ProtocolMessageTypeEnum;
import com.rpc.test.serializer.SerializerEnum;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 客户端代理  jdk动态代理
 * @date 2025/6/28 18:34
 */
public class RpcClientProxy implements InvocationHandler {

    private RpcClient client;

    public RpcClientProxy(RpcClient client){
        this.client = client;
    }

    @SuppressWarnings("unchecked")
    public <T> T getProxy(Class<T> clazz){
        return (T) Proxy.newProxyInstance(clazz.getClassLoader(),new Class[]{clazz},this);
    }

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

        return client.sendRequest(message).getData();
    }
}
