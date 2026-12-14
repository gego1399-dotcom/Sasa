package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class Y0 implements G2 {

    /* renamed from: a, reason: collision with root package name */
    public final G2 f30084a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30085b;

    public Y0(String str) {
        this.f30084a = G2.f29674n0;
        this.f30085b = str;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        throw new IllegalStateException("Control is not a String");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Y0)) {
            return false;
        }
        Y0 y02 = (Y0) obj;
        return this.f30085b.equals(y02.f30085b) && this.f30084a.equals(y02.f30084a);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        throw new IllegalStateException("Control is not a double");
    }

    public final int hashCode() {
        return this.f30084a.hashCode() + (this.f30085b.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return new Y0(this.f30085b, this.f30084a.y());
    }

    public Y0(String str, G2 g22) {
        this.f30084a = g22;
        this.f30085b = str;
    }
}
