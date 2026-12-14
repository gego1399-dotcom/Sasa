package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* renamed from: com.google.android.gms.internal.measurement.l8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2233l8 extends AbstractC2133b8 {

    /* renamed from: g, reason: collision with root package name */
    public static final C2233l8 f30304g;

    static {
        UUID randomUUID = UUID.randomUUID();
        f30304g = new C2233l8("<skip trace>", randomUUID, W7.a(randomUUID), C2263o8.f30343e, AbstractC2173f8.c());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final InterfaceC2312t8 T0(String str, AbstractC2273p8 abstractC2273p8, C2302s8 c2302s8) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final AbstractC2273p8 z() {
        return C2263o8.f30343e;
    }
}
