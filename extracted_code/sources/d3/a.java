package D3;

import k3.x;
import k3.y;
import k3.z;

/* loaded from: classes3.dex */
public final class a implements i, y {

    /* renamed from: a, reason: collision with root package name */
    public final long f3232a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3233b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3234c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3235d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3236e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3237f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3238g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3239h;

    /* renamed from: i, reason: collision with root package name */
    public final long f3240i;

    /* renamed from: j, reason: collision with root package name */
    public final int f3241j;

    /* renamed from: k, reason: collision with root package name */
    public final int f3242k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3243l;
    public final long m;

    public a(long j10, long j11, Lh.d dVar, boolean z5) {
        this(j10, j11, dVar.f9852f, dVar.f9849c, z5, true);
    }

    @Override // D3.i
    public long a(long j10) {
        return i(j10);
    }

    @Override // k3.y
    public final boolean b() {
        return this.f3239h;
    }

    @Override // k3.y
    public final x c(long j10) {
        long j11 = this.f3235d;
        long j12 = this.f3233b;
        if (j11 == -1 && !this.f3238g) {
            z zVar = new z(0L, j12);
            return new x(zVar, zVar);
        }
        int i10 = this.f3234c;
        long j13 = i10;
        long j14 = (((this.f3236e * j10) / 8000000) / j13) * j13;
        if (j11 != -1) {
            j14 = Math.min(j14, j11 - j13);
        }
        long max = j12 + Math.max(j14, 0L);
        long i11 = i(max);
        z zVar2 = new z(i11, max);
        if (j11 == -1 || i11 >= j10 || i10 + max >= this.f3232a) {
            return new x(zVar2, zVar2);
        }
        long j15 = max + i10;
        return new x(zVar2, new z(i(j15), j15));
    }

    @Override // D3.i
    public final long d() {
        return this.m;
    }

    @Override // k3.y
    public final boolean e() {
        return this.f3235d != -1 || this.f3238g;
    }

    @Override // D3.i
    public final int f() {
        return this.f3241j;
    }

    @Override // k3.y
    public final long g() {
        return this.f3237f;
    }

    public final a h(long j10) {
        return new a(j10, this.f3240i, this.f3241j, this.f3242k, this.f3243l, false);
    }

    public final long i(long j10) {
        return (Math.max(0L, j10 - this.f3233b) * 8000000) / this.f3236e;
    }

    public a(int i10, int i11, long j10, long j11) {
        this(j10, j11, i10, i11, false, true);
    }

    public a(long j10, long j11, int i10, int i11, boolean z5, boolean z6) {
        this.f3232a = j10;
        this.f3233b = j11;
        this.f3234c = i11 == -1 ? 1 : i11;
        this.f3236e = i10;
        this.f3238g = z5;
        this.f3239h = z6;
        if (j10 == -1) {
            this.f3235d = -1L;
            this.f3237f = -9223372036854775807L;
        } else {
            long j12 = j10 - j11;
            this.f3235d = j12;
            this.f3237f = (Math.max(0L, j12) * 8000000) / i10;
        }
        this.f3240i = j11;
        this.f3241j = i10;
        this.f3242k = i11;
        this.f3243l = z5;
        this.m = j10 == -1 ? -1L : j10;
    }
}
