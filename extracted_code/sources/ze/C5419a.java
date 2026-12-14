package ze;

import Rh.C;

/* renamed from: ze.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5419a {

    /* renamed from: a, reason: collision with root package name */
    public final String f59155a;

    /* renamed from: b, reason: collision with root package name */
    public final long f59156b;

    /* renamed from: c, reason: collision with root package name */
    public final long f59157c;

    public C5419a(String str, long j10, long j11) {
        this.f59155a = str;
        this.f59156b = j10;
        this.f59157c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5419a) {
            C5419a c5419a = (C5419a) obj;
            if (this.f59155a.equals(c5419a.f59155a) && this.f59156b == c5419a.f59156b && this.f59157c == c5419a.f59157c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f59155a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f59156b;
        long j11 = this.f59157c;
        return ((hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f59155a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f59156b);
        sb2.append(", tokenCreationTimestamp=");
        return C.l(this.f59157c, "}", sb2);
    }
}
