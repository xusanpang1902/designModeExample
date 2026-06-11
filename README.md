# Java Design Pattern Examples

这个项目通过贴近业务的 Java 示例学习设计模式。每个模式都包含：

- 业务场景
- 核心角色类
- 可运行 Demo
- JUnit 测试
- 模式说明 README

## 环境

- Java 17
- Maven 3.8+
- JUnit 5

## 运行测试

```bash
mvn test
```

## 示例清单

- `creational/singleton`: 单例模式，系统配置中心
- `creational/factorymethod`: 工厂方法模式，不同物流渠道创建
- `creational/builder`: 建造者模式，订单对象构建
- `creational/prototype`: 原型模式，活动模板复制
- `structural/adapter`: 适配器模式，旧银行支付 SDK 接入
- `structural/decorator`: 装饰器模式，小票打印动态增强
- `structural/proxy`: 代理模式，远程商品查询缓存
- `structural/facade`: 外观模式，下单结算流程封装
- `behavioral/strategy`: 策略模式，订单折扣计算
- `behavioral/observer`: 观察者模式，订单状态通知
- `behavioral/templatemethod`: 模板方法模式，订单导出流程复用
- `behavioral/command`: 命令模式，库存动作封装和记录
- `behavioral/state`: 状态模式，订单状态流转

## 学习建议

先运行每个包下的 `*Demo` 类，再查看同包的 `README.md`。测试代码位于 `src/test/java`，用于验证每个模式的关键行为。
