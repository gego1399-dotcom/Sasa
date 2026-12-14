package u1;

import A.B;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f55338a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f55339b;

    /* renamed from: c, reason: collision with root package name */
    public final w f55340c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f55341d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f55342e;

    /* renamed from: f, reason: collision with root package name */
    public final String f55343f;

    public o() {
        w wVar = w.f55376a;
        this.f55338a = true;
        this.f55339b = true;
        this.f55340c = wVar;
        this.f55341d = true;
        this.f55342e = true;
        this.f55343f = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f55338a == oVar.f55338a && this.f55339b == oVar.f55339b && this.f55340c == oVar.f55340c && this.f55341d == oVar.f55341d && this.f55342e == oVar.f55342e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f55342e) + B.h((this.f55340c.hashCode() + B.h(Boolean.hashCode(this.f55338a) * 31, 31, this.f55339b)) * 31, 31, this.f55341d);
    }
}
