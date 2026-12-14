package u7;

import j0.f;

/* renamed from: u7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4907a {

    /* renamed from: a, reason: collision with root package name */
    public final int f55388a;

    /* renamed from: b, reason: collision with root package name */
    public final int f55389b;

    public C4907a(int i10, int i11) {
        this.f55388a = i10;
        this.f55389b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4907a)) {
            return false;
        }
        C4907a c4907a = (C4907a) obj;
        return this.f55388a == c4907a.f55388a && this.f55389b == c4907a.f55389b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55389b) + (Integer.hashCode(this.f55388a) * 31);
    }

    public final String toString() {
        return f.e(this.f55388a, this.f55389b, "ExpiryDate(month=", ", year=", ")");
    }
}
