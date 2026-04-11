package com.jasonlat.dot.ltzf.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "pay.config.ltzf", ignoreInvalidFields = true)
public class PayAutoConfigProperties {


    /** 开发者ID */
    private String appId;
    /** 商户号ID */
    private String merchantId;
    /** 商户秘钥 */
    private String partnerKey;

    private boolean enable = false;

    private boolean appPayEnable = false;
    private boolean h5PayEnable = false;
    private boolean nativePayEnable = false;
    private boolean jsPayEnable = false;
    private boolean jumpH5PayEnable = false;

}
