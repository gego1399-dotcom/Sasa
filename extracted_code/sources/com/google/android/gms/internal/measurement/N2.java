package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class N2 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1 f29841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B.V0 f29842b;

    public N2(U1 u12, B.V0 v02) {
        this.f29841a = u12;
        this.f29842b = v02;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        G2 g22 = (G2) obj;
        G2 g23 = (G2) obj2;
        if (g22 instanceof K2) {
            return !(g23 instanceof K2) ? 1 : 0;
        }
        if (g23 instanceof K2) {
            return -1;
        }
        U1 u12 = this.f29841a;
        return u12 == null ? g22.c().compareTo(g23.c()) : (int) K0.c.Z(u12.b(this.f29842b, Arrays.asList(g22, g23)).f().doubleValue());
    }
}
