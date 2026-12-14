package kotlin;

import androidx.room.I;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f50912a;

    public /* synthetic */ p(long j10) {
        this.f50912a = j10;
    }

    public static String a(long j10) {
        if (j10 >= 0) {
            I.P(10);
            String l10 = Long.toString(j10, 10);
            Intrinsics.c(l10, "toString(...)");
            return l10;
        }
        long j11 = 10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        I.P(10);
        String l11 = Long.toString(j12, 10);
        Intrinsics.c(l11, "toString(...)");
        I.P(10);
        String l12 = Long.toString(j13, 10);
        Intrinsics.c(l12, "toString(...)");
        return l11.concat(l12);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.f(this.f50912a ^ Long.MIN_VALUE, ((p) obj).f50912a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f50912a == ((p) obj).f50912a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f50912a);
    }

    public final String toString() {
        return a(this.f50912a);
    }
}
