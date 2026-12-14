package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2174g {

    /* renamed from: a, reason: collision with root package name */
    public final B f30207a = B.f29596e;

    /* renamed from: b, reason: collision with root package name */
    public final String f30208b;

    public C2174g(String str) {
        this.f30208b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2174g)) {
            return false;
        }
        C2174g c2174g = (C2174g) obj;
        return this.f30207a.equals(c2174g.f30207a) && this.f30208b.equals(c2174g.f30208b);
    }

    public final int hashCode() {
        return this.f30207a.hashCode() ^ this.f30208b.hashCode();
    }
}
