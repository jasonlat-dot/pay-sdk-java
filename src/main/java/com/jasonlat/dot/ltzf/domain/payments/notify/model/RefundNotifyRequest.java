package com.jasonlat.dot.ltzf.domain.payments.notify.model;

/**
 * @author jasonlat
 * 2026-04-11  18:25
 */
import lombok.Data;

/**
 * 退款回调通知参数
 */
@Data
public class RefundNotifyRequest {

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
     * 支付单号
     */
    private String pay_no;

    /**
     * 系统退款单号
     */
    private String refund_no;

    /**
     * 商户退款单号
     */
    private String out_refund_no;

    /**
     * 退款渠道 alipay-支付宝 wxpay-微信支付
     */
    private String pay_channel;

    /**
     * 退款金额
     */
    private String refund_fee;

    /**
     * 签名
     */
    private String sign;

    /**
     * 退款完成时间
     */
    private String success_time;
}
