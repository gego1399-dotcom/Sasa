package Fe;

import A.B;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f5148a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5149b;

    public a(String str, String str2) {
        this.f5148a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f5149b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f5148a.equals(aVar.f5148a) && this.f5149b.equals(aVar.f5149b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5148a.hashCode() ^ 1000003) * 1000003) ^ this.f5149b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f5148a);
        sb2.append(", version=");
        return B.q(sb2, this.f5149b, "}");
    }
}
