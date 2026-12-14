package K2;

import A.AbstractC0032a;
import C2.C0223p;
import a.AbstractC1046a;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import hd.l0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC4011b;
import z2.C5379e;
import z2.C5380f;
import z2.C5387m;

/* loaded from: classes.dex */
public final class Q {
    public static final AtomicInteger c0 = new AtomicInteger();

    /* renamed from: A, reason: collision with root package name */
    public long f8878A;

    /* renamed from: B, reason: collision with root package name */
    public long f8879B;

    /* renamed from: C, reason: collision with root package name */
    public long f8880C;

    /* renamed from: D, reason: collision with root package name */
    public int f8881D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f8882E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f8883F;

    /* renamed from: G, reason: collision with root package name */
    public long f8884G;

    /* renamed from: H, reason: collision with root package name */
    public float f8885H;

    /* renamed from: I, reason: collision with root package name */
    public ByteBuffer f8886I;

    /* renamed from: J, reason: collision with root package name */
    public int f8887J;

    /* renamed from: K, reason: collision with root package name */
    public ByteBuffer f8888K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f8889L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f8890M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f8891N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8892O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f8893P;

    /* renamed from: Q, reason: collision with root package name */
    public int f8894Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f8895R;

    /* renamed from: S, reason: collision with root package name */
    public C5380f f8896S;

    /* renamed from: T, reason: collision with root package name */
    public AudioDeviceInfo f8897T;

    /* renamed from: U, reason: collision with root package name */
    public int f8898U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f8899V;

    /* renamed from: W, reason: collision with root package name */
    public long f8900W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8901X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8902Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f8903Z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f8904a;

    /* renamed from: a0, reason: collision with root package name */
    public long f8905a0;

    /* renamed from: b, reason: collision with root package name */
    public final Bd.o f8906b;
    public Handler b0;

    /* renamed from: c, reason: collision with root package name */
    public final K f8907c;

    /* renamed from: d, reason: collision with root package name */
    public final W f8908d;

    /* renamed from: e, reason: collision with root package name */
    public final A2.w f8909e;

    /* renamed from: f, reason: collision with root package name */
    public final V f8910f;

    /* renamed from: g, reason: collision with root package name */
    public final l0 f8911g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f8912h;

    /* renamed from: i, reason: collision with root package name */
    public int f8913i;

    /* renamed from: j, reason: collision with root package name */
    public M f8914j;

    /* renamed from: k, reason: collision with root package name */
    public final P f8915k;

    /* renamed from: l, reason: collision with root package name */
    public final P f8916l;
    public J2.i m;
    public C3.c n;

    /* renamed from: o, reason: collision with root package name */
    public F6.f f8917o;

    /* renamed from: p, reason: collision with root package name */
    public F6.f f8918p;

    /* renamed from: q, reason: collision with root package name */
    public A2.l f8919q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0550o f8920r;

    /* renamed from: s, reason: collision with root package name */
    public L f8921s;

    /* renamed from: t, reason: collision with root package name */
    public H f8922t;
    public C5379e u;

    /* renamed from: v, reason: collision with root package name */
    public O f8923v;

    /* renamed from: w, reason: collision with root package name */
    public O f8924w;

    /* renamed from: x, reason: collision with root package name */
    public z2.H f8925x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f8926y;

    /* renamed from: z, reason: collision with root package name */
    public long f8927z;

    public Q(Ih.d dVar) {
        int deviceId;
        Context context = (Context) dVar.f8109b;
        this.f8904a = context == null ? null : context.getApplicationContext();
        this.u = C5379e.f58880c;
        this.f8906b = (Bd.o) dVar.f8111d;
        this.f8913i = 0;
        this.f8920r = (I) dVar.f8113f;
        K k10 = new K();
        this.f8907c = k10;
        W w6 = new W();
        w6.m = C2.P.f2294b;
        this.f8908d = w6;
        this.f8909e = new A2.w();
        this.f8910f = new V();
        this.f8911g = hd.J.I(w6, k10);
        this.f8885H = 1.0f;
        this.f8894Q = 0;
        this.f8896S = new C5380f();
        z2.H h6 = z2.H.f58768d;
        this.f8924w = new O(h6, 0L, 0L);
        this.f8925x = h6;
        this.f8926y = false;
        this.f8912h = new ArrayDeque();
        this.f8915k = new P();
        this.f8916l = new P();
        int i10 = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i10 = deviceId;
        }
        this.f8898U = i10;
    }

    public static int i(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return AbstractC4011b.H(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int position = byteBuffer.position();
                    String str = C2.P.f2293a;
                    int i11 = byteBuffer.getInt(position);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        i11 = Integer.reverseBytes(i11);
                    }
                    int G5 = AbstractC4011b.G(i11);
                    if (G5 != -1) {
                        return G5;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int f6 = AbstractC4011b.f(byteBuffer);
                            if (f6 == -1) {
                                return 0;
                            }
                            return AbstractC4011b.J(f6, byteBuffer) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return AbstractC4011b.z(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(j0.f.f(i10, "Unexpected audio encoding: "));
                    }
            }
            return AbstractC4011b.v(byteBuffer);
        }
        return AbstractC4011b.E(byteBuffer);
    }

    public final void a(long j10) {
        z2.H h6;
        boolean u = u();
        boolean z5 = false;
        Bd.o oVar = this.f8906b;
        if (u) {
            h6 = z2.H.f58768d;
        } else {
            if (t()) {
                h6 = this.f8925x;
                A2.v vVar = (A2.v) oVar.f1975d;
                float f6 = h6.f58769a;
                vVar.getClass();
                P4.y.k(f6 > BitmapDescriptorFactory.HUE_RED);
                if (vVar.f613c != f6) {
                    vVar.f613c = f6;
                    vVar.f619i = true;
                }
                float f10 = h6.f58770b;
                P4.y.k(f10 > BitmapDescriptorFactory.HUE_RED);
                if (vVar.f614d != f10) {
                    vVar.f614d = f10;
                    vVar.f619i = true;
                }
            } else {
                h6 = z2.H.f58768d;
            }
            this.f8925x = h6;
        }
        z2.H h10 = h6;
        if (t()) {
            z5 = this.f8926y;
            ((U) oVar.f1974c).f8951o = z5;
        }
        this.f8926y = z5;
        this.f8912h.add(new O(h10, Math.max(0L, j10), F6.f.l(this.f8918p, j())));
        A2.l a2 = F6.f.a(this.f8918p);
        this.f8919q = a2;
        a2.b();
        C3.c cVar = this.n;
        if (cVar != null) {
            boolean z6 = this.f8926y;
            C0557w c0557w = ((S) cVar.f2418a).f8938w1;
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new RunnableC0556v(z6, 0, c0557w));
            }
        }
    }

    public final H b(C0549n c0549n) {
        try {
            return ((I) this.f8920r).a(c0549n);
        } catch (C0547l e10) {
            y yVar = new y(c0549n.f9021b, c0549n.f9022c, c0549n.f9020a, c0549n.f9025f, F6.f.c(this.f8918p), c0549n.f9024e, e10);
            C3.c cVar = this.n;
            if (cVar == null) {
                throw yVar;
            }
            cVar.n(yVar);
            throw yVar;
        }
    }

    public final void c(androidx.media3.common.b bVar, int[] iArr) {
        A2.l lVar;
        androidx.media3.common.b bVar2;
        int i10;
        int i11;
        if (this.f8921s == null && this.f8904a != null) {
            L l10 = new L(this);
            this.f8921s = l10;
            I i12 = (I) this.f8920r;
            i12.f();
            if (i12.f8835e == null) {
                C0223p c0223p = new C0223p(Thread.currentThread());
                i12.f8835e = c0223p;
                c0223p.f2367i = false;
            }
            i12.f8835e.a(l10);
        }
        String str = bVar.n;
        int i13 = bVar.f21786F;
        int i14 = bVar.f21788H;
        if ("audio/raw".equals(str)) {
            P4.y.k(C2.P.M(i14));
            int v10 = C2.P.v(i14) * i13;
            hd.E e10 = new hd.E(4);
            e10.d(this.f8911g);
            e10.b(this.f8909e);
            e10.c((A2.p[]) this.f8906b.f1973b);
            lVar = new A2.l(e10.g());
            if (lVar.equals(this.f8919q)) {
                lVar = this.f8919q;
            }
            int i15 = bVar.f21789I;
            int i16 = bVar.f21790J;
            W w6 = this.f8908d;
            w6.f8959i = i15;
            w6.f8960j = i16;
            this.f8907c.f8866i = iArr;
            try {
                A2.m a2 = lVar.a(new A2.m(bVar.f21787G, i13, i14));
                int i17 = a2.f568b;
                int i18 = a2.f569c;
                C5387m a10 = bVar.a();
                a10.f58907G = i18;
                a10.f58906F = a2.f567a;
                a10.f58905E = i17;
                bVar2 = new androidx.media3.common.b(a10);
                i11 = C2.P.v(i18) * i17;
                i10 = v10;
            } catch (A2.o e11) {
                throw new x(e11, bVar);
            }
        } else {
            lVar = new A2.l(l0.f46302e);
            bVar2 = bVar;
            i10 = -1;
            i11 = -1;
        }
        A2.l lVar2 = lVar;
        C0544i g8 = g(bVar2);
        androidx.media3.common.b bVar3 = g8.f8993a;
        try {
            C0549n c2 = ((I) this.f8920r).c(g8);
            boolean z5 = c2.f9024e;
            if (c2.f9020a == 0) {
                throw new x(AbstractC0032a.f("Invalid output encoding (isOffload=", ")", z5), bVar3);
            }
            if (c2.f9022c == 0) {
                throw new x(AbstractC0032a.f("Invalid output channel config (isOffload=", ")", z5), bVar3);
            }
            this.f8901X = false;
            F6.f fVar = new F6.f(bVar, bVar2, i10, i11, c2, lVar2, 0);
            if (n()) {
                this.f8917o = fVar;
            } else {
                this.f8918p = fVar;
            }
        } catch (C0543h e12) {
            throw new x(e12, bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(long r10) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.Q.d(long):void");
    }

    public final boolean e() {
        if (!this.f8919q.f()) {
            d(Long.MIN_VALUE);
            return this.f8888K == null;
        }
        this.f8919q.h();
        p(Long.MIN_VALUE);
        if (!this.f8919q.e()) {
            return false;
        }
        ByteBuffer byteBuffer = this.f8888K;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    public final void f() {
        if (n()) {
            this.f8927z = 0L;
            this.f8878A = 0L;
            this.f8879B = 0L;
            this.f8880C = 0L;
            this.f8902Y = false;
            this.f8881D = 0;
            this.f8924w = new O(this.f8925x, 0L, 0L);
            this.f8884G = 0L;
            this.f8923v = null;
            this.f8912h.clear();
            this.f8886I = null;
            this.f8887J = 0;
            this.f8888K = null;
            this.f8890M = false;
            this.f8889L = false;
            this.f8891N = false;
            this.f8908d.f8963o = 0L;
            A2.l a2 = F6.f.a(this.f8918p);
            this.f8919q = a2;
            a2.b();
            this.f8914j = null;
            F6.f fVar = this.f8917o;
            if (fVar != null) {
                this.f8918p = fVar;
                this.f8917o = null;
            }
            c0.incrementAndGet();
            this.f8922t.l();
            this.f8922t = null;
        }
        P p10 = this.f8916l;
        p10.f8875a = null;
        p10.f8876b = -9223372036854775807L;
        p10.f8877c = -9223372036854775807L;
        P p11 = this.f8915k;
        p11.f8875a = null;
        p11.f8876b = -9223372036854775807L;
        p11.f8877c = -9223372036854775807L;
        this.f8903Z = 0L;
        this.f8905a0 = 0L;
        Handler handler = this.b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final C0544i g(androidx.media3.common.b bVar) {
        C0544i c0544i = new C0544i(bVar);
        c0544i.f8994b = this.u;
        c0544i.f8996d = this.f8913i != 0;
        c0544i.f8995c = this.f8897T;
        c0544i.f8997e = this.f8894Q;
        c0544i.f8999g = this.f8899V;
        c0544i.f9000h = -1;
        c0544i.f8998f = this.f8898U;
        return new C0544i(c0544i);
    }

    public final int h(androidx.media3.common.b bVar) {
        boolean z5;
        if (!C2.P.M(bVar.f21788H) || bVar.f21788H == 2) {
            z5 = false;
        } else {
            C5387m a2 = bVar.a();
            a2.f58907G = 2;
            bVar = new androidx.media3.common.b(a2);
            z5 = true;
        }
        int i10 = ((I) this.f8920r).b(g(bVar)).f9008d;
        if (i10 != 1) {
            if (i10 != 2) {
                return 0;
            }
            if (!z5) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        int i10;
        if (!F6.f.g(this.f8918p)) {
            return this.f8880C;
        }
        long j10 = this.f8879B;
        i10 = this.f8918p.f4975b;
        long j11 = i10;
        return ((j10 + j11) - 1) / j11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        if (r5 == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0082, code lost:
    
        if (m() == false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(long r19, java.nio.ByteBuffer r21, int r22) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.Q.k(long, java.nio.ByteBuffer, int):boolean");
    }

    public final boolean l() {
        if (!n()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.f8922t.h() && this.f8891N) {
            return false;
        }
        long j10 = j();
        long e10 = this.f8922t.e();
        H h6 = this.f8922t;
        h6.getClass();
        return j10 > C2.P.Z(e10, (long) h6.f(), 1000000L, RoundingMode.UP);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.Q.m():boolean");
    }

    public final boolean n() {
        return this.f8922t != null;
    }

    public final void o() {
        if (this.f8890M) {
            return;
        }
        this.f8890M = true;
        if (this.f8922t.h()) {
            this.f8891N = false;
        }
        this.f8922t.s();
    }

    public final void p(long j10) {
        d(j10);
        if (this.f8888K != null) {
            return;
        }
        if (!this.f8919q.f()) {
            ByteBuffer byteBuffer = this.f8886I;
            if (byteBuffer != null) {
                s(byteBuffer);
                d(j10);
                return;
            }
            return;
        }
        while (!this.f8919q.e()) {
            do {
                ByteBuffer d7 = this.f8919q.d();
                if (d7.hasRemaining()) {
                    s(d7);
                    d(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f8886I;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f8919q.i(this.f8886I);
                    }
                }
            } while (this.f8888K == null);
            return;
        }
    }

    public final void q() {
        int i10;
        int i11;
        if (this.f8918p != null) {
            F6.f fVar = this.f8917o;
            if (fVar != null) {
                this.f8918p = fVar;
                this.f8917o = null;
            }
            try {
                C0549n c2 = ((I) this.f8920r).c(g(F6.f.i(this.f8918p)));
                androidx.media3.common.b c4 = F6.f.c(this.f8918p);
                androidx.media3.common.b i12 = F6.f.i(this.f8918p);
                i10 = this.f8918p.f4974a;
                i11 = this.f8918p.f4975b;
                this.f8918p = new F6.f(c4, i12, i10, i11, c2, F6.f.a(this.f8918p), 0);
            } catch (C0543h e10) {
                throw new IllegalStateException(new x(e10, F6.f.c(this.f8918p)));
            }
        }
        f();
    }

    public final void r() {
        f();
        hd.F listIterator = this.f8911g.listIterator(0);
        while (listIterator.hasNext()) {
            ((A2.p) listIterator.next()).reset();
        }
        this.f8909e.reset();
        this.f8910f.reset();
        A2.l lVar = this.f8919q;
        if (lVar != null) {
            lVar.j();
        }
        this.f8892O = false;
        this.f8901X = false;
    }

    public final void s(ByteBuffer byteBuffer) {
        int i10;
        P4.y.x(this.f8888K == null);
        if (byteBuffer.hasRemaining()) {
            if (F6.f.g(this.f8918p)) {
                int Z10 = (int) C2.P.Z(C2.P.Q(20L), F6.f.b(this.f8918p).f9021b, 1000000L, RoundingMode.UP);
                long j10 = j();
                if (j10 < Z10) {
                    int i11 = F6.f.b(this.f8918p).f9020a;
                    i10 = this.f8918p.f4975b;
                    byteBuffer = AbstractC1046a.R(byteBuffer, i11, i10, (int) j10, Z10);
                }
            }
            this.f8888K = byteBuffer;
        }
    }

    public final boolean t() {
        if (this.f8899V || !F6.f.g(this.f8918p)) {
            return false;
        }
        int i10 = F6.f.c(this.f8918p).f21788H;
        return true;
    }

    public final boolean u() {
        F6.f fVar = this.f8918p;
        return fVar != null && F6.f.b(fVar).f9029j;
    }
}
