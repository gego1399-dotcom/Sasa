package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class D2 implements G2, C2 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f29622a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return "[object Object]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D2) {
            return this.f29622a.equals(((D2) obj).f29622a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        return this.f29622a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final G2 r(String str) {
        HashMap hashMap = this.f29622a;
        return hashMap.containsKey(str) ? (G2) hashMap.get(str) : G2.f29674n0;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void s(String str, G2 g22) {
        HashMap hashMap = this.f29622a;
        if (g22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, g22);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public G2 t(String str, B.V0 v02, ArrayList arrayList) {
        return "toString".equals(str) ? new J2(toString()) : C2.n(this, new J2(str), v02, arrayList);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        HashMap hashMap = this.f29622a;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb2.append(String.format("%s: %s,", str, hashMap.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return new C2326v2(this.f29622a.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean x(String str) {
        return this.f29622a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        D2 d22 = new D2();
        for (Map.Entry entry : this.f29622a.entrySet()) {
            boolean z5 = entry.getValue() instanceof C2;
            HashMap hashMap = d22.f29622a;
            if (z5) {
                hashMap.put((String) entry.getKey(), (G2) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), ((G2) entry.getValue()).y());
            }
        }
        return d22;
    }
}
