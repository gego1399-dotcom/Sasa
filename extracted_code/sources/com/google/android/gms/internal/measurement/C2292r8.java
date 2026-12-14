package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.r8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2292r8 {

    /* renamed from: a, reason: collision with root package name */
    public int f30407a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30408b;

    /* renamed from: c, reason: collision with root package name */
    public C2292r8 f30409c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f30410d = new HashMap(0);

    public C2292r8(int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        this.f30407a = i10;
        this.f30408b = i11;
        this.f30409c = null;
    }

    public final String toString() {
        int identityHashCode = System.identityHashCode(this);
        return A.B.j(identityHashCode, "Node", new StringBuilder(String.valueOf(identityHashCode).length() + 4));
    }
}
