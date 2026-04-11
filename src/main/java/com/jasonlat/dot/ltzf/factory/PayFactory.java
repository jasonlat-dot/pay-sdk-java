package com.jasonlat.dot.ltzf.factory;

import com.jasonlat.dot.ltzf.payments.app.AppPayService;
import com.jasonlat.dot.ltzf.payments.h5.H5PayService;
import com.jasonlat.dot.ltzf.payments.jsapi.JSPayService;
import com.jasonlat.dot.ltzf.payments.jump_h5.JumpH5PayService;
import com.jasonlat.dot.ltzf.payments.nativepay.NativePayService;

public interface PayFactory {

    NativePayService nativePayService();

    H5PayService h5PayService();

    AppPayService appPayService();

    JSPayService jsPayService();

    JumpH5PayService jumpH5PayService();
}
