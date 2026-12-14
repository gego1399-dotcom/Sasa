package com.pichillilorenzo.flutter_inappwebview_android.types;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;

/* loaded from: classes.dex */
public interface IChannelDelegate extends d, Disposable {
    MethodChannel getChannel();

    @Override // io.flutter.plugin.common.d
    /* synthetic */ void onMethodCall(MethodCall methodCall, MethodChannel.Result result);
}
