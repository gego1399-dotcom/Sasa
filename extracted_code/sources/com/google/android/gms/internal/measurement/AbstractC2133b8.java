package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* renamed from: com.google.android.gms.internal.measurement.b8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2133b8 extends W7 {

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC2273p8 f30157f;

    public AbstractC2133b8(String str, W7 w72, AbstractC2273p8 abstractC2273p8, C2302s8 c2302s8) {
        super(str, w72, c2302s8);
        P4.y.k(abstractC2273p8.f30366c);
        this.f30157f = abstractC2273p8;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2312t8
    public final AbstractC2273p8 x() {
        return AbstractC2273p8.a(this.f30157f, z());
    }

    public AbstractC2133b8(String str, UUID uuid, String str2, AbstractC2273p8 abstractC2273p8, C2302s8 c2302s8) {
        super(str, uuid, str2, c2302s8);
        P4.y.k(abstractC2273p8.f30366c);
        this.f30157f = abstractC2273p8;
    }
}
