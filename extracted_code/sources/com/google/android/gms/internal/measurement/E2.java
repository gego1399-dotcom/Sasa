package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class E2 implements G2 {
    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return "null";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof E2;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return Double.valueOf(0.0d);
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        throw new IllegalStateException("null has no function ".concat(str));
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return G2.f29675o0;
    }
}
