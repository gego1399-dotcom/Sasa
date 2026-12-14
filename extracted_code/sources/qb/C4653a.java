package qb;

import java.util.HashMap;

/* renamed from: qb.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4653a {

    /* renamed from: a, reason: collision with root package name */
    public final tb.a f54359a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f54360b;

    public C4653a(tb.a aVar, HashMap hashMap) {
        this.f54359a = aVar;
        this.f54360b = hashMap;
    }

    public final long a(gb.d dVar, long j10, int i10) {
        long a2 = j10 - this.f54359a.a();
        b bVar = (b) this.f54360b.get(dVar);
        long j11 = bVar.f54361a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i10 - 1) * j11 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j11 > 1 ? j11 : 2L) * r12))), a2), bVar.f54362b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4653a)) {
            return false;
        }
        C4653a c4653a = (C4653a) obj;
        return this.f54359a.equals(c4653a.f54359a) && this.f54360b.equals(c4653a.f54360b);
    }

    public final int hashCode() {
        return ((this.f54359a.hashCode() ^ 1000003) * 1000003) ^ this.f54360b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f54359a + ", values=" + this.f54360b + "}";
    }
}
