package com.rpc.test.client;

import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import com.rpc.test.protocol.ProtocolMessage;

public interface RpcClient {
    RpcResponse sendRequest(ProtocolMessage<RpcRequest> request);
}
