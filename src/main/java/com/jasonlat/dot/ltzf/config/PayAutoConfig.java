package com.jasonlat.dot.ltzf.config;


import com.jasonlat.dot.ltzf.domain.factory.Configuration;
import com.jasonlat.dot.ltzf.domain.factory.PayFactory;
import com.jasonlat.dot.ltzf.domain.factory.defaults.DefaultPayFactory;
import com.jasonlat.dot.ltzf.domain.payments.app.AppPayService;
import com.jasonlat.dot.ltzf.domain.payments.h5.H5PayService;
import com.jasonlat.dot.ltzf.domain.payments.jsapi.JSPayService;
import com.jasonlat.dot.ltzf.domain.payments.jump_h5.JumpH5PayService;
import com.jasonlat.dot.ltzf.domain.payments.nativepay.NativePayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@Slf4j
@org.springframework.context.annotation.Configuration
@EnableConfigurationProperties(PayAutoConfigProperties.class)
public class PayAutoConfig {

    @Bean(name = "payFactory")
    @ConditionalOnProperty(value = "pay.config.ltzf.enable", havingValue = "true", matchIfMissing = false)
    public PayFactory payFactory(PayAutoConfigProperties properties) {
        Configuration configuration = new Configuration(
                properties.getAppId(),
                properties.getMerchantId(),
                properties.getPartnerKey()
        );

        return new DefaultPayFactory(configuration);
    }

    @Bean(name = "nativePayService")
    @ConditionalOnProperty(value = "pay.config.ltzf.native-pay-enable", havingValue = "true", matchIfMissing = false)
    public NativePayService nativePayService(PayFactory payFactory) {
        log.info("蓝兔支付 SDK 启动成功，扫码支付服务已装配");
        return payFactory.nativePayService();
    }

    @Bean(name = "h5PayService")
    @ConditionalOnProperty(value = "pay.config.ltzf.h5-pay-enable", havingValue = "true", matchIfMissing = false)
    public H5PayService h5PayService(PayFactory payFactory) {
        log.info("蓝兔支付 SDK 启动成功，H5支付服务已装配");
        return payFactory.h5PayService();
    }

    @Bean(name = "jsPayService")
    @ConditionalOnProperty(value = "pay.config.ltzf.js-pay-enable", havingValue = "true", matchIfMissing = false)
    public JSPayService jsPayService(PayFactory payFactory) {
        log.info("蓝兔支付 SDK 启动成功，JSAPI支付服务已装配");
        return payFactory.jsPayService();
    }

    @Bean(name = "appPayService")
    @ConditionalOnProperty(value = "pay.config.ltzf.app-pay-enable", havingValue = "true", matchIfMissing = false)
    public AppPayService appPayService(PayFactory payFactory) {
        log.info("蓝兔支付 SDK 启动成功，APP支付服务已装配");
        return payFactory.appPayService();
    }

    @Bean(name = "jumpH5PayService")
    @ConditionalOnProperty(value = "pay.config.ltzf.jump-h5-pay-enable", havingValue = "true", matchIfMissing = false)
    public JumpH5PayService jumpH5PayService(PayFactory payFactory) {
        log.info("蓝兔支付 SDK 启动成功，跳转H5支付服务已装配");
        return payFactory.jumpH5PayService();
    }

}
