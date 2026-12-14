package com.deliveryhero.dh_adtech_sdk_flutter.logger;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26684a;

    public /* synthetic */ a(int i10) {
        this.f26684a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit invokeSuspend$lambda$0;
        Unit invokeSuspend$lambda$02;
        Unit invokeSuspend$lambda$03;
        Result result = (Result) obj;
        switch (this.f26684a) {
            case 0:
                invokeSuspend$lambda$0 = AdtechSDKLoggerAdapter$debug$1.invokeSuspend$lambda$0(result);
                return invokeSuspend$lambda$0;
            case 1:
                invokeSuspend$lambda$02 = AdtechSDKLoggerAdapter$error$1.invokeSuspend$lambda$0(result);
                return invokeSuspend$lambda$02;
            default:
                invokeSuspend$lambda$03 = AdtechSDKLoggerAdapter$info$1.invokeSuspend$lambda$0(result);
                return invokeSuspend$lambda$03;
        }
    }
}
