package m3;

import C2.P;
import P4.y;
import java.util.Arrays;
import k3.F;
import k3.o;
import k3.x;
import k3.z;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final d f51621a;

    /* renamed from: b, reason: collision with root package name */
    public final F f51622b;

    /* renamed from: c, reason: collision with root package name */
    public final int f51623c;

    /* renamed from: d, reason: collision with root package name */
    public final int f51624d;

    /* renamed from: e, reason: collision with root package name */
    public final long f51625e;

    /* renamed from: f, reason: collision with root package name */
    public int f51626f;

    /* renamed from: g, reason: collision with root package name */
    public int f51627g;

    /* renamed from: h, reason: collision with root package name */
    public int f51628h;

    /* renamed from: i, reason: collision with root package name */
    public int f51629i;

    /* renamed from: j, reason: collision with root package name */
    public int f51630j;

    /* renamed from: k, reason: collision with root package name */
    public int f51631k;

    /* renamed from: l, reason: collision with root package name */
    public long f51632l;
    public long[] m;
    public int[] n;

    public e(int i10, d dVar, F f6) {
        this.f51621a = dVar;
        int b7 = dVar.b();
        boolean z5 = true;
        if (b7 != 1 && b7 != 2) {
            z5 = false;
        }
        y.k(z5);
        int i11 = (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48);
        this.f51623c = (b7 == 2 ? 1667497984 : 1651965952) | i11;
        this.f51625e = dVar.a();
        this.f51622b = f6;
        this.f51624d = b7 == 2 ? i11 | 1650720768 : -1;
        this.f51632l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f51626f = dVar.f51618d;
    }

    public final void a(long j10, boolean z5) {
        if (this.f51632l == -1) {
            this.f51632l = j10;
        }
        if (z5) {
            if (this.f51631k == this.n.length) {
                long[] jArr = this.m;
                this.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.n;
                this.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.m;
            int i10 = this.f51631k;
            jArr2[i10] = j10;
            this.n[i10] = this.f51630j;
            this.f51631k = i10 + 1;
        }
        this.f51630j++;
    }

    public final void b() {
        int i10;
        this.m = Arrays.copyOf(this.m, this.f51631k);
        this.n = Arrays.copyOf(this.n, this.f51631k);
        if ((this.f51623c & 1651965952) != 1651965952 || this.f51621a.f51620f == 0 || (i10 = this.f51631k) <= 0) {
            return;
        }
        this.f51626f = i10;
    }

    public final z c(int i10) {
        return new z(((this.f51625e * 1) / this.f51626f) * this.n[i10], this.m[i10]);
    }

    public final x d(long j10) {
        if (this.f51631k == 0) {
            z zVar = new z(0L, this.f51632l);
            return new x(zVar, zVar);
        }
        int i10 = (int) (j10 / ((this.f51625e * 1) / this.f51626f));
        int e10 = P.e(this.n, i10, true, true);
        if (this.n[e10] == i10) {
            z c2 = c(e10);
            return new x(c2, c2);
        }
        z c4 = c(e10);
        int i11 = e10 + 1;
        return i11 < this.m.length ? new x(c4, c(i11)) : new x(c4, c4);
    }

    public final boolean e(int i10) {
        return this.f51623c == i10 || this.f51624d == i10;
    }

    public final boolean f(o oVar) {
        int i10 = this.f51628h;
        int a2 = i10 - this.f51622b.a(oVar, i10, false);
        this.f51628h = a2;
        boolean z5 = a2 == 0;
        if (z5) {
            if (this.f51627g > 0) {
                int i11 = this.f51629i;
                this.f51622b.d((this.f51625e * i11) / this.f51626f, Arrays.binarySearch(this.n, i11) >= 0 ? 1 : 0, this.f51627g, 0, null);
            }
            this.f51629i++;
        }
        return z5;
    }

    public final void g(int i10) {
        this.f51627g = i10;
        this.f51628h = i10;
    }

    public final void h(long j10) {
        if (this.f51631k == 0) {
            this.f51629i = 0;
        } else {
            this.f51629i = this.n[P.f(this.m, j10, true)];
        }
    }
}
