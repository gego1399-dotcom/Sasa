package f3;

import C2.P;
import P4.y;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import z2.S;

/* renamed from: f3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3262c implements t {

    /* renamed from: a, reason: collision with root package name */
    public final S f44430a;

    /* renamed from: b, reason: collision with root package name */
    public final int f44431b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f44432c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.common.b[] f44433d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f44434e;

    /* renamed from: f, reason: collision with root package name */
    public int f44435f;

    public AbstractC3262c(int i10, S s6, int[] iArr) {
        int i11 = 0;
        y.x(iArr.length > 0);
        s6.getClass();
        this.f44430a = s6;
        int length = iArr.length;
        this.f44431b = length;
        this.f44433d = new androidx.media3.common.b[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f44433d[i12] = s6.f58810d[iArr[i12]];
        }
        Arrays.sort(this.f44433d, new I3.d(16));
        this.f44432c = new int[this.f44431b];
        while (true) {
            int i13 = this.f44431b;
            if (i11 >= i13) {
                this.f44434e = new long[i13];
                return;
            } else {
                this.f44432c[i11] = s6.a(this.f44433d[i11]);
                i11++;
            }
        }
    }

    @Override // f3.t
    public final boolean a(int i10, long j10) {
        return this.f44434e[i10] > j10;
    }

    @Override // f3.t
    public final int c(androidx.media3.common.b bVar) {
        for (int i10 = 0; i10 < this.f44431b; i10++) {
            if (this.f44433d[i10] == bVar) {
                return i10;
            }
        }
        return -1;
    }

    @Override // f3.t
    public final androidx.media3.common.b e(int i10) {
        return this.f44433d[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC3262c abstractC3262c = (AbstractC3262c) obj;
            if (this.f44430a.equals(abstractC3262c.f44430a) && Arrays.equals(this.f44432c, abstractC3262c.f44432c)) {
                return true;
            }
        }
        return false;
    }

    @Override // f3.t
    public final int f(int i10) {
        return this.f44432c[i10];
    }

    @Override // f3.t
    public void g() {
    }

    @Override // f3.t
    public final boolean h(int i10, long j10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean a2 = a(i10, elapsedRealtime);
        int i11 = 0;
        while (i11 < this.f44431b && !a2) {
            a2 = (i11 == i10 || a(i11, elapsedRealtime)) ? false : true;
            i11++;
        }
        if (!a2) {
            return false;
        }
        long[] jArr = this.f44434e;
        jArr[i10] = Math.max(jArr[i10], P.a(elapsedRealtime, j10));
        return true;
    }

    public final int hashCode() {
        if (this.f44435f == 0) {
            this.f44435f = Arrays.hashCode(this.f44432c) + (System.identityHashCode(this.f44430a) * 31);
        }
        return this.f44435f;
    }

    @Override // f3.t
    public void i(float f6) {
    }

    @Override // f3.t
    public final int l(int i10) {
        for (int i11 = 0; i11 < this.f44431b; i11++) {
            if (this.f44432c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // f3.t
    public final int length() {
        return this.f44432c.length;
    }

    @Override // f3.t
    public final S n() {
        return this.f44430a;
    }

    @Override // f3.t
    public final void o(boolean z5) {
    }

    @Override // f3.t
    public void p() {
    }

    @Override // f3.t
    public int q(long j10, List list) {
        return list.size();
    }

    @Override // f3.t
    public final int r() {
        return this.f44432c[d()];
    }

    @Override // f3.t
    public final androidx.media3.common.b s() {
        return this.f44433d[d()];
    }
}
