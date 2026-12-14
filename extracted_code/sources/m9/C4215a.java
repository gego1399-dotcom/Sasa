package m9;

/* renamed from: m9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4215a {

    /* renamed from: c, reason: collision with root package name */
    public static final k9.m f51701c = new k9.m();

    /* renamed from: a, reason: collision with root package name */
    public final int f51702a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51703b;

    public C4215a(int i10, int i11) {
        this.f51702a = i10;
        this.f51703b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4215a)) {
            return false;
        }
        C4215a c4215a = (C4215a) obj;
        return this.f51702a == c4215a.f51702a && this.f51703b == c4215a.f51703b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f51703b) + (Integer.hashCode(this.f51702a) * 31);
    }

    public final String toString() {
        return j0.f.e(this.f51702a, this.f51703b, "ExpiryReference(year=", ", month=", ")");
    }
}
