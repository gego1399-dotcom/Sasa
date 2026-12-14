package C3;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class d implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f2419a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2420b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2421c;

    public d(long j10, long j11, long j12) {
        this.f2419a = j10;
        this.f2420b = j11;
        this.f2421c = j12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f2419a, ((d) obj).f2419a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2419a == dVar.f2419a && this.f2420b == dVar.f2420b && this.f2421c == dVar.f2421c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f2419a), Long.valueOf(this.f2420b), Long.valueOf(this.f2421c));
    }
}
