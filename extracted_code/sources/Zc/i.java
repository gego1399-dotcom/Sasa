package Zc;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f19255a;

    public i(String str) {
        this.f19255a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        boolean z5 = obj instanceof i;
        boolean z6 = z5 && this.f19255a.equals(((i) obj).f19255a);
        return z5 ? z6 : z6;
    }

    public final int hashCode() {
        return (this.f19255a.hashCode() ^ 1000003) * (-721379959);
    }

    public final String toString() {
        return ("IntegrityTokenRequest{nonce=" + this.f19255a + ", cloudProjectNumber=null").concat(", network=null").concat("}");
    }
}
