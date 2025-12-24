# RPC 框架项目文档

这是一个基于 Java 的远程过程调用（RPC）框架的实现，支持通过 Socket 和 Netty 进行通信。该项目适用于分布式系统中服务间的远程调用场景。

## 项目结构

- **rpc-api**：定义了服务接口 `HelloService` 和 `UserService`。
- **rpc-common**：包含通用模型类 `User`。
- **rpc-consumer**：客户端测试类 `TestClient`。
- **rpc-core**：核心功能模块，包括通信、协议、代理、注册等功能。
- **rpc-provider**：服务提供方实现类 `HelloServiceImpl` 和 `UserServiceImpl`，以及服务启动类 `TestServer`。

## 核心功能

- 支持同步远程方法调用。
- 提供基于 Socket 和 Netty 的两种通信方式。
- 使用 Java 序列化机制传输请求和响应。
- 支持服务本地注册与发现。
- 支持多种负载均衡策略：随机、轮询、自适应（基于性能指标动态调整权重）。

## 使用说明

### 启动服务端

运行 `TestServer` 类的 `main` 方法以启动服务端：

```java
public class TestServer {
    public static void main(String[] args) {
        // 启动服务
    }
}
```

### 启动客户端

运行 `TestClient` 类的 `main` 方法以启动客户端并发送请求：

```java
public class TestClient {
    public static void main(String[] args) throws InterruptedException {
        // 发送请求
    }
}
```

### 服务接口实现

- `HelloServiceImpl` 实现了 `HelloService` 接口的方法 `sayHello(User user)`。
- `UserServiceImpl` 实现了 `UserService` 接口的方法 `print(User user)`。

## 模块详情

### rpc-core

#### 协议

- `ProtocolMessage<T>`：封装协议消息头和消息体。
- `ProtocolConstant`：定义协议常量。

#### 请求与响应

- `RpcRequest`：封装远程调用的接口名、方法名、参数等信息。
- `RpcResponse<T>`：封装调用结果的状态、消息和数据。

#### 客户端

- `RpcClient`：客户端接口，定义 `sendRequest` 方法。
- `SocketRpcClient`：基于 Socket 的客户端实现。
- `NettyRpcClient`：基于 Netty 的客户端实现。
- `RpcClientProxy`：动态代理类，用于生成远程接口的代理对象。

#### 服务端

- `RpcServer`：服务端接口，定义 `doStart` 方法。
- `SocketRpcServer`：基于 Socket 的服务端实现。
- `NettyRpcServer`：基于 Netty 的服务端实现。
- `WorkThread`：处理客户端请求的工作线程。

#### 注册中心

- `LocalRegistry`：本地服务注册中心，管理服务名称与实例的映射。

#### 负载均衡

- `LoadBalancer`：负载均衡器接口，定义 `select` 方法。
- `RandomLoadBalancer`：随机负载均衡策略。
- `RoundRobinLoadBalancer`：轮询负载均衡策略。
- `AdaptiveLoadBalancer`：自适应负载均衡策略，根据服务节点的性能指标（响应时间、成功率）动态调整权重，实现智能流量分配。

## 扩展性

该项目可以扩展以支持更多通信协议、序列化方式以及注册中心（如 ZooKeeper、Eureka 等）。

## 许可证

该项目遵循 MIT 许可证。请查看 `LICENSE` 文件获取详细信息。