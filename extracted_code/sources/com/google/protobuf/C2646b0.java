package com.google.protobuf;

import java.util.List;

/* renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2646b0 extends AbstractC2648c0 {
    @Override // com.google.protobuf.AbstractC2648c0
    public final void a(long j10, Object obj) {
        ((AbstractC2649d) ((U) N0.f33398c.k(j10, obj))).f33442a = false;
    }

    @Override // com.google.protobuf.AbstractC2648c0
    public final void b(long j10, Object obj, Object obj2) {
        M0 m02 = N0.f33398c;
        U u = (U) m02.k(j10, obj);
        U u6 = (U) m02.k(j10, obj2);
        int size = u.size();
        int size2 = u6.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC2649d) u).f33442a) {
                u = u.i(size2 + size);
            }
            u.addAll(u6);
        }
        if (size > 0) {
            u6 = u;
        }
        N0.p(j10, obj, u6);
    }

    @Override // com.google.protobuf.AbstractC2648c0
    public final List c(long j10, Object obj) {
        U u = (U) N0.f33398c.k(j10, obj);
        if (((AbstractC2649d) u).f33442a) {
            return u;
        }
        int size = u.size();
        U i10 = u.i(size == 0 ? 10 : size * 2);
        N0.p(j10, obj, i10);
        return i10;
    }
}
