package Rd;

import h1.AbstractC3533l;

/* renamed from: Rd.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0802g0 extends J0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14160a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14161b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14162c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14163d;

    public C0802g0(String str, int i10, int i11, boolean z5) {
        this.f14160a = str;
        this.f14161b = i10;
        this.f14162c = i11;
        this.f14163d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof J0) {
            C0802g0 c0802g0 = (C0802g0) ((J0) obj);
            if (this.f14160a.equals(c0802g0.f14160a) && this.f14161b == c0802g0.f14161b && this.f14162c == c0802g0.f14162c && this.f14163d == c0802g0.f14163d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f14160a.hashCode() ^ 1000003) * 1000003) ^ this.f14161b) * 1000003) ^ this.f14162c) * 1000003) ^ (this.f14163d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f14160a);
        sb2.append(", pid=");
        sb2.append(this.f14161b);
        sb2.append(", importance=");
        sb2.append(this.f14162c);
        sb2.append(", defaultProcess=");
        return AbstractC3533l.l(sb2, this.f14163d, "}");
    }
}
