package F3;

import C2.P;
import P4.y;

/* loaded from: classes3.dex */
public final class b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final g f4891a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4892b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4893c;

    /* renamed from: d, reason: collision with root package name */
    public final j f4894d;

    /* renamed from: e, reason: collision with root package name */
    public int f4895e;

    /* renamed from: f, reason: collision with root package name */
    public long f4896f;

    /* renamed from: g, reason: collision with root package name */
    public long f4897g;

    /* renamed from: h, reason: collision with root package name */
    public long f4898h;

    /* renamed from: i, reason: collision with root package name */
    public long f4899i;

    /* renamed from: j, reason: collision with root package name */
    public long f4900j;

    /* renamed from: k, reason: collision with root package name */
    public long f4901k;

    /* renamed from: l, reason: collision with root package name */
    public long f4902l;

    public b(j jVar, long j10, long j11, long j12, long j13, boolean z5) {
        y.k(j10 >= 0 && j11 > j10);
        this.f4894d = jVar;
        this.f4892b = j10;
        this.f4893c = j11;
        if (j12 == j11 - j10 || z5) {
            this.f4896f = j13;
            this.f4895e = 4;
        } else {
            this.f4895e = 0;
        }
        this.f4891a = new g();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    @Override // F3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long f(k3.o r28) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.b.f(k3.o):long");
    }

    @Override // F3.h
    public final k3.y m() {
        if (this.f4896f != 0) {
            return new a(this);
        }
        return null;
    }

    @Override // F3.h
    public final void p(long j10) {
        this.f4898h = P.k(j10, 0L, this.f4896f - 1);
        this.f4895e = 2;
        this.f4899i = this.f4892b;
        this.f4900j = this.f4893c;
        this.f4901k = 0L;
        this.f4902l = this.f4896f;
    }
}
