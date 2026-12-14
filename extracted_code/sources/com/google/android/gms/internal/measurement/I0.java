package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class I0 implements G2 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29737a;

    public I0(Boolean bool) {
        this.f29737a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.valueOf(this.f29737a);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return Boolean.toString(this.f29737a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I0) && this.f29737a == ((I0) obj).f29737a;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return Double.valueOf(true != this.f29737a ? 0.0d : 1.0d);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f29737a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        boolean equals = "toString".equals(str);
        boolean z5 = this.f29737a;
        if (equals) {
            return new J2(Boolean.toString(z5));
        }
        throw new IllegalArgumentException(A.B.n(Boolean.toString(z5), ".", str, " is not a function."));
    }

    public final String toString() {
        return String.valueOf(this.f29737a);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return new I0(Boolean.valueOf(this.f29737a));
    }
}
