package com.google.android.gms.internal.measurement;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.j8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2213j8 extends W7 implements InterfaceC2123a8 {

    /* renamed from: g, reason: collision with root package name */
    public static final Z7 f30281g = new Z7();

    /* renamed from: f, reason: collision with root package name */
    public final Exception f30282f;

    public C2213j8(UUID uuid, String str, Z7 z72, C2302s8 c2302s8) {
        super("<missing root>", uuid, str, c2302s8);
        this.f30282f = z72;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final InterfaceC2312t8 T0(String str, AbstractC2273p8 abstractC2273p8, C2302s8 c2302s8) {
        AtomicReference atomicReference = AbstractC2173f8.f30202a;
        return g2(str, abstractC2273p8, true, c2302s8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123a8
    public final C2223k8 g2(String str, AbstractC2273p8 abstractC2273p8, boolean z5, C2302s8 c2302s8) {
        if (z5) {
            AtomicReference atomicReference = AbstractC2173f8.f30202a;
        }
        return new C2223k8(str, this, abstractC2273p8, z5, c2302s8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123a8
    public final Exception w() {
        return this.f30282f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final AbstractC2273p8 x() {
        return C2263o8.f30343e;
    }
}
