package com.oppwa.mobile.connect.provider;

import java.util.function.Supplier;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Supplier {
    @Override // java.util.function.Supplier
    public final Object get() {
        IllegalStateException a2;
        a2 = OppwaInitProvider.a();
        return a2;
    }
}
