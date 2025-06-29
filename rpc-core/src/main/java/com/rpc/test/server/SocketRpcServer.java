package com.rpc.test.server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.*;

/**
 * @author QianXiang
 * @version 1.0
 * @description: SocketRpcServer
 * @date 2025/6/28 18:43
 */
public class SocketRpcServer implements RpcServer{

    private final ExecutorService threadPool;

    public SocketRpcServer(){
        int corePoolSize = 5;
        int maxPoolSize = 10;
        long keepAliveTime = 60;
        BlockingQueue<Runnable> workingQueue = new ArrayBlockingQueue<>(100);
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        threadPool = new ThreadPoolExecutor(corePoolSize,maxPoolSize,keepAliveTime,TimeUnit.SECONDS,workingQueue,threadFactory);
    }

    @Override
    public void doStart(int port){
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Socket服务端启动了...");
            Socket socket;
            while((socket = serverSocket.accept()) != null){
                threadPool.execute(new WorkThread(socket));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
