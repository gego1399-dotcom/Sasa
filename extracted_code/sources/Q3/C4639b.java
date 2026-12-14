package q3;

import C2.y;
import k3.k;
import k3.m;
import k3.n;
import k3.o;
import k3.p;

/* renamed from: q3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4639b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final y f54274a = new y(4);

    /* renamed from: b, reason: collision with root package name */
    public final y f54275b = new y(9);

    /* renamed from: c, reason: collision with root package name */
    public final y f54276c = new y(11);

    /* renamed from: d, reason: collision with root package name */
    public final y f54277d = new y();

    /* renamed from: e, reason: collision with root package name */
    public final C4640c f54278e;

    /* renamed from: f, reason: collision with root package name */
    public p f54279f;

    /* renamed from: g, reason: collision with root package name */
    public int f54280g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f54281h;

    /* renamed from: i, reason: collision with root package name */
    public long f54282i;

    /* renamed from: j, reason: collision with root package name */
    public int f54283j;

    /* renamed from: k, reason: collision with root package name */
    public int f54284k;

    /* renamed from: l, reason: collision with root package name */
    public int f54285l;
    public long m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public C4638a f54286o;

    /* renamed from: p, reason: collision with root package name */
    public C4642e f54287p;

    public C4639b() {
        C4640c c4640c = new C4640c(new m());
        c4640c.f54288c = -9223372036854775807L;
        c4640c.f54289d = new long[0];
        c4640c.f54290e = new long[0];
        this.f54278e = c4640c;
        this.f54280g = 1;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        if (j10 == 0) {
            this.f54280g = 1;
            this.f54281h = false;
        } else {
            this.f54280g = 3;
        }
        this.f54283j = 0;
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f54279f = pVar;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        y yVar = this.f54274a;
        k kVar = (k) oVar;
        kVar.l(yVar.f2399a, 0, 3, false);
        yVar.M(0);
        if (yVar.C() == 4607062) {
            kVar.l(yVar.f2399a, 0, 2, false);
            yVar.M(0);
            if ((yVar.G() & 250) == 0) {
                kVar.l(yVar.f2399a, 0, 4, false);
                yVar.M(0);
                int m = yVar.m();
                kVar.f50474f = 0;
                kVar.a(m, false);
                kVar.l(yVar.f2399a, 0, 4, false);
                yVar.M(0);
                if (yVar.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0009 A[SYNTHETIC] */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r17, fe.C3304a r18) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.C4639b.d(k3.o, fe.a):int");
    }

    public final y f(o oVar) {
        int i10 = this.f54285l;
        y yVar = this.f54277d;
        byte[] bArr = yVar.f2399a;
        if (i10 > bArr.length) {
            yVar.K(0, new byte[Math.max(bArr.length * 2, i10)]);
        } else {
            yVar.M(0);
        }
        yVar.L(this.f54285l);
        oVar.readFully(yVar.f2399a, 0, this.f54285l);
        return yVar;
    }

    @Override // k3.n
    public final void release() {
    }
}
