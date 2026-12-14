package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class U1 implements G2, C2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29990a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f29991b = new HashMap();

    public U1(String str) {
        this.f29990a = str;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    public abstract G2 b(B.V0 v02, List list);

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return this.f29990a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U1)) {
            return false;
        }
        U1 u12 = (U1) obj;
        String str = this.f29990a;
        if (str != null) {
            return str.equals(u12.f29990a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        String str = this.f29990a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final G2 r(String str) {
        HashMap hashMap = this.f29991b;
        return hashMap.containsKey(str) ? (G2) hashMap.get(str) : G2.f29674n0;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void s(String str, G2 g22) {
        HashMap hashMap = this.f29991b;
        if (g22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, g22);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        return "toString".equals(str) ? new J2(this.f29990a) : C2.n(this, new J2(str), v02, arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return new C2326v2(this.f29991b.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean x(String str) {
        return this.f29991b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public G2 y() {
        return this;
    }
}
