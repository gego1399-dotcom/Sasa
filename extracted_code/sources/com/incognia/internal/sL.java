package com.incognia.internal;

import com.incognia.Callback;
import com.incognia.RequestTokenWithStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class sL extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Callback f38078W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38079b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ RequestTokenWithStatus f38080f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sL(int i10, Callback callback, RequestTokenWithStatus requestTokenWithStatus) {
        super(0);
        this.f38079b = i10;
        this.f38078W = callback;
        this.f38080f9 = requestTokenWithStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        pl2 pl2Var = mXi.f37696b;
        mXi.f9(this.f38079b);
        this.f38078W.onCompleted(this.f38080f9);
        return Unit.INSTANCE;
    }
}
