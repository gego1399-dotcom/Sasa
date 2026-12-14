package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2263o8 extends AbstractC2273p8 {

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC2273p8 f30343e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC2273p8 f30344f;

    static {
        AbstractC2273p8 b7 = new C2263o8(null, new y.U(0)).b();
        f30343e = b7;
        C2263o8 c2263o8 = new C2263o8(b7, new y.U(0));
        boolean z5 = !c2263o8.f30366c;
        Boolean bool = Boolean.TRUE;
        P4.y.w("Can't mutate after handing to trace", z5);
        P4.y.w("Key already present", !c2263o8.c());
        c2263o8.f30365b.put(AbstractC2273p8.f30363d, bool);
        f30344f = c2263o8.b();
    }
}
