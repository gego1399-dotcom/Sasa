package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class n2I extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ long f37717W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cFV f37718b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2I(cFV cfv, long j10) {
        super(1);
        this.f37718b = cfv;
        this.f37717W = j10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f37718b.f37030V.getClass();
        return Boolean.valueOf(System.currentTimeMillis() - ((BGx) obj).sVU <= this.f37717W);
    }
}
