package com.incognia.internal;

import com.incognia.Callback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class qjE extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Callback f37953W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37954b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ String f37955f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjE(int i10, Callback callback, String str) {
        super(0);
        this.f37954b = i10;
        this.f37953W = callback;
        this.f37955f9 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        pl2 pl2Var = mXi.f37696b;
        mXi.f9(this.f37954b);
        this.f37953W.onCompleted(this.f37955f9);
        return Unit.INSTANCE;
    }
}
