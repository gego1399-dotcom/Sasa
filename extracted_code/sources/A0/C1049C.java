package a0;

import A.AbstractC0032a;
import z0.C5364b;

/* renamed from: a0.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1049C {

    /* renamed from: a, reason: collision with root package name */
    public final P.N f19425a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19426b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1048B f19427c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f19428d;

    public C1049C(P.N n, long j10, EnumC1048B enumC1048B, boolean z5) {
        this.f19425a = n;
        this.f19426b = j10;
        this.f19427c = enumC1048B;
        this.f19428d = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049C)) {
            return false;
        }
        C1049C c1049c = (C1049C) obj;
        return this.f19425a == c1049c.f19425a && C5364b.b(this.f19426b, c1049c.f19426b) && this.f19427c == c1049c.f19427c && this.f19428d == c1049c.f19428d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19428d) + ((this.f19427c.hashCode() + A.B.f(this.f19425a.hashCode() * 31, 31, this.f19426b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionHandleInfo(handle=");
        sb2.append(this.f19425a);
        sb2.append(", position=");
        sb2.append((Object) C5364b.h(this.f19426b));
        sb2.append(", anchor=");
        sb2.append(this.f19427c);
        sb2.append(", visible=");
        return AbstractC0032a.h(sb2, this.f19428d, ')');
    }
}
