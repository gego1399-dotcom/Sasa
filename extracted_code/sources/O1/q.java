package o1;

import q1.v;
import q1.w;
import q1.x;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final q f53348c = new q(w.g(0), w.g(0));

    /* renamed from: a, reason: collision with root package name */
    public final long f53349a;

    /* renamed from: b, reason: collision with root package name */
    public final long f53350b;

    public q(long j10, long j11) {
        this.f53349a = j10;
        this.f53350b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return v.a(this.f53349a, qVar.f53349a) && v.a(this.f53350b, qVar.f53350b);
    }

    public final int hashCode() {
        x[] xVarArr = v.f54263b;
        return Long.hashCode(this.f53350b) + (Long.hashCode(this.f53349a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) v.d(this.f53349a)) + ", restLine=" + ((Object) v.d(this.f53350b)) + ')';
    }
}
