package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class sV5 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public static final sV5 f38088b = new sV5();

    public sV5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        eSs.f37155b.get();
        zC b7 = X8.b();
        if (!Intrinsics.areEqual((String) b7.f38721W.f36367f9.get(), null)) {
            b7.b(dlT.f37120W, new HKV(b7, null));
        }
        return Unit.INSTANCE;
    }
}
