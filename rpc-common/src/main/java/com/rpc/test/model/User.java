package com.rpc.test.model;

import java.io.Serializable;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 测试 实体
 * @date 2025/6/28 18:08
 */
public class User implements Serializable {

    public String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
