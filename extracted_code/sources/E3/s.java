package E3;

import hd.F;
import hd.J;
import hd.l0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import k3.C;
import k3.G;

/* loaded from: classes.dex */
public final class s implements k3.n {

    /* renamed from: A, reason: collision with root package name */
    public long f3883A;

    /* renamed from: B, reason: collision with root package name */
    public k3.p f3884B;

    /* renamed from: C, reason: collision with root package name */
    public r[] f3885C;

    /* renamed from: D, reason: collision with root package name */
    public long[][] f3886D;

    /* renamed from: E, reason: collision with root package name */
    public int f3887E;

    /* renamed from: F, reason: collision with root package name */
    public t3.b f3888F;

    /* renamed from: a, reason: collision with root package name */
    public final H3.k f3889a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3890b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3891c;

    /* renamed from: d, reason: collision with root package name */
    public final C2.y f3892d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.y f3893e;

    /* renamed from: f, reason: collision with root package name */
    public final C2.y f3894f;

    /* renamed from: g, reason: collision with root package name */
    public final C2.y f3895g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f3896h;

    /* renamed from: i, reason: collision with root package name */
    public final v f3897i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f3898j;

    /* renamed from: k, reason: collision with root package name */
    public l0 f3899k;

    /* renamed from: l, reason: collision with root package name */
    public int f3900l;
    public int m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public int f3901o;

    /* renamed from: p, reason: collision with root package name */
    public C2.y f3902p;

    /* renamed from: q, reason: collision with root package name */
    public int f3903q;

    /* renamed from: r, reason: collision with root package name */
    public int f3904r;

    /* renamed from: s, reason: collision with root package name */
    public int f3905s;

    /* renamed from: t, reason: collision with root package name */
    public int f3906t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3907v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3908w;

    /* renamed from: x, reason: collision with root package name */
    public long f3909x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f3910y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f3911z;

    public s(H3.k kVar, int i10) {
        this.f3889a = kVar;
        this.f3890b = i10;
        this.f3891c = (i10 & 256) != 0;
        F f6 = J.f46228b;
        this.f3899k = l0.f46302e;
        this.f3900l = (i10 & 4) != 0 ? 3 : 0;
        this.f3897i = new v();
        this.f3898j = new ArrayList();
        this.f3895g = new C2.y(16);
        this.f3896h = new ArrayDeque();
        this.f3892d = new C2.y(D2.r.f3226a);
        this.f3893e = new C2.y(6);
        this.f3894f = new C2.y();
        this.f3903q = -1;
        this.f3884B = k3.p.f50485F0;
        this.f3885C = new r[0];
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f3896h.clear();
        this.f3901o = 0;
        this.f3903q = -1;
        this.f3904r = 0;
        this.f3905s = 0;
        this.f3906t = 0;
        this.u = false;
        this.f3911z = false;
        if (j10 == 0) {
            if (this.f3900l != 3) {
                this.f3900l = 0;
                this.f3901o = 0;
                return;
            } else {
                v vVar = this.f3897i;
                vVar.f3917a.clear();
                vVar.f3918b = 0;
                this.f3898j.clear();
                return;
            }
        }
        for (r rVar : this.f3885C) {
            A a2 = rVar.f3878b;
            int a10 = a2.a(j11);
            if (a10 == -1) {
                a10 = a2.b(j11);
            }
            rVar.f3881e = a10;
            G g8 = rVar.f3880d;
            if (g8 != null) {
                g8.b();
            }
        }
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        if ((this.f3890b & 16) == 0) {
            pVar = new A2.d(pVar, this.f3889a);
        }
        this.f3884B = pVar;
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        l0 l0Var;
        C j10 = w.j(oVar, false, (this.f3890b & 2) != 0);
        if (j10 != null) {
            l0Var = J.H(j10);
        } else {
            F f6 = J.f46228b;
            l0Var = l0.f46302e;
        }
        this.f3899k = l0Var;
        return j10 == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0654, code lost:
    
        throw z2.F.c("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x058d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x000e A[EDGE_INSN: B:29:0x000e->B:5:0x000e BREAK  A[LOOP:0: B:8:0x0012->B:28:0x0012], SYNTHETIC] */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r40, fe.C3304a r41) {
        /*
            Method dump skipped, instructions count: 1966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.s.d(k3.o, fe.a):int");
    }

    @Override // k3.n
    public final List e() {
        return this.f3899k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x0123, code lost:
    
        if (((D2.b) r13).f3159a.equals("auxiliary.tracks.offset") != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (((D2.b) r12).f3159a.equals("auxiliary.tracks.interleaved") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
    
        if (((D2.b) r12).f3159a.equals("auxiliary.tracks.map") != false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(long r44) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.s.f(long):void");
    }

    @Override // k3.n
    public final void release() {
    }
}
