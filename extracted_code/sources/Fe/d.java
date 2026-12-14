package fe;

import h1.AbstractC3533l;
import ie.g;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f44682a;

    /* renamed from: b, reason: collision with root package name */
    public final g f44683b;

    /* renamed from: c, reason: collision with root package name */
    public final long f44684c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f44685d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f44686e;

    public d(long j10, g gVar, long j11, boolean z5, boolean z6) {
        this.f44682a = j10;
        if (gVar.f47158b.h() && !gVar.c()) {
            throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
        }
        this.f44683b = gVar;
        this.f44684c = j11;
        this.f44685d = z5;
        this.f44686e = z6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == d.class) {
            d dVar = (d) obj;
            if (this.f44682a == dVar.f44682a && this.f44683b.equals(dVar.f44683b) && this.f44684c == dVar.f44684c && this.f44685d == dVar.f44685d && this.f44686e == dVar.f44686e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f44686e).hashCode() + ((Boolean.valueOf(this.f44685d).hashCode() + ((Long.valueOf(this.f44684c).hashCode() + ((this.f44683b.hashCode() + (Long.valueOf(this.f44682a).hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackedQuery{id=");
        sb2.append(this.f44682a);
        sb2.append(", querySpec=");
        sb2.append(this.f44683b);
        sb2.append(", lastUse=");
        sb2.append(this.f44684c);
        sb2.append(", complete=");
        sb2.append(this.f44685d);
        sb2.append(", active=");
        return AbstractC3533l.l(sb2, this.f44686e, "}");
    }
}
