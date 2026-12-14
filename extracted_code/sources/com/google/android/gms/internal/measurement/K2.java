package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class K2 implements G2 {
    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return "undefined";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof K2;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return G2.f29674n0;
    }
}
