package com.jasonlat.dot.ltzf.factory;

import com.jasonlat.dot.ltzf.payments.nativepay.NativePayService;

public interface PayFactory {

    NativePayService nativePayService();
}
