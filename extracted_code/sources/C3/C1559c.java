package c3;

import z2.C5387m;

/* renamed from: c3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1559c implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final e0 f23397a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23398b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1560d f23399c;

    public C1559c(C1560d c1560d, e0 e0Var) {
        this.f23399c = c1560d;
        this.f23397a = e0Var;
    }

    @Override // c3.e0
    public final void a() {
        this.f23397a.a();
    }

    @Override // c3.e0
    public final boolean isReady() {
        return !this.f23399c.a() && this.f23397a.isReady();
    }

    @Override // c3.e0
    public final int m(long j10) {
        if (this.f23399c.a()) {
            return -3;
        }
        return this.f23397a.m(j10);
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        C1560d c1560d = this.f23399c;
        if (c1560d.a()) {
            return -3;
        }
        if (this.f23398b) {
            fVar.f5727a = 4;
            return -4;
        }
        long s6 = c1560d.s();
        int n = this.f23397a.n(bVar, fVar, i10);
        if (n != -5) {
            long j10 = c1560d.f23406g;
            if (j10 == Long.MIN_VALUE || ((n != -4 || fVar.f6106f < j10) && !(n == -3 && s6 == Long.MIN_VALUE && !fVar.f6105e))) {
                return n;
            }
            fVar.k();
            fVar.f5727a = 4;
            this.f23398b = true;
            return -4;
        }
        androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
        bVar2.getClass();
        int i11 = bVar2.f21790J;
        int i12 = bVar2.f21789I;
        if (i12 == 0 && i11 == 0) {
            return -5;
        }
        if (c1560d.f23405f != 0) {
            i12 = 0;
        }
        if (c1560d.f23406g != Long.MIN_VALUE) {
            i11 = 0;
        }
        C5387m a2 = bVar2.a();
        a2.f58908H = i12;
        a2.f58909I = i11;
        bVar.f49153c = new androidx.media3.common.b(a2);
        return -5;
    }
}
