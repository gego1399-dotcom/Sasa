package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class H2 implements G2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29722a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f29723b;

    public H2(String str, ArrayList arrayList) {
        this.f29722a = str;
        ArrayList arrayList2 = new ArrayList();
        this.f29723b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H2)) {
            return false;
        }
        H2 h22 = (H2) obj;
        String str = h22.f29722a;
        String str2 = this.f29722a;
        if (str2 == null ? str == null : str2.equals(str)) {
            return this.f29723b.equals(h22.f29723b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final int hashCode() {
        String str = this.f29722a;
        return this.f29723b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return this;
    }
}
