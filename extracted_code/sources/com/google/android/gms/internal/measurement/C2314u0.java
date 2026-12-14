package com.google.android.gms.internal.measurement;

import java.util.AbstractList;

/* renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2314u0 extends AbstractList {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2294s0 f30440a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC2304t0 f30441b;

    public C2314u0(InterfaceC2294s0 interfaceC2294s0, InterfaceC2304t0 interfaceC2304t0) {
        this.f30440a = interfaceC2294s0;
        this.f30441b = interfaceC2304t0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int r5 = ((C2255o0) this.f30440a).r(i10);
        ((C2215k0) this.f30441b).getClass();
        K a2 = K.a(r5);
        return a2 == null ? K.UNKNOWN : a2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30440a.size();
    }
}
