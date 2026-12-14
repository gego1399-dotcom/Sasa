package gb;

import A.B;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f45282a;

    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f45282a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f45282a.equals(((c) obj).f45282a);
    }

    public final int hashCode() {
        return this.f45282a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return B.q(new StringBuilder("Encoding{name=\""), this.f45282a, "\"}");
    }
}
