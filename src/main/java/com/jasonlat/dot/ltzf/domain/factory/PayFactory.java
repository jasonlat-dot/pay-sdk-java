package com.jasonlat.dot.ltzf.domain.factory;

import com.jasonlat.dot.ltzf.domain.payments.app.AppPayService;
import com.jasonlat.dot.ltzf.domain.payments.h5.H5PayService;
import com.jasonlat.dot.ltzf.domain.payments.jsapi.JSPayService;
import com.jasonlat.dot.ltzf.domain.payments.jump_h5.JumpH5PayService;
import com.jasonlat.dot.ltzf.domain.payments.nativepay.NativePayService;

public interface PayFactory {

    NativePayService nativePayService();

    H5PayService h5PayService();

    AppPayService appPayService();

    JSPayService jsPayService();

    JumpH5PayService jumpH5PayService();
}
