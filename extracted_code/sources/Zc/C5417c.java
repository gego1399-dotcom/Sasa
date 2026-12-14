package zc;

import Rh.C;
import android.animation.TimeInterpolator;

/* renamed from: zc.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5417c {

    /* renamed from: a, reason: collision with root package name */
    public long f59150a;

    /* renamed from: b, reason: collision with root package name */
    public long f59151b;

    /* renamed from: c, reason: collision with root package name */
    public TimeInterpolator f59152c;

    /* renamed from: d, reason: collision with root package name */
    public int f59153d;

    /* renamed from: e, reason: collision with root package name */
    public int f59154e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.f59152c;
        return timeInterpolator != null ? timeInterpolator : AbstractC5415a.f59144b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5417c)) {
            return false;
        }
        C5417c c5417c = (C5417c) obj;
        if (this.f59150a == c5417c.f59150a && this.f59151b == c5417c.f59151b && this.f59153d == c5417c.f59153d && this.f59154e == c5417c.f59154e) {
            return a().getClass().equals(c5417c.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f59150a;
        long j11 = this.f59151b;
        return ((((a().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11))) * 31)) * 31) + this.f59153d) * 31) + this.f59154e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(C5417c.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f59150a);
        sb2.append(" duration: ");
        sb2.append(this.f59151b);
        sb2.append(" interpolator: ");
        sb2.append(a().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f59153d);
        sb2.append(" repeatMode: ");
        return C.k(this.f59154e, "}\n", sb2);
    }
}
