package m3;

import C2.y;
import D2.j;
import ie.i;
import k3.n;
import k3.o;
import k3.p;

/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final y f51598a;

    /* renamed from: b, reason: collision with root package name */
    public final j f51599b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f51600c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.util.g f51601d;

    /* renamed from: e, reason: collision with root package name */
    public int f51602e;

    /* renamed from: f, reason: collision with root package name */
    public p f51603f;

    /* renamed from: g, reason: collision with root package name */
    public c f51604g;

    /* renamed from: h, reason: collision with root package name */
    public long f51605h;

    /* renamed from: i, reason: collision with root package name */
    public e[] f51606i;

    /* renamed from: j, reason: collision with root package name */
    public long f51607j;

    /* renamed from: k, reason: collision with root package name */
    public e f51608k;

    /* renamed from: l, reason: collision with root package name */
    public int f51609l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public int f51610o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f51611p;

    public b(int i10, io.sentry.util.g gVar) {
        this.f51601d = gVar;
        this.f51600c = (i10 & 1) == 0;
        this.f51598a = new y(12);
        this.f51599b = new j();
        this.f51603f = new i(13);
        this.f51606i = new e[0];
        this.m = -1L;
        this.n = -1L;
        this.f51609l = -1;
        this.f51605h = -9223372036854775807L;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f51607j = -1L;
        this.f51608k = null;
        for (e eVar : this.f51606i) {
            eVar.h(j10);
        }
        if (j10 != 0) {
            this.f51602e = 6;
        } else if (this.f51606i.length == 0) {
            this.f51602e = 0;
        } else {
            this.f51602e = 3;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f51602e = 0;
        if (this.f51600c) {
            pVar = new A2.d(pVar, this.f51601d);
        }
        this.f51603f = pVar;
        this.f51607j = -1L;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        y yVar = this.f51598a;
        oVar.b(0, 12, yVar.f2399a);
        yVar.M(0);
        if (yVar.o() != 1179011410) {
            return false;
        }
        yVar.N(4);
        return yVar.o() == 541677121;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r22, fe.C3304a r23) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.b.d(k3.o, fe.a):int");
    }

    @Override // k3.n
    public final void release() {
    }
}
