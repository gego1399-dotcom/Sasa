package com.incognia.internal;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class r4 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L7E f37991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(L7E l7e) {
        super(0);
        this.f37991b = l7e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        L7E l7e = this.f37991b;
        De0 de0 = l7e.sVU;
        l7e.f35832f9.getClass();
        Long valueOf = Long.valueOf(SystemClock.elapsedRealtime());
        de0.getClass();
        QHn.f36286b.b(de0.f35338b, valueOf);
        return Unit.INSTANCE;
    }
}
