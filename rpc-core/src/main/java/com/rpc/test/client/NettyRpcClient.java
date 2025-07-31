package com.rpc.test.client;

import com.rpc.test.app.RpcApp;
import com.rpc.test.config.RpcConfig;
import com.rpc.test.loadbalancer.LoadBalancerFactory;
import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.model.ServiceMetaInfo;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.registry.NacosRegistry;
import com.rpc.test.registry.Registry;
import com.rpc.test.registry.RegistryConstant;
import com.rpc.test.registry.RegistryFactory;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.util.AttributeKey;

import java.net.InetSocketAddress;
import java.util.List;

/**
 * @author QianXiang
 * @version 1.0
 * @description: NettyRpcClient
 * @date 2025/6/29 21:36
 */
public class NettyRpcClient implements RpcClient{

    private String host;
    private int port;

    public NettyRpcClient(String host,int port){
        this.host = host;
        this.port = port;
    }

    private static final Bootstrap bootstrap;
    private static final EventLoopGroup eventLoopGroup;

    // netty客户端初始化，重复使用
    static {
        eventLoopGroup = new NioEventLoopGroup();
        bootstrap = new Bootstrap();
        bootstrap.group(eventLoopGroup).channel(NioSocketChannel.class)
                .handler(new NettyClientInitializer());
    }

    // 这里需要操作一下，因为netty的传输都是异步的
    // 你发送request，会立刻返回一个值， 而不是想要的相应的response
    @Override
    public RpcResponse sendRequest(ProtocolMessage<RpcRequest> message) {
        return doSendRequest(message);
    }

    public static RpcResponse doSendRequest(ProtocolMessage<RpcRequest> message) {
        try {
            RpcConfig rpcConfig = RpcApp.getRpcConfig();
            List<ServiceMetaInfo> serviceMetaInfos = RegistryFactory.getInstance(rpcConfig.getRegistry())
                    .serviceDiscovery(message.getBody().getInterfaceName());
            ServiceMetaInfo serviceMetaInfo = LoadBalancerFactory.getInstance(rpcConfig.getLoadBalancer())
                    .select(serviceMetaInfos);

            // System.out.println("---------------------调用服务端口" + serviceMetaInfo.getServicePort());

            ChannelFuture channelFuture  = bootstrap.connect(serviceMetaInfo.getServiceHost(), serviceMetaInfo.getServicePort()).sync();
            Channel channel = channelFuture.channel();
            channel.writeAndFlush(message);
            channel.closeFuture().sync();

            // 阻塞的获得结果，通过给channel设计别名，获取特定名字下的channel中的内容
            // （这个在hanlder中设置）
            // AttributeKey是，线程隔离的，不会由线程安全问题。
            // 实际上不应通过阻塞，可通过回调函数

            AttributeKey<ProtocolMessage> key = AttributeKey.valueOf("message");
            ProtocolMessage protocolMessage = channel.attr(key).get();
            return (RpcResponse)protocolMessage.getBody();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
