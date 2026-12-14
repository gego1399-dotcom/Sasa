package M2;

import hd.J;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k extends m implements L2.j {

    /* renamed from: f, reason: collision with root package name */
    public final n f10107f;

    public k(androidx.media3.common.b bVar, J j10, n nVar, ArrayList arrayList) {
        super(bVar, j10, nVar, arrayList);
        this.f10107f = nVar;
    }

    @Override // L2.j
    public final boolean A() {
        return this.f10107f.i();
    }

    @Override // L2.j
    public final long C() {
        return this.f10107f.f10115d;
    }

    @Override // L2.j
    public final long D(long j10, long j11) {
        return this.f10107f.b(j10, j11);
    }

    @Override // L2.j
    public final long a(long j10) {
        return this.f10107f.g(j10);
    }

    @Override // M2.m
    public final String b() {
        return null;
    }

    @Override // M2.m
    public final L2.j c() {
        return this;
    }

    @Override // M2.m
    public final j d() {
        return null;
    }

    @Override // L2.j
    public final long e(long j10, long j11) {
        return this.f10107f.e(j10, j11);
    }

    @Override // L2.j
    public final long g(long j10, long j11) {
        return this.f10107f.c(j10, j11);
    }

    @Override // L2.j
    public final long h(long j10, long j11) {
        n nVar = this.f10107f;
        if (nVar.f10117f != null) {
            return -9223372036854775807L;
        }
        long b7 = nVar.b(j10, j11) + nVar.c(j10, j11);
        return (nVar.e(b7, j10) + nVar.g(b7)) - nVar.f10120i;
    }

    @Override // L2.j
    public final j i(long j10) {
        return this.f10107f.h(this, j10);
    }

    @Override // L2.j
    public final long m(long j10, long j11) {
        return this.f10107f.f(j10, j11);
    }

    @Override // L2.j
    public final long s(long j10) {
        return this.f10107f.d(j10);
    }
}
