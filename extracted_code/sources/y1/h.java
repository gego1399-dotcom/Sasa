package y1;

import g0.AbstractC3328c;
import java.util.ArrayList;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class h extends d {

    /* renamed from: d0, reason: collision with root package name */
    public float f58176d0 = -1.0f;

    /* renamed from: e0, reason: collision with root package name */
    public int f58177e0 = -1;

    /* renamed from: f0, reason: collision with root package name */
    public int f58178f0 = -1;

    /* renamed from: g0, reason: collision with root package name */
    public c f58179g0 = this.f58107y;

    /* renamed from: h0, reason: collision with root package name */
    public int f58180h0 = 0;

    public h() {
        this.f58065G.clear();
        this.f58065G.add(this.f58179g0);
        int length = this.f58064F.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f58064F[i10] = this.f58179g0;
        }
    }

    @Override // y1.d
    public final void A(x1.e eVar) {
        if (this.f58067I == null) {
            return;
        }
        c cVar = this.f58179g0;
        eVar.getClass();
        int m = x1.e.m(cVar);
        if (this.f58180h0 == 1) {
            this.f58072N = m;
            this.f58073O = 0;
            v(this.f58067I.i());
            y(0);
            return;
        }
        this.f58072N = 0;
        this.f58073O = m;
        y(this.f58067I.l());
        v(0);
    }

    public final void B(int i10) {
        if (this.f58180h0 == i10) {
            return;
        }
        this.f58180h0 = i10;
        ArrayList arrayList = this.f58065G;
        arrayList.clear();
        if (this.f58180h0 == 1) {
            this.f58179g0 = this.f58106x;
        } else {
            this.f58179g0 = this.f58107y;
        }
        arrayList.add(this.f58179g0);
        c[] cVarArr = this.f58064F;
        int length = cVarArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            cVarArr[i11] = this.f58179g0;
        }
    }

    @Override // y1.d
    public final void a(x1.e eVar) {
        e eVar2 = (e) this.f58067I;
        if (eVar2 == null) {
            return;
        }
        c g8 = eVar2.g(2);
        c g9 = eVar2.g(4);
        d dVar = this.f58067I;
        boolean z5 = dVar != null && dVar.c0[0] == 2;
        if (this.f58180h0 == 0) {
            g8 = eVar2.g(3);
            g9 = eVar2.g(5);
            d dVar2 = this.f58067I;
            z5 = dVar2 != null && dVar2.c0[1] == 2;
        }
        if (this.f58177e0 != -1) {
            x1.h j10 = eVar.j(this.f58179g0);
            eVar.e(j10, eVar.j(g8), this.f58177e0, 8);
            if (z5) {
                eVar.f(eVar.j(g9), j10, 0, 5);
                return;
            }
            return;
        }
        if (this.f58178f0 != -1) {
            x1.h j11 = eVar.j(this.f58179g0);
            x1.h j12 = eVar.j(g9);
            eVar.e(j11, j12, -this.f58178f0, 8);
            if (z5) {
                eVar.f(j11, eVar.j(g8), 0, 5);
                eVar.f(j12, j11, 0, 5);
                return;
            }
            return;
        }
        if (this.f58176d0 != -1.0f) {
            x1.h j13 = eVar.j(this.f58179g0);
            x1.h j14 = eVar.j(g9);
            float f6 = this.f58176d0;
            x1.c k10 = eVar.k();
            k10.f57330d.i(j13, -1.0f);
            k10.f57330d.i(j14, f6);
            eVar.c(k10);
        }
    }

    @Override // y1.d
    public final boolean b() {
        return true;
    }

    @Override // y1.d
    public final c g(int i10) {
        switch (AbstractC3328c.d(i10)) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.f58180h0 == 1) {
                    return this.f58179g0;
                }
                break;
            case 2:
            case 4:
                if (this.f58180h0 == 0) {
                    return this.f58179g0;
                }
                break;
        }
        throw new AssertionError(AbstractC4307q.n(i10));
    }
}
