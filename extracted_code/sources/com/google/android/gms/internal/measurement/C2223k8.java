package com.google.android.gms.internal.measurement;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.k8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2223k8 extends AbstractC2133b8 implements InterfaceC2123a8 {

    /* renamed from: g, reason: collision with root package name */
    public final Exception f30290g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f30291h;

    /* JADX WARN: Multi-variable type inference failed */
    public C2223k8(String str, InterfaceC2123a8 interfaceC2123a8, AbstractC2273p8 abstractC2273p8, boolean z5, C2302s8 c2302s8) {
        super("<missing root>:".concat(str), (W7) interfaceC2123a8, AbstractC2273p8.a(abstractC2273p8, C2263o8.f30344f), c2302s8);
        this.f30290g = interfaceC2123a8.w();
        this.f30291h = z5;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final InterfaceC2312t8 T0(String str, AbstractC2273p8 abstractC2273p8, C2302s8 c2302s8) {
        AtomicReference atomicReference = AbstractC2173f8.f30202a;
        return g2(str, abstractC2273p8, true, c2302s8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123a8
    public final C2223k8 g2(String str, AbstractC2273p8 abstractC2273p8, boolean z5, C2302s8 c2302s8) {
        boolean z6 = this.f30291h;
        if (z5 && !z6) {
            AtomicReference atomicReference = AbstractC2173f8.f30202a;
        }
        boolean z10 = true;
        if ((!z5 || z6) && !z6) {
            z10 = false;
        }
        return new C2223k8(str, this, abstractC2273p8, z10, c2302s8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123a8
    public final Exception w() {
        return this.f30290g;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final AbstractC2273p8 z() {
        return C2263o8.f30343e;
    }

    public C2223k8(UUID uuid, String str, String str2, AbstractC2273p8 abstractC2273p8, Z7 z72, C2302s8 c2302s8) {
        super("<missing root>:".concat(str2), uuid, str, AbstractC2273p8.a(abstractC2273p8, C2263o8.f30344f), c2302s8);
        this.f30290g = z72;
        this.f30291h = false;
    }
}
