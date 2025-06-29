package com.rpc.test.client;

import cn.hutool.core.util.IdUtil;
import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolConstant;
import com.rpc.test.protocol.ProtocolMessage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcClient
 * @date 2025/6/28 18:39
 */
public class SocketRpcClient implements RpcClient{

    private String host;
    private int port;

    public SocketRpcClient(String host,int port){
        this.host = host;
        this.port = port;
    }

    @Override
    public RpcResponse sendRequest(ProtocolMessage<RpcRequest> message){
        try (Socket socket = new Socket(host,port)){
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
            objectOutputStream.writeObject(message);
            objectOutputStream.flush();
            return (RpcResponse)objectInputStream.readObject();
        }catch (Exception e){
            return null;
        }
    }
}
