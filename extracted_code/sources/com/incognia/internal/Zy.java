package com.incognia.internal;

import android.content.Context;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class Zy implements M1 {

    /* renamed from: W, reason: collision with root package name */
    public static final String f36866W;

    /* renamed from: b, reason: collision with root package name */
    public static final String f36867b;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36868f9;
    public static final String sVU;

    static {
        f36867b = (String) wGk.UJ.getValue();
        f36866W = (String) wGk.f38500d.getValue();
        f36868f9 = (String) wGk.VKu.getValue();
        sVU = (String) wGk.jQN.getValue();
    }

    @Override // com.incognia.internal.M1
    public final boolean W() {
        return false;
    }

    @Override // com.incognia.internal.M1
    public final int b() {
        return 7;
    }

    @Override // com.incognia.internal.M1
    public final void b(Context context) {
        QHn.f36286b.b(CollectionsKt.h0(CollectionsKt.h0(CollectionsKt.listOf(f36867b, f36868f9), VD2.b(f36866W)), VD2.b(sVU)));
    }
}
