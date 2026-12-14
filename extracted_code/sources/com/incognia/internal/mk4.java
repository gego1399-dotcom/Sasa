package com.incognia.internal;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class mk4 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37707b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk4(boolean z5) {
        super(0);
        this.f37707b = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dGS dgs = ((Q6I) X8.W()).f36259K;
        boolean z5 = this.f37707b;
        if (!Intrinsics.areEqual(Boolean.valueOf(z5), (Boolean) dgs.f37097b.get())) {
            QHn.f36286b.b(dGS.sVU, Boolean.valueOf(z5));
            dgs.f37097b.set(Boolean.valueOf(z5));
            Iterator it = dgs.f37098f9.iterator();
            while (it.hasNext()) {
                ((YKm) it.next()).b(z5);
            }
        }
        return Unit.INSTANCE;
    }
}
