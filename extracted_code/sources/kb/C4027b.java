package kb;

import Rh.C;
import g0.AbstractC3328c;

/* renamed from: kb.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4027b {

    /* renamed from: a, reason: collision with root package name */
    public final int f50637a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50638b;

    public C4027b(int i10, long j10) {
        if (i10 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f50637a = i10;
        this.f50638b = j10;
    }

    public static C4027b a() {
        return new C4027b(3, -1L);
    }

    public static C4027b d() {
        return new C4027b(4, -1L);
    }

    public static C4027b e(long j10) {
        return new C4027b(1, j10);
    }

    public static C4027b f() {
        return new C4027b(2, -1L);
    }

    public final long b() {
        return this.f50638b;
    }

    public final int c() {
        return this.f50637a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4027b)) {
            return false;
        }
        C4027b c4027b = (C4027b) obj;
        return AbstractC3328c.c(this.f50637a, c4027b.f50637a) && this.f50638b == c4027b.f50638b;
    }

    public final int hashCode() {
        int d7 = (AbstractC3328c.d(this.f50637a) ^ 1000003) * 1000003;
        long j10 = this.f50638b;
        return d7 ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        int i10 = this.f50637a;
        sb2.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb2.append(", nextRequestWaitMillis=");
        return C.l(this.f50638b, "}", sb2);
    }
}
