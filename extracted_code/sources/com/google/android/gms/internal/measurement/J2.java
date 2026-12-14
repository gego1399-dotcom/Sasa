package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class J2 implements Iterable, G2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29754a;

    public J2(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f29754a = str;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.valueOf(!this.f29754a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return this.f29754a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J2) {
            return this.f29754a.equals(((J2) obj).f29754a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        String str = this.f29754a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final int hashCode() {
        return this.f29754a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new I2(1, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ea, code lost:
    
        if (r4[r1].isEmpty() == false) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.G2 t(java.lang.String r28, B.V0 r29, java.util.ArrayList r30) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.J2.t(java.lang.String, B.V0, java.util.ArrayList):com.google.android.gms.internal.measurement.G2");
    }

    public final String toString() {
        String str = this.f29754a;
        return Rh.C.u(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return new I2(0, this);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return new J2(this.f29754a);
    }
}
