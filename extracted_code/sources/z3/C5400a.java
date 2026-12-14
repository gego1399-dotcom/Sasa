package z3;

import C2.P;
import P4.y;
import j0.f;
import java.util.Locale;
import java.util.Objects;

/* renamed from: z3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5400a {

    /* renamed from: a, reason: collision with root package name */
    public final long f58979a;

    /* renamed from: b, reason: collision with root package name */
    public final long f58980b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58981c;

    public C5400a(int i10, long j10, long j11) {
        y.k(j10 < j11);
        this.f58979a = j10;
        this.f58980b = j11;
        this.f58981c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5400a.class == obj.getClass()) {
            C5400a c5400a = (C5400a) obj;
            if (this.f58979a == c5400a.f58979a && this.f58980b == c5400a.f58980b && this.f58981c == c5400a.f58981c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f58979a), Long.valueOf(this.f58980b), Integer.valueOf(this.f58981c));
    }

    public final String toString() {
        String str = P.f2293a;
        Locale locale = Locale.US;
        StringBuilder n = f.n("Segment: startTimeMs=", this.f58979a, ", endTimeMs=");
        n.append(this.f58980b);
        n.append(", speedDivisor=");
        n.append(this.f58981c);
        return n.toString();
    }
}
