package com.rpc.test.server;

import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolMessage;
import com.rpc.test.registry.LocalRegistry;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Method;
import java.net.Socket;

/**
 * @author QianXiang
 * @version 1.0
 * @description: WorkThread 真正执行服务端处理的线程
 * @date 2025/6/28 18:48
 */
public class WorkThread implements Runnable{

    private Socket socket;

    public WorkThread(Socket socket){
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            ObjectInputStream objectInputStream =
                    new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream objectOutputStream =
                    new ObjectOutputStream(socket.getOutputStream());

            ProtocolMessage<RpcRequest> message =
                    (ProtocolMessage<RpcRequest>)objectInputStream.readObject();
            RpcRequest request = message.getBody();

            Object service = LocalRegistry.get(request.getInterfaceName());

            Method method = service.getClass().getMethod(request.getMethodName(),request.getTypes());
            System.out.println("调用接口：" + request.getInterfaceName() +
                            "-->调用方法：" + method.getName());
            Object invoke = method.invoke(service, request.getArgs());

            // 如果利用 socket 需要将 RpcResponse 改为 ProtocolMessage
            objectOutputStream.writeObject(RpcResponse.success(invoke));
            objectOutputStream.flush();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
