package J2;

import c3.C1550C;
import java.util.Objects;
import z2.Q;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f8133a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f8134b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8135c;

    /* renamed from: d, reason: collision with root package name */
    public final C1550C f8136d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8137e;

    /* renamed from: f, reason: collision with root package name */
    public final Q f8138f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8139g;

    /* renamed from: h, reason: collision with root package name */
    public final C1550C f8140h;

    /* renamed from: i, reason: collision with root package name */
    public final long f8141i;

    /* renamed from: j, reason: collision with root package name */
    public final long f8142j;

    public a(long j10, Q q5, int i10, C1550C c1550c, long j11, Q q10, int i11, C1550C c1550c2, long j12, long j13) {
        this.f8133a = j10;
        this.f8134b = q5;
        this.f8135c = i10;
        this.f8136d = c1550c;
        this.f8137e = j11;
        this.f8138f = q10;
        this.f8139g = i11;
        this.f8140h = c1550c2;
        this.f8141i = j12;
        this.f8142j = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f8133a == aVar.f8133a && this.f8135c == aVar.f8135c && this.f8137e == aVar.f8137e && this.f8139g == aVar.f8139g && this.f8141i == aVar.f8141i && this.f8142j == aVar.f8142j && Objects.equals(this.f8134b, aVar.f8134b) && Objects.equals(this.f8136d, aVar.f8136d) && Objects.equals(this.f8138f, aVar.f8138f) && Objects.equals(this.f8140h, aVar.f8140h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f8133a), this.f8134b, Integer.valueOf(this.f8135c), this.f8136d, Long.valueOf(this.f8137e), this.f8138f, Integer.valueOf(this.f8139g), this.f8140h, Long.valueOf(this.f8141i), Long.valueOf(this.f8142j));
    }
}
