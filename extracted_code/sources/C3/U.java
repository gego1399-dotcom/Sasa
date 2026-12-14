package c3;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class U implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f23319a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f23320b;

    public U(W w6, int i10) {
        this.f23320b = w6;
        this.f23319a = i10;
    }

    @Override // c3.e0
    public final void a() {
        int i10 = this.f23319a;
        W w6 = this.f23320b;
        w6.f23360v[i10].z();
        g3.p pVar = w6.m;
        int h6 = w6.f23345d.h(w6.f23330F);
        IOException iOException = pVar.f45188c;
        if (iOException != null) {
            throw iOException;
        }
        g3.k kVar = pVar.f45187b;
        if (kVar != null) {
            if (h6 == Integer.MIN_VALUE) {
                h6 = kVar.f45171a;
            }
            IOException iOException2 = kVar.f45175e;
            if (iOException2 != null && kVar.f45176f > h6) {
                throw iOException2;
            }
        }
    }

    @Override // c3.e0
    public final boolean isReady() {
        W w6 = this.f23320b;
        return !w6.G() && w6.f23360v[this.f23319a].x(w6.f23340P);
    }

    @Override // c3.e0
    public final int m(long j10) {
        W w6 = this.f23320b;
        if (w6.G()) {
            return 0;
        }
        int i10 = this.f23319a;
        w6.A(i10);
        d0 d0Var = w6.f23360v[i10];
        int v10 = d0Var.v(j10, w6.f23340P);
        d0Var.H(v10);
        if (v10 == 0) {
            w6.C(i10);
        }
        return v10;
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        W w6 = this.f23320b;
        if (w6.G()) {
            return -3;
        }
        int i11 = this.f23319a;
        w6.A(i11);
        int C9 = w6.f23360v[i11].C(bVar, fVar, i10, w6.f23340P);
        if (C9 == -3) {
            w6.C(i11);
        }
        return C9;
    }
}
