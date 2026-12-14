package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2059g0 extends AbstractC2061h0 {
    @Override // com.google.android.gms.internal.auth.AbstractC2061h0
    public final void a(long j10, Object obj) {
        N n = (N) ((Z) J0.d(j10, obj));
        if (n.f29371a) {
            n.f29371a = false;
        }
    }

    @Override // com.google.android.gms.internal.auth.AbstractC2061h0
    public final void b(long j10, Object obj, Object obj2) {
        Z z5 = (Z) J0.d(j10, obj);
        Z z6 = (Z) J0.d(j10, obj2);
        int size = z5.size();
        int size2 = z6.size();
        if (size > 0 && size2 > 0) {
            if (!((N) z5).f29371a) {
                z5 = z5.l(size2 + size);
            }
            z5.addAll(z6);
        }
        if (size > 0) {
            z6 = z5;
        }
        J0.j(j10, obj, z6);
    }
}
