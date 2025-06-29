package com.rpc.test.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcResponse 返回，服务端执行之后返回实体
 * @date 2025/6/28 18:30
 */
@Data
public class RpcResponse<T> implements Serializable {

    private Integer status;

    private String message;

    private T data;

    public static <T> RpcResponse<T> success(T data){
        RpcResponse<T> response = new RpcResponse<>();
        response.setStatus(200);
        response.setData(data);
        return response;
    }

    public static <T> RpcResponse<T> fail(Integer code,String msg){
        RpcResponse<T> response = new RpcResponse<>();
        response.setStatus(code);
        response.setMessage(msg);
        return response;
    }

}
