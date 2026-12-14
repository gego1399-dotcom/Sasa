package com.pichillilorenzo.flutter_inappwebview_android.types;

import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public interface ICallbackResult<T> extends MethodChannel.Result {
    T decodeResult(Object obj);

    void defaultBehaviour(T t9);

    @Override // io.flutter.plugin.common.MethodChannel.Result
    /* synthetic */ void error(String str, String str2, Object obj);

    boolean nonNullSuccess(T t9);

    @Override // io.flutter.plugin.common.MethodChannel.Result
    /* synthetic */ void notImplemented();

    boolean nullSuccess();

    @Override // io.flutter.plugin.common.MethodChannel.Result
    /* synthetic */ void success(Object obj);
}
