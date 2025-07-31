package com.rpc.test.server;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;

import java.util.concurrent.CompletableFuture;

/**
 * @author 86157
 */
public class NettyRpcServer implements RpcServer {

    private volatile boolean started = false;

    @Override
    public void doStart(int port) {
        if (started) {
            return; // 防止重复启动
        }
        started = true;

        CompletableFuture.runAsync(() -> {
            NioEventLoopGroup bossGroup = new NioEventLoopGroup();
            NioEventLoopGroup workerGroup = new NioEventLoopGroup();

            try {
                ServerBootstrap bootstrap = new ServerBootstrap()
                        .group(bossGroup, workerGroup)
                        .channel(NioServerSocketChannel.class)
                        .childHandler(new NettyServerInitializer());

                ChannelFuture future = bootstrap.bind(port).sync();
                System.out.println("Netty服务端已启动，端口：" + port);

                // 不要 sync()，否则会阻塞当前线程
                future.channel().closeFuture().sync();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Netty server interrupted", e);
            } finally {
                bossGroup.shutdownGracefully();
                workerGroup.shutdownGracefully();
            }
        });
    }
}