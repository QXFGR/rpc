package com.rpc.test.serializer;

import com.alibaba.fastjson.JSONObject;
import com.rpc.test.model.RpcRequest;
import com.rpc.test.model.RpcResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;

/**
 * @author QianXiang
 * @version 1.0
 * @description: JSONSerializer
 * 缺点
 * JSON 进行序列化的额外空间开销比较大，对于大数据量服务这意味着需要巨大的内存和磁盘开销；
 * JSON 没有类型，像 Java 这种强类型语言，需要通过反射统一解决，性能不会太好。
 *
 * 所以传输的数据量要相对较小
 * @date 2025/7/4 21:44
 */
@NoArgsConstructor
public class JSONSerializer implements Serializer{

    @Override
    public <T> byte[] serialize(T object) throws IOException {
        return JSONObject.toJSONBytes(object);
    }

    @Override
    public <T> T deserialize(byte[] bytes, Class<T> tClass) throws IOException {
        T object = JSONObject.parseObject(bytes, tClass);
        if (object instanceof RpcRequest) {
            return handleRequest((RpcRequest) object, tClass);
        }
        if (object instanceof RpcResponse) {
            return handleResponse((RpcResponse) object, tClass);
        }
        return object;
    }

    private <T> T handleResponse(RpcResponse response, Class<T> tClass) {
        // 处理响应数据
        Class<?> dataType = response.getDataType();
        if(!dataType.isAssignableFrom(response.getData().getClass())){
            response.setData(JSONObject.toJavaObject((JSONObject) response.getData(),dataType));
        }
        return tClass.cast(response);
    }

    private <T> T handleRequest(RpcRequest request, Class<T> tClass) {
        Class<?>[] parameterTypes = request.getTypes();
        Object[] args = request.getArgs();

        // 循环处理每个参数的类型
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> clazz = parameterTypes[i];
            // 如果类型不同，则重新处理一下类型
            if (!clazz.isAssignableFrom(args[i].getClass())) {
                args[i] = JSONObject.toJavaObject((JSONObject) request.getArgs()[i],request.getTypes()[i]);
            }
        }
        return tClass.cast(request);
    }
}
