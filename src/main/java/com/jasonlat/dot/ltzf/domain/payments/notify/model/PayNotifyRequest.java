package com.jasonlat.dot.ltzf.domain.payments.notify.model;

/**
 * @author jasonlat
 */
import lombok.Data;

/**
 * 蓝兔支付 / 支付回调通知参数
 */
@Data
public class PayNotifyRequest {

    /**
     * 支付结果 0-成功 1-失败
     */
    private String code;

    /**
     * 时间戳
     */
    private String timestamp;

    /**
     * 商户号
     */
    private String mch_id;

    /**
     * 系统订单号
     */
    private String order_no;

    /**
     * 商户订单号
     */
    private String out_trade_no;

    /**
     * 微信/支付宝支付订单号
     */
    private String pay_no;

    /**
     * 支付金额
     */
    private String total_fee;

    /**
     * 签名
     */
    private String sign;

    /**
     * 支付渠道 alipay-支付宝 wxpay-微信支付
     */
    private String pay_channel;

    /**
     * 支付类型 NATIVE/H5/APP/JSAPI/MINIPROGRAM
     */
    private String trade_type;

    /**
     * 支付成功时间
     */
    private String success_time;

    /**
     * 附加数据
     */
    private String attach;

    /**
     * 支付者openid
     */
    private String openid;
}