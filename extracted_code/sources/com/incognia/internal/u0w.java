package com.incognia.internal;

import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final /* synthetic */ class u0w extends kotlin.jvm.internal.i implements Function1 {
    public u0w(cFV cfv) {
        super(1, 0, cFV.class, cfv, "isLocationAccurate", "isLocationAccurate(Lcom/incognia/internal/os/location/Location;)Z");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((cFV) this.receiver).getClass();
        return Boolean.valueOf(((BGx) obj).f35198f9 <= cFV.f37022H);
    }
}
