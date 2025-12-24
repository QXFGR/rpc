# RPC Framework Project Documentation

This is an implementation of a Remote Procedure Call (RPC) framework based on Java, supporting communication through Socket and Netty. This project is suitable for remote invocation scenarios between services in distributed systems.

## Project Structure

- **rpc-api**: Defines service interfaces `HelloService` and `UserService`.
- **rpc-common**: Contains the common model class `User`.
- **rpc-consumer**: Client test class `TestClient`.
- **rpc-core**: Core functional module, including communication, protocols, proxies, registration, and other functions.
- **rpc-provider**: Service provider implementation classes `HelloServiceImpl` and `UserServiceImpl`, along with the service startup class `TestServer`.

## Core Features

- Supports synchronous remote method invocation.
- Provides two communication methods based on Socket and Netty.
- Uses Java serialization mechanisms to transmit requests and responses.
- Supports local service registration and discovery.
- Supports multiple load balancing strategies: random, round-robin, and adaptive (dynamically adjusts weights based on performance metrics).

## Usage Instructions

### Starting the Server

Run the `main` method of the `TestServer` class to start the server:

```java
public class TestServer {
    public static void main(String[] args) {
        // Start the server
    }
}
```

### Starting the Client

Run the `main` method of the `TestClient` class to start the client and send requests:

```java
public class TestClient {
    public static void main(String[] args) throws InterruptedException {
        // Send requests
    }
}
```

### Service Interface Implementation

- `HelloServiceImpl` implements the `sayHello(User user)` method of the `HelloService` interface.
- `UserServiceImpl` implements the `print(User user)` method of the `UserService` interface.

## Module Details

### rpc-core

#### Protocol

- `ProtocolMessage<T>`: Encapsulates protocol message headers and bodies.
- `ProtocolConstant`: Defines protocol constants.

#### Request and Response

- `RpcRequest`: Encapsulates information about the remote call, including interface name, method name, and parameters.
- `RpcResponse<T>`: Encapsulates the result status, message, and data of the call.

#### Client

- `RpcClient`: Client interface defining the `sendRequest` method.
- `SocketRpcClient`: Socket-based client implementation.
- `NettyRpcClient`: Netty-based client implementation.
- `RpcClientProxy`: Dynamic proxy class used to generate proxy objects for remote interfaces.

#### Server

- `RpcServer`: Server interface defining the `doStart` method.
- `SocketRpcServer`: Socket-based server implementation.
- `NettyRpcServer`: Netty-based server implementation.
- `WorkThread`: Worker thread responsible for handling client requests.

#### Registry

- `LocalRegistry`: Local service registry managing mappings between service names and instances.

#### Load Balancing

- `LoadBalancer`: Load balancer interface defining the `select` method.
- `RandomLoadBalancer`: Random load balancing strategy.
- `RoundRobinLoadBalancer`: Round-robin load balancing strategy.
- `AdaptiveLoadBalancer`: Adaptive load balancing strategy that dynamically adjusts weights based on service node performance metrics (response time, success rate) for intelligent traffic distribution.

## Extensibility

This project can be extended to support additional communication protocols, serialization methods, and registry centers (e.g., ZooKeeper, Eureka).

## License

This project is licensed under the MIT License. Please refer to the `LICENSE` file for more details.