# Adapter

## 场景

新订单系统统一依赖 `PaymentGateway` 支付接口，但已有银行 SDK 只提供 `LegacyBankClient`，并且金额单位是分。适配器负责把新接口请求转换成旧接口能理解的调用。

## 关键点

- `PaymentGateway` 是目标接口。
- `LegacyBankClient` 是已有旧系统能力。
- `LegacyBankPaymentAdapter` 封装字段转换和调用转换。

## 适用场景

- 需要复用旧系统或第三方 SDK。
- 新旧接口不兼容，但业务语义一致。
- 想隔离外部接口变化。

## 代价

适配器会增加一层间接调用。如果旧接口语义和新接口差异过大，适配器可能变得复杂。
