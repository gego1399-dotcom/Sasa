package Rd;

import h1.AbstractC3533l;

/* renamed from: Rd.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0820p0 extends R0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f14251a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14252b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14253c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14254d;

    public C0820p0(String str, int i10, String str2, boolean z5) {
        this.f14251a = i10;
        this.f14252b = str;
        this.f14253c = str2;
        this.f14254d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof R0) {
            C0820p0 c0820p0 = (C0820p0) ((R0) obj);
            if (this.f14251a == c0820p0.f14251a && this.f14252b.equals(c0820p0.f14252b) && this.f14253c.equals(c0820p0.f14253c) && this.f14254d == c0820p0.f14254d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f14251a ^ 1000003) * 1000003) ^ this.f14252b.hashCode()) * 1000003) ^ this.f14253c.hashCode()) * 1000003) ^ (this.f14254d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f14251a);
        sb2.append(", version=");
        sb2.append(this.f14252b);
        sb2.append(", buildVersion=");
        sb2.append(this.f14253c);
        sb2.append(", jailbroken=");
        return AbstractC3533l.l(sb2, this.f14254d, "}");
    }
}
