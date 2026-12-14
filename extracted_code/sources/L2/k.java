package L2;

import c3.C1558b;
import d3.C2854e;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final C2854e f9620a;

    /* renamed from: b, reason: collision with root package name */
    public final M2.m f9621b;

    /* renamed from: c, reason: collision with root package name */
    public final M2.b f9622c;

    /* renamed from: d, reason: collision with root package name */
    public final j f9623d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9624e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9625f;

    public k(long j10, M2.m mVar, M2.b bVar, C2854e c2854e, long j11, j jVar) {
        this.f9624e = j10;
        this.f9621b = mVar;
        this.f9622c = bVar;
        this.f9625f = j11;
        this.f9620a = c2854e;
        this.f9623d = jVar;
    }

    public final k a(long j10, M2.m mVar) {
        long m;
        long m6;
        j c2 = this.f9621b.c();
        j c4 = mVar.c();
        if (c2 == null) {
            return new k(j10, mVar, this.f9622c, this.f9620a, this.f9625f, c2);
        }
        if (!c2.A()) {
            return new k(j10, mVar, this.f9622c, this.f9620a, this.f9625f, c4);
        }
        long s6 = c2.s(j10);
        if (s6 == 0) {
            return new k(j10, mVar, this.f9622c, this.f9620a, this.f9625f, c4);
        }
        c4.getClass();
        long C9 = c2.C();
        long a2 = c2.a(C9);
        long j11 = s6 + C9;
        long j12 = j11 - 1;
        long e10 = c2.e(j12, j10) + c2.a(j12);
        long C10 = c4.C();
        long a10 = c4.a(C10);
        long j13 = this.f9625f;
        if (e10 == a10) {
            m = j11 - C10;
        } else {
            if (e10 < a10) {
                throw new C1558b();
            }
            if (a10 < a2) {
                m6 = j13 - (c4.m(a2, j10) - C9);
                return new k(j10, mVar, this.f9622c, this.f9620a, m6, c4);
            }
            m = c2.m(a10, j10) - C10;
        }
        m6 = m + j13;
        return new k(j10, mVar, this.f9622c, this.f9620a, m6, c4);
    }

    public final long b(long j10) {
        j jVar = this.f9623d;
        jVar.getClass();
        long j11 = this.f9624e;
        long g8 = jVar.g(j11, j10) + this.f9625f;
        jVar.getClass();
        return (jVar.D(j11, j10) + g8) - 1;
    }

    public final long c() {
        j jVar = this.f9623d;
        jVar.getClass();
        return jVar.s(this.f9624e);
    }

    public final long d(long j10) {
        long e10 = e(j10);
        j jVar = this.f9623d;
        jVar.getClass();
        return jVar.e(j10 - this.f9625f, this.f9624e) + e10;
    }

    public final long e(long j10) {
        j jVar = this.f9623d;
        jVar.getClass();
        return jVar.a(j10 - this.f9625f);
    }

    public final boolean f(long j10, long j11) {
        j jVar = this.f9623d;
        jVar.getClass();
        return jVar.A() || j11 == -9223372036854775807L || d(j10) <= j11;
    }
}
