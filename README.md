# 蓝兔支付 Spring Boot Starter

蓝兔支付 Java SDK，为 Java 应用提供便捷的支付功能集成，支持扫码支付、H5支付、APP支付、JSAPI支付、跳转H5支付等多种支付方式。

## 功能特性

- **多种支付方式**：支持扫码支付（Native）、H5支付、APP支付、JSAPI支付、跳转H5支付
- **Spring Boot Starter**：开箱即用，配置简单
- **自动装配**：基于 Spring Boot 自动配置机制，智能装配所需支付服务
- **签名验证**：内置 MD5 签名/验签工具，保障交易安全
- **回调通知**：提供支付/退款回调通知模型，方便快速接入

## 环境要求

- JDK 17+
- Spring Boot 2.3.12.RELEASE

## 安装使用

### 1. 添加 Maven 依赖

```xml
<dependency>
    <groupId>com.jasonlat.dot</groupId>
    <artifactId>pay-spring-boot-starter</artifactId>
    <version>1.0</version>
</dependency>
```

### 2. 配置 application.yml

```yaml
pay:
  config:
    ltzf:
      # 开发者ID（可选，如未设置则使用接口传入值）
      app-id: your-app-id
      # 商户号ID
      merchant-id: your-merchant-id
      # 商户秘钥
      partner-key: your-partner-key
      # 是否启用蓝兔支付（必须设为 true）
      enable: true
      # 启用扫码支付服务
      native-pay-enable: true
      # 启用H5支付服务
      h5-pay-enable: true
      # 启用APP支付服务
      app-pay-enable: true
      # 启用JSAPI支付服务
      js-pay-enable: true
      # 启用跳转H5支付服务
      jump-h5-pay-enable: true
```

## 支付方式

### 扫码支付（Native）

适用于 PC 网站，用户扫描二维码完成支付。

```java
@Autowired
private NativePayService nativePayService;

public void nativePayDemo() throws Exception {
    PrepayRequest request = new PrepayRequest();
    request.setOutTradeNo("T" + System.currentTimeMillis());
    request.setTotalFee("0.01");  // 支付金额（元）
    request.setBody("测试商品");
    request.setNotifyUrl("https://your-domain.com/pay/notify");
    
    PrepayResponse response = nativePayService.prepay(request);
    System.out.println("二维码地址：" + response.getCodeUrl());
}
```

### H5支付

适用于移动端 H5 页面调起微信/支付宝。

```java
@Autowired
private H5PayService h5PayService;

public void h5PayDemo() throws Exception {
    PrepayRequest request = new PrepayRequest();
    request.setOutTradeNo("T" + System.currentTimeMillis());
    request.setTotalFee("0.01");
    request.setBody("测试商品");
    request.setNotifyUrl("https://your-domain.com/pay/notify");
    request.setReturnUrl("https://your-domain.com/pay/return");  // 支付完成跳转地址
    
    PrepayResponse response = h5PayService.prepay(request);
    System.out.println("H5支付地址：" + response.getPayUrl());
}
```

### APP支付

适用于 iOS/Android 原生 APP。

```java
@Autowired
private AppPayService appPayService;

public void appPayDemo() throws Exception {
    PrepayRequest request = new PrepayRequest();
    request.setOutTradeNo("T" + System.currentTimeMillis());
    request.setTotalFee("0.01");
    request.setBody("测试商品");
    request.setNotifyUrl("https://your-domain.com/pay/notify");
    request.setAppId("your-app-id");  // 微信开放平台AppID
    
    PrepayResponse response = appPayService.prepay(request);
    System.out.println("APP调起参数：" + response.getPartnerId());
}
```

### JSAPI支付

适用于微信小程序或公众号内网页支付。

```java
@Autowired
private JSPayService jsPayService;

public void jsApiPayDemo() throws Exception {
    PrepayRequest request = new PrepayRequest();
    request.setOutTradeNo("T" + System.currentTimeMillis());
    request.setTotalFee("0.01");
    request.setBody("测试商品");
    request.setNotifyUrl("https://your-domain.com/pay/notify");
    request.setOpenid("user-openid");  // 用户openid
    
    PrepayResponse response = jsPayService.prepay(request);
    System.out.println("JSAPI调起参数：" + response.getPaySign());
}
```

### 跳转H5支付

生成跳转链接，适用于从App跳转至H5页面支付。

```java
@Autowired
private JumpH5PayService jumpH5PayService;

public void jumpH5PayDemo() throws Exception {
    PrepayRequest request = new PrepayRequest();
    request.setOutTradeNo("T" + System.currentTimeMillis());
    request.setTotalFee("0.01");
    request.setBody("测试商品");
    request.setNotifyUrl("https://your-domain.com/pay/notify");
    request.setReturnUrl("https://your-domain.com/pay/return");
    
    PrepayResponse response = jumpH5PayService.prepay(request);
    System.out.println("跳转H5链接：" + response.getPayUrl());
}
```

## 订单查询

所有支付服务均支持订单查询：

```java
public void queryOrderDemo() throws Exception {
    QueryOrderByOutTradeNoRequest request = new QueryOrderByOutTradeNoRequest();
    request.setOutTradeNo("T123456789");
    
    QueryOrderByOutTradeNoResponse response = nativePayService.queryOrderByOutTradeNo(request);
    System.out.println("订单状态：" + response.getTradeState());
}
```

## 退款接口

### 发起退款

```java
public void refundDemo() throws Exception {
    RefundOrderRequest request = new RefundOrderRequest();
    request.setOutTradeNo("T123456789");       // 原订单号
    request.setOutRefundNo("R" + System.currentTimeMillis());  // 退款单号
    request.setRefundFee("0.01");              // 退款金额
    request.setRefundDesc("用户申请退款");
    request.setNotifyUrl("https://your-domain.com/pay/refund-notify");
    
    RefundOrderResponse response = nativePayService.refundOrder(request);
    System.out.println("退款状态：" + response.getCode());
}
```

### 查询退款结果

```java
public void queryRefundDemo() throws Exception {
    GetRefundOrderRequest request = new GetRefundOrderRequest();
    request.setOutRefundNo("R123456789");
    
    GetRefundOrderResponse response = nativePayService.getRefundOrder(request);
    System.out.println("退款状态：" + response.getRefundState());
}
```

## 回调通知处理

### 支付回调

```java
@PostMapping("/pay/notify")
public String payNotify(@RequestBody PayNotifyRequest notify) {
    // 1. 验证签名（建议自行实现）
    
    // 2. 处理支付成功逻辑
    if ("0".equals(notify.getCode())) {
        String orderNo = notify.getOutTradeNo();    // 商户订单号
        String payNo = notify.getPayNo();            // 支付流水号
        String totalFee = notify.getTotalFee();      // 支付金额
        String payChannel = notify.getPayChannel();  // 支付渠道
        String tradeType = notify.getTradeType();    // 支付类型
        
        // TODO: 更新订单状态等业务逻辑
    }
    
    return "success";
}
```

### 退款回调

```java
@PostMapping("/pay/refund-notify")
public String refundNotify(@RequestBody RefundNotifyRequest notify) {
    if ("0".equals(notify.getCode())) {
        String outTradeNo = notify.getOutTradeNo();    // 原订单号
        String outRefundNo = notify.getOutRefundNo();   // 退款单号
        String refundFee = notify.getRefundFee();       // 退款金额
        
        // TODO: 更新退款状态等业务逻辑
    }
    
    return "success";
}
```

## 配置参数说明

| 配置项 | 说明 | 必填 |
|--------|------|------|
| pay.config.ltzf.app-id | 开发者ID | 否 |
| pay.config.ltzf.merchant-id | 商户号ID | 是 |
| pay.config.ltzf.partner-key | 商户秘钥 | 是 |
| pay.config.ltzf.enable | 是否启用（必须为true） | 是 |
| pay.config.ltzf.native-pay-enable | 启用扫码支付 | 否 |
| pay.config.ltzf.h5-pay-enable | 启用H5支付 | 否 |
| pay.config.ltzf.app-pay-enable | 启用APP支付 | 否 |
| pay.config.ltzf.js-pay-enable | 启用JSAPI支付 | 否 |
| pay.config.ltzf.jump-h5-pay-enable | 启用跳转H5支付 | 否 |

## 回调通知字段说明

### PayNotifyRequest 支付回调

| 字段 | 说明 |
|------|------|
| code | 支付结果：0-成功，1-失败 |
| timestamp | 时间戳 |
| mch_id | 商户号 |
| order_no | 系统订单号 |
| out_trade_no | 商户订单号 |
| pay_no | 微信/支付宝订单号 |
| total_fee | 支付金额 |
| pay_channel | 支付渠道：alipay/ wxpay |
| trade_type | 支付类型：NATIVE/H5/APP/JSAPI/MINIPROGRAM |
| success_time | 支付成功时间 |
| attach | 附加数据 |
| openid | 用户openid |

### RefundNotifyRequest 退款回调

| 字段 | 说明 |
|------|------|
| code | 退款结果：0-成功，1-失败 |
| timestamp | 时间戳 |
| mch_id | 商户号 |
| order_no | 系统订单号 |
| out_trade_no | 商户订单号 |
| pay_no | 支付单号 |
| refund_no | 系统退款单号 |
| out_refund_no | 商户退款单号 |
| pay_channel | 退款渠道 |
| refund_fee | 退款金额 |
| success_time | 退款完成时间 |

## 注意事项

1. **金额单位**：所有金额参数以分为单位（如 0.01 元需传 "1"）
2. **签名验证**：生产环境建议对回调通知进行签名验证，防止伪造
3. **幂等处理**：退款等操作建议做好幂等处理
4. **异常捕获**：SDK 方法均抛出 Exception，使用时注意异常捕获
5. **配置启用**：使用前需设置 `enable: true` 并启用对应支付服务

## 技术支持

- 作者：jasonlat
- 邮箱：lijiaqiang1024@163.com
- GitHub：https://github.com/jasonlat-dot
