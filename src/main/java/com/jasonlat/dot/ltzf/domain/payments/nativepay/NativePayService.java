package com.jasonlat.dot.ltzf.domain.payments.nativepay;

import com.jasonlat.dot.ltzf.domain.factory.Configuration;
import com.jasonlat.dot.ltzf.domain.payments.nativepay.model.*;
import org.apache.commons.lang3.StringUtils;
import retrofit2.Call;
import retrofit2.Response;


/**
 * 扫码支付服务
 * @author jasonlat
 */
public class NativePayService {

    private final Configuration configuration;
    private final INativePayApi nativePayApi;

    public NativePayService(Configuration configuration, INativePayApi nativePayApi) {
        this.configuration = configuration;
        this.nativePayApi = nativePayApi;
    }

    /**
     * 预支付接口 生成支付订单
     * @param request 请求入参
     * @return 支付订单信息
     * @throws Exception 异常
     */
    public PrepayResponse prepay(PrepayRequest request) throws Exception {
        // 0. 参数处理
        if (StringUtils.isBlank(request.getMchid())) {
            request.setMchid(configuration.getMerchantId());
        }
        // 1. 请求接口 & 签名
        Call<PrepayResponse> call = nativePayApi.prepay(
                request.getMchid(),
                request.getOutTradeNo(),
                request.getTotalFee(),
                request.getBody(),
                request.getTimestamp(),
                request.getNotifyUrl(),
                request.getTimeExpire(),
                request.getAttach(),
                request.createSign(configuration.getPartnerKey()));

        // 2. 获取数据
        Response<PrepayResponse> execute = call.execute();

        // 3. 返回结果
        return execute.body();
    }

    /**
     * 查询订单
     *
     * @param request 请求入参
     * @return 订单信息
     * @throws Exception 异常
     */
    public QueryOrderByOutTradeNoResponse queryOrderByOutTradeNo(QueryOrderByOutTradeNoRequest request) throws Exception {
        // 0. 参数处理
        if (StringUtils.isBlank(request.getMchid())) {
            request.setMchid(configuration.getMerchantId());
        }
        // 1. 请求接口 & 签名
        Call<QueryOrderByOutTradeNoResponse> call = nativePayApi.getPayOrder(
                request.getMchid(),
                request.getOutTradeNo(),
                request.getTimestamp(),
                request.createSign(configuration.getPartnerKey()));

        // 2. 获取数据
        retrofit2.Response<QueryOrderByOutTradeNoResponse> execute = call.execute();

        // 3. 返回结果
        return execute.body();
    }

    /**
     * 发起退单
     *
     * @param request 退单信息
     * @return 退单结果
     * @throws Exception 异常
     */
    public RefundOrderResponse refundOrder(RefundOrderRequest request) throws Exception {
        // 0. 参数处理
        if (StringUtils.isBlank(request.getMchid())) {
            request.setMchid(configuration.getMerchantId());
        }
        // 1. 请求接口 & 签名
        Call<RefundOrderResponse> call = nativePayApi.refundOrder(
                request.getMchid(),
                request.getOutTradeNo(),
                request.getOutRefundNo(),
                request.getTimestamp(),
                request.getRefundFee(),
                request.getRefundDesc(),
                request.getNotifyUrl(),
                request.createSign(configuration.getPartnerKey()));

        // 2. 获取数据
        retrofit2.Response<RefundOrderResponse> execute = call.execute();

        // 3. 返回结果
        return execute.body();
    }

    /**
     * 查询退单结果
     * @param request 请求参数
     * @return 退单信息
     * @throws Exception 异常
     */
    public GetRefundOrderResponse getRefundOrder(GetRefundOrderRequest request) throws Exception {
        // 0. 参数处理
        if (StringUtils.isBlank(request.getMchid())) {
            request.setMchid(configuration.getMerchantId());
        }
        // 1. 请求接口 & 签名
        Call<GetRefundOrderResponse> call = nativePayApi.getRefundOrder(
                request.getMchid(),
                request.getOutRefundNo(),
                request.getTimestamp(),
                request.createSign(configuration.getPartnerKey()));

        // 2. 获取数据
        retrofit2.Response<GetRefundOrderResponse> execute = call.execute();

        // 3. 返回结果
        return execute.body();
    }
}
