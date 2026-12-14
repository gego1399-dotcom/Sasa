package com.incognia.internal;

import com.incognia.Callback;
import com.incognia.Incognia;
import com.incognia.RequestTokenStatus;
import com.incognia.RequestTokenWithStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class nNo extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f37738W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37739b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f37740f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nNo(int i10, int i11, Callback callback) {
        super(1);
        this.f37739b = i10;
        this.f37738W = i11;
        this.f37740f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RequestTokenWithStatus requestTokenWithStatus = (RequestTokenWithStatus) obj;
        pl2 pl2Var = mXi.f37696b;
        mXi.f9(this.f37739b);
        Incognia.INSTANCE.runOnMainThread(new qjE(this.f37738W, this.f37740f9, requestTokenWithStatus.getStatus() == RequestTokenStatus.SUCCESS ? requestTokenWithStatus.getToken() : null));
        return Unit.INSTANCE;
    }
}
