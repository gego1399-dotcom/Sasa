package I2;

import C2.AbstractC0209b;
import C2.C0210c;
import C2.C0213f;
import C2.C0222o;
import C2.C0223p;
import C2.InterfaceC0220m;
import C2.InterfaceC0221n;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.InterfaceC1549B;
import ci.C1636m;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import f3.C3268i;
import f3.C3269j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import nc.J0;
import z2.AbstractC5399z;
import z2.C5372A;
import z2.C5373B;
import z2.C5379e;
import z2.C5384j;
import z2.C5388n;
import z2.C5398y;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class I extends ji.y implements ExoPlayer {

    /* renamed from: A, reason: collision with root package name */
    public final C2.T f6953A;

    /* renamed from: B, reason: collision with root package name */
    public final C2.U f6954B;

    /* renamed from: C, reason: collision with root package name */
    public final long f6955C;

    /* renamed from: D, reason: collision with root package name */
    public final C0210c f6956D;

    /* renamed from: E, reason: collision with root package name */
    public final C2.G f6957E;

    /* renamed from: F, reason: collision with root package name */
    public final H f6958F;

    /* renamed from: G, reason: collision with root package name */
    public final Ae.d f6959G;

    /* renamed from: H, reason: collision with root package name */
    public final Ae.d f6960H;

    /* renamed from: I, reason: collision with root package name */
    public int f6961I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6962J;

    /* renamed from: K, reason: collision with root package name */
    public int f6963K;

    /* renamed from: L, reason: collision with root package name */
    public int f6964L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f6965M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f6966N;

    /* renamed from: O, reason: collision with root package name */
    public hd.S f6967O;

    /* renamed from: P, reason: collision with root package name */
    public final u0 f6968P;

    /* renamed from: Q, reason: collision with root package name */
    public final v0 f6969Q;

    /* renamed from: R, reason: collision with root package name */
    public c3.h0 f6970R;

    /* renamed from: S, reason: collision with root package name */
    public final C0498p f6971S;

    /* renamed from: T, reason: collision with root package name */
    public z2.I f6972T;

    /* renamed from: U, reason: collision with root package name */
    public C5373B f6973U;

    /* renamed from: V, reason: collision with root package name */
    public C5373B f6974V;

    /* renamed from: W, reason: collision with root package name */
    public androidx.media3.common.b f6975W;

    /* renamed from: X, reason: collision with root package name */
    public Object f6976X;

    /* renamed from: Y, reason: collision with root package name */
    public Surface f6977Y;

    /* renamed from: Z, reason: collision with root package name */
    public SurfaceHolder f6978Z;

    /* renamed from: a0, reason: collision with root package name */
    public j3.k f6979a0;
    public boolean b0;

    /* renamed from: c, reason: collision with root package name */
    public final f3.x f6980c;
    public TextureView c0;

    /* renamed from: d, reason: collision with root package name */
    public final z2.I f6981d;

    /* renamed from: d0, reason: collision with root package name */
    public final int f6982d0;

    /* renamed from: e, reason: collision with root package name */
    public final C0213f f6983e = new C0213f();

    /* renamed from: e0, reason: collision with root package name */
    public C2.A f6984e0;

    /* renamed from: f, reason: collision with root package name */
    public final Context f6985f;

    /* renamed from: f0, reason: collision with root package name */
    public C5379e f6986f0;

    /* renamed from: g, reason: collision with root package name */
    public final I f6987g;

    /* renamed from: g0, reason: collision with root package name */
    public float f6988g0;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC0483a[] f6989h;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f6990h0;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0483a[] f6991i;

    /* renamed from: i0, reason: collision with root package name */
    public B2.d f6992i0;

    /* renamed from: j, reason: collision with root package name */
    public final f3.v f6993j;

    /* renamed from: j0, reason: collision with root package name */
    public final boolean f6994j0;

    /* renamed from: k, reason: collision with root package name */
    public final C2.K f6995k;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f6996k0;

    /* renamed from: l, reason: collision with root package name */
    public final C0504w f6997l;

    /* renamed from: l0, reason: collision with root package name */
    public final int f6998l0;
    public final Q m;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f6999m0;
    public final C0223p n;

    /* renamed from: n0, reason: collision with root package name */
    public final C5384j f7000n0;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArraySet f7001o;

    /* renamed from: o0, reason: collision with root package name */
    public z2.c0 f7002o0;

    /* renamed from: p, reason: collision with root package name */
    public final z2.O f7003p;

    /* renamed from: p0, reason: collision with root package name */
    public final long f7004p0;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f7005q;

    /* renamed from: q0, reason: collision with root package name */
    public final long f7006q0;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f7007r;

    /* renamed from: r0, reason: collision with root package name */
    public final long f7008r0;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC1549B f7009s;

    /* renamed from: s0, reason: collision with root package name */
    public C5373B f7010s0;

    /* renamed from: t, reason: collision with root package name */
    public final J2.d f7011t;

    /* renamed from: t0, reason: collision with root package name */
    public m0 f7012t0;
    public final Looper u;

    /* renamed from: u0, reason: collision with root package name */
    public int f7013u0;

    /* renamed from: v, reason: collision with root package name */
    public final g3.d f7014v;

    /* renamed from: v0, reason: collision with root package name */
    public long f7015v0;

    /* renamed from: w, reason: collision with root package name */
    public final C2.I f7016w;

    /* renamed from: x, reason: collision with root package name */
    public final C f7017x;

    /* renamed from: y, reason: collision with root package name */
    public final D f7018y;

    /* renamed from: z, reason: collision with root package name */
    public final A2.d f7019z;

    static {
        AbstractC5399z.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0321 A[Catch: all -> 0x00ad, TryCatch #0 {all -> 0x00ad, blocks: (B:3:0x0017, B:6:0x0093, B:7:0x009c, B:9:0x00a2, B:11:0x00b0, B:13:0x0143, B:15:0x0150, B:16:0x0178, B:18:0x017e, B:20:0x0194, B:22:0x0278, B:23:0x028f, B:25:0x02d0, B:27:0x02d4, B:29:0x02d8, B:33:0x02e0, B:36:0x02f5, B:38:0x0321, B:39:0x0328, B:45:0x02ee), top: B:2:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ee A[Catch: all -> 0x00ad, TryCatch #0 {all -> 0x00ad, blocks: (B:3:0x0017, B:6:0x0093, B:7:0x009c, B:9:0x00a2, B:11:0x00b0, B:13:0x0143, B:15:0x0150, B:16:0x0178, B:18:0x017e, B:20:0x0194, B:22:0x0278, B:23:0x028f, B:25:0x02d0, B:27:0x02d4, B:29:0x02d8, B:33:0x02e0, B:36:0x02f5, B:38:0x0321, B:39:0x0328, B:45:0x02ee), top: B:2:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public I(I2.C0497o r36) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.I.<init>(I2.o):void");
    }

    public static long M(m0 m0Var) {
        z2.P p10 = new z2.P();
        z2.O o3 = new z2.O();
        m0Var.f7281a.g(m0Var.f7282b.f23255a, o3);
        long j10 = m0Var.f7283c;
        return j10 == -9223372036854775807L ? m0Var.f7281a.m(o3.f58785c, p10, 0L).f58803l : o3.f58787e + j10;
    }

    public static m0 O(m0 m0Var, int i10) {
        m0 h6 = m0Var.h(i10);
        return (i10 == 1 || i10 == 4) ? h6.b(false) : h6;
    }

    public final C5373B C() {
        z2.Q currentTimeline = getCurrentTimeline();
        if (currentTimeline.p()) {
            return this.f7010s0;
        }
        C5398y c5398y = currentTimeline.m(getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).f58794c;
        C5372A a2 = this.f7010s0.a();
        C5373B c5373b = c5398y.f58974d;
        if (c5373b != null) {
            hd.J j10 = c5373b.f58736A;
            byte[] bArr = c5373b.f58742f;
            CharSequence charSequence = c5373b.f58737a;
            if (charSequence != null) {
                a2.f58712a = charSequence;
            }
            CharSequence charSequence2 = c5373b.f58738b;
            if (charSequence2 != null) {
                a2.f58713b = charSequence2;
            }
            CharSequence charSequence3 = c5373b.f58739c;
            if (charSequence3 != null) {
                a2.f58714c = charSequence3;
            }
            CharSequence charSequence4 = c5373b.f58740d;
            if (charSequence4 != null) {
                a2.f58715d = charSequence4;
            }
            CharSequence charSequence5 = c5373b.f58741e;
            if (charSequence5 != null) {
                a2.f58716e = charSequence5;
            }
            if (bArr != null) {
                Integer num = c5373b.f58743g;
                a2.f58717f = bArr == null ? null : (byte[]) bArr.clone();
                a2.f58718g = num;
            }
            Integer num2 = c5373b.f58744h;
            if (num2 != null) {
                a2.f58719h = num2;
            }
            Integer num3 = c5373b.f58745i;
            if (num3 != null) {
                a2.f58720i = num3;
            }
            Integer num4 = c5373b.f58746j;
            if (num4 != null) {
                a2.f58721j = num4;
            }
            Boolean bool = c5373b.f58747k;
            if (bool != null) {
                a2.f58722k = bool;
            }
            Integer num5 = c5373b.f58748l;
            if (num5 != null) {
                a2.f58723l = num5;
            }
            Integer num6 = c5373b.m;
            if (num6 != null) {
                a2.f58723l = num6;
            }
            Integer num7 = c5373b.n;
            if (num7 != null) {
                a2.m = num7;
            }
            Integer num8 = c5373b.f58749o;
            if (num8 != null) {
                a2.n = num8;
            }
            Integer num9 = c5373b.f58750p;
            if (num9 != null) {
                a2.f58724o = num9;
            }
            Integer num10 = c5373b.f58751q;
            if (num10 != null) {
                a2.f58725p = num10;
            }
            Integer num11 = c5373b.f58752r;
            if (num11 != null) {
                a2.f58726q = num11;
            }
            CharSequence charSequence6 = c5373b.f58753s;
            if (charSequence6 != null) {
                a2.f58727r = charSequence6;
            }
            CharSequence charSequence7 = c5373b.f58754t;
            if (charSequence7 != null) {
                a2.f58728s = charSequence7;
            }
            CharSequence charSequence8 = c5373b.u;
            if (charSequence8 != null) {
                a2.f58729t = charSequence8;
            }
            Integer num12 = c5373b.f58755v;
            if (num12 != null) {
                a2.u = num12;
            }
            Integer num13 = c5373b.f58756w;
            if (num13 != null) {
                a2.f58730v = num13;
            }
            CharSequence charSequence9 = c5373b.f58757x;
            if (charSequence9 != null) {
                a2.f58731w = charSequence9;
            }
            CharSequence charSequence10 = c5373b.f58758y;
            if (charSequence10 != null) {
                a2.f58732x = charSequence10;
            }
            Integer num14 = c5373b.f58759z;
            if (num14 != null) {
                a2.f58733y = num14;
            }
            if (!j10.isEmpty()) {
                a2.f58734z = hd.J.D(j10);
            }
        }
        return new C5373B(a2);
    }

    public final void D() {
        m0();
        V();
        c0(null);
        R(0, 0);
    }

    public final p0 E(o0 o0Var) {
        int J10 = J(this.f7012t0);
        z2.Q q5 = this.f7012t0.f7281a;
        if (J10 == -1) {
            J10 = 0;
        }
        Q q10 = this.m;
        return new p0(q10, o0Var, q5, J10, q10.f7086j);
    }

    public final long F() {
        m0();
        if (!isPlayingAd()) {
            return G();
        }
        m0 m0Var = this.f7012t0;
        return m0Var.f7291k.equals(m0Var.f7282b) ? C2.P.e0(this.f7012t0.f7295q) : K();
    }

    public final long G() {
        m0();
        if (this.f7012t0.f7281a.p()) {
            return this.f7015v0;
        }
        m0 m0Var = this.f7012t0;
        long j10 = 0;
        if (m0Var.f7291k.f23258d != m0Var.f7282b.f23258d) {
            return C2.P.e0(m0Var.f7281a.m(getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).m);
        }
        long j11 = m0Var.f7295q;
        if (this.f7012t0.f7291k.b()) {
            m0 m0Var2 = this.f7012t0;
            m0Var2.f7281a.g(m0Var2.f7291k.f23255a, this.f7003p).d(this.f7012t0.f7291k.f23256b);
        } else {
            j10 = j11;
        }
        m0 m0Var3 = this.f7012t0;
        z2.Q q5 = m0Var3.f7281a;
        Object obj = m0Var3.f7291k.f23255a;
        z2.O o3 = this.f7003p;
        q5.g(obj, o3);
        return C2.P.e0(j10 + o3.f58787e);
    }

    public final long H(m0 m0Var) {
        C1550C c1550c = m0Var.f7282b;
        long j10 = m0Var.f7283c;
        z2.Q q5 = m0Var.f7281a;
        if (!c1550c.b()) {
            return C2.P.e0(I(m0Var));
        }
        Object obj = m0Var.f7282b.f23255a;
        z2.O o3 = this.f7003p;
        q5.g(obj, o3);
        if (j10 == -9223372036854775807L) {
            return C2.P.e0(q5.m(J(m0Var), (z2.P) this.f50144b, 0L).f58803l);
        }
        return C2.P.e0(j10) + C2.P.e0(o3.f58787e);
    }

    public final long I(m0 m0Var) {
        if (m0Var.f7281a.p()) {
            return C2.P.Q(this.f7015v0);
        }
        long l10 = m0Var.f7294p ? m0Var.l() : m0Var.f7297s;
        if (m0Var.f7282b.b()) {
            return l10;
        }
        z2.Q q5 = m0Var.f7281a;
        Object obj = m0Var.f7282b.f23255a;
        z2.O o3 = this.f7003p;
        q5.g(obj, o3);
        return l10 + o3.f58787e;
    }

    public final int J(m0 m0Var) {
        return m0Var.f7281a.p() ? this.f7013u0 : m0Var.f7281a.g(m0Var.f7282b.f23255a, this.f7003p).f58785c;
    }

    public final long K() {
        m0();
        if (!isPlayingAd()) {
            return h();
        }
        m0 m0Var = this.f7012t0;
        C1550C c1550c = m0Var.f7282b;
        z2.Q q5 = m0Var.f7281a;
        Object obj = c1550c.f23255a;
        z2.O o3 = this.f7003p;
        q5.g(obj, o3);
        return C2.P.e0(o3.a(c1550c.f23256b, c1550c.f23257c));
    }

    public final z2.H L() {
        m0();
        return this.f7012t0.f7293o;
    }

    public final z2.W N() {
        m0();
        C3269j g8 = ((f3.q) this.f6993j).g();
        if (!this.f6966N) {
            return g8;
        }
        g8.getClass();
        C3268i c3268i = new C3268i(g8);
        c3268i.d(this.f6967O);
        return new C3269j(c3268i);
    }

    public final m0 P(m0 m0Var, z2.Q q5, Pair pair) {
        List list;
        P4.y.k(q5.p() || pair != null);
        z2.Q q10 = m0Var.f7281a;
        long H4 = H(m0Var);
        m0 j10 = m0Var.j(q5);
        if (q5.p()) {
            C1550C c1550c = m0.u;
            long Q7 = C2.P.Q(this.f7015v0);
            m0 c2 = j10.d(c1550c, Q7, Q7, Q7, 0L, c3.n0.f23488d, this.f6980c, hd.l0.f46302e).c(c1550c);
            c2.f7295q = c2.f7297s;
            return c2;
        }
        Object obj = j10.f7282b.f23255a;
        boolean equals = obj.equals(pair.first);
        C1550C c1550c2 = !equals ? new C1550C(pair.first) : j10.f7282b;
        long longValue = ((Long) pair.second).longValue();
        long Q10 = C2.P.Q(H4);
        if (!q10.p()) {
            Q10 -= q10.g(obj, this.f7003p).f58787e;
            if (equals && Q10 - longValue == 1 && Q10 == q10.g(obj, this.f7003p).f58786d) {
                Q10--;
            }
        }
        if (!equals || longValue < Q10) {
            C1550C c1550c3 = c1550c2;
            P4.y.x(!c1550c3.b());
            c3.n0 n0Var = !equals ? c3.n0.f23488d : j10.f7288h;
            f3.x xVar = !equals ? this.f6980c : j10.f7289i;
            if (equals) {
                list = j10.f7290j;
            } else {
                hd.F f6 = hd.J.f46228b;
                list = hd.l0.f46302e;
            }
            m0 c4 = j10.d(c1550c3, longValue, longValue, longValue, 0L, n0Var, xVar, list).c(c1550c3);
            c4.f7295q = longValue;
            return c4;
        }
        if (longValue != Q10) {
            C1550C c1550c4 = c1550c2;
            P4.y.x(!c1550c4.b());
            long max = Math.max(0L, j10.f7296r - (longValue - Q10));
            long j11 = j10.f7295q;
            if (j10.f7291k.equals(j10.f7282b)) {
                j11 = longValue + max;
            }
            m0 d7 = j10.d(c1550c4, longValue, longValue, longValue, max, j10.f7288h, j10.f7289i, j10.f7290j);
            d7.f7295q = j11;
            return d7;
        }
        int b7 = q5.b(j10.f7291k.f23255a);
        if (b7 != -1 && q5.f(b7, this.f7003p, false).f58785c == q5.g(c1550c2.f23255a, this.f7003p).f58785c) {
            return j10;
        }
        q5.g(c1550c2.f23255a, this.f7003p);
        long a2 = c1550c2.b() ? this.f7003p.a(c1550c2.f23256b, c1550c2.f23257c) : this.f7003p.f58786d;
        C1550C c1550c5 = c1550c2;
        m0 c10 = j10.d(c1550c5, j10.f7297s, j10.f7297s, j10.f7284d, a2 - j10.f7297s, j10.f7288h, j10.f7289i, j10.f7290j).c(c1550c5);
        c10.f7295q = a2;
        return c10;
    }

    public final Pair Q(z2.Q q5, int i10, long j10) {
        if (q5.p()) {
            this.f7013u0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f7015v0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= q5.o()) {
            i10 = q5.a(this.f6962J);
            j10 = C2.P.e0(q5.m(i10, (z2.P) this.f50144b, 0L).f58803l);
        }
        return q5.i((z2.P) this.f50144b, this.f7003p, i10, C2.P.Q(j10));
    }

    public final void R(final int i10, final int i11) {
        C2.A a2 = this.f6984e0;
        if (i10 == a2.f2234a && i11 == a2.f2235b) {
            return;
        }
        this.f6984e0 = new C2.A(i10, i11);
        this.n.e(24, new InterfaceC0220m() { // from class: I2.s
            @Override // C2.InterfaceC0220m
            public final void invoke(Object obj) {
                ((z2.K) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
        W(2, 14, new C2.A(i10, i11));
    }

    public final void S() {
        m0();
        m0 m0Var = this.f7012t0;
        if (m0Var.f7285e != 1) {
            return;
        }
        m0 f6 = m0Var.f(null);
        m0 O6 = O(f6, f6.f7281a.p() ? 4 : 2);
        this.f6963K++;
        C2.K k10 = this.m.f7084h;
        k10.getClass();
        C2.J b7 = C2.K.b();
        b7.f2279a = k10.f2281a.obtainMessage(29);
        b7.b();
        k0(O6, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void T() {
        String str;
        boolean z5;
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.9.2] [");
        sb2.append(C2.P.f2293a);
        sb2.append("] [");
        HashSet hashSet = AbstractC5399z.f58977a;
        synchronized (AbstractC5399z.class) {
            str = AbstractC5399z.f58978b;
        }
        sb2.append(str);
        sb2.append("]");
        AbstractC0209b.f(sb2.toString());
        m0();
        this.f7019z.a();
        this.f6953A.b(false);
        this.f6954B.a(false);
        H h6 = this.f6958F;
        if (h6 != null && Build.VERSION.SDK_INT >= 34) {
            H.a(h6);
        }
        C2.G g8 = this.f6957E;
        ((C2.K) g8.f2271f).f2281a.removeCallbacksAndMessages(null);
        ((I) g8.f2266a).U((C2.B) g8.f2267b);
        Q q5 = this.m;
        if (q5.f7055K || !q5.f7086j.getThread().isAlive()) {
            z5 = true;
        } else {
            q5.f7055K = true;
            C0213f c0213f = new C0213f(q5.f7091q);
            q5.f7084h.a(7, c0213f).b();
            z5 = c0213f.c(q5.f7095v);
        }
        if (!z5) {
            this.n.e(10, new A0.x(15));
        }
        this.n.d();
        this.f6995k.f2281a.removeCallbacksAndMessages(null);
        this.f7014v.d(this.f7011t);
        m0 m0Var = this.f7012t0;
        if (m0Var.f7294p) {
            this.f7012t0 = m0Var.a();
        }
        m0 O6 = O(this.f7012t0, 1);
        this.f7012t0 = O6;
        m0 c2 = O6.c(O6.f7282b);
        this.f7012t0 = c2;
        c2.f7295q = c2.f7297s;
        this.f7012t0.f7296r = 0L;
        J2.d dVar = this.f7011t;
        C2.K k10 = dVar.f8151h;
        k10.getClass();
        k10.c(new A2.b(8, dVar));
        V();
        Surface surface = this.f6977Y;
        if (surface != null) {
            surface.release();
            this.f6977Y = null;
        }
        this.f6992i0 = B2.d.f1462c;
        this.f6999m0 = true;
    }

    public final void U(z2.K k10) {
        m0();
        k10.getClass();
        C0223p c0223p = this.n;
        c0223p.f();
        CopyOnWriteArraySet copyOnWriteArraySet = c0223p.f2362d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C0222o c0222o = (C0222o) it.next();
            if (c0222o.f2355a.equals(k10)) {
                InterfaceC0221n interfaceC0221n = c0223p.f2361c;
                c0222o.f2358d = true;
                if (interfaceC0221n != null && c0222o.f2357c) {
                    c0222o.f2357c = false;
                    interfaceC0221n.a(c0222o.f2355a, c0222o.f2356b.b());
                }
                copyOnWriteArraySet.remove(c0222o);
            }
        }
    }

    public final void V() {
        j3.k kVar = this.f6979a0;
        C c2 = this.f7017x;
        if (kVar != null) {
            p0 E10 = E(this.f7018y);
            P4.y.x(!E10.f7332f);
            E10.f7329c = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            P4.y.x(!E10.f7332f);
            E10.f7330d = null;
            E10.b();
            this.f6979a0.b(c2);
            this.f6979a0 = null;
        }
        TextureView textureView = this.c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != c2) {
                AbstractC0209b.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.c0.setSurfaceTextureListener(null);
            }
            this.c0 = null;
        }
        SurfaceHolder surfaceHolder = this.f6978Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(c2);
            this.f6978Z = null;
        }
    }

    public final void W(int i10, int i11, Object obj) {
        for (AbstractC0483a abstractC0483a : this.f6989h) {
            if (i10 == -1 || abstractC0483a.f7136b == i10) {
                p0 E10 = E(abstractC0483a);
                P4.y.x(!E10.f7332f);
                E10.f7329c = i11;
                P4.y.x(!E10.f7332f);
                E10.f7330d = obj;
                E10.b();
            }
        }
        for (AbstractC0483a abstractC0483a2 : this.f6991i) {
            if (abstractC0483a2 != null && (i10 == -1 || abstractC0483a2.f7136b == i10)) {
                p0 E11 = E(abstractC0483a2);
                P4.y.x(!E11.f7332f);
                E11.f7329c = i11;
                P4.y.x(!E11.f7332f);
                E11.f7330d = obj;
                E11.b();
            }
        }
    }

    public final void X(C5379e c5379e, boolean z5) {
        m0();
        if (this.f6999m0) {
            return;
        }
        boolean equals = Objects.equals(this.f6986f0, c5379e);
        C0223p c0223p = this.n;
        if (!equals) {
            this.f6986f0 = c5379e;
            W(1, 3, c5379e);
            c0223p.c(20, new B5.K(4, c5379e));
        }
        C5379e c5379e2 = this.f6986f0;
        C2.K k10 = this.m.f7084h;
        k10.getClass();
        C2.J b7 = C2.K.b();
        b7.f2279a = k10.f2281a.obtainMessage(31, z5 ? 1 : 0, 0, c5379e2);
        b7.b();
        c0223p.b();
    }

    public final void Y(List list) {
        m0();
        J(this.f7012t0);
        getCurrentPosition();
        this.f6963K++;
        ArrayList arrayList = this.f7005q;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            k0 k0Var = new k0((AbstractC1557a) list.get(i10), this.f7007r);
            arrayList2.add(k0Var);
            arrayList.add(i10, new E(k0Var.f7263b, k0Var.f7262a));
        }
        c3.h0 h0Var = this.f6970R;
        int size = arrayList2.size();
        h0Var.getClass();
        this.f6970R = new c3.h0(new Random(h0Var.f23452a.nextLong())).a(size);
        r0 r0Var = new r0(arrayList, this.f6970R);
        boolean p10 = r0Var.p();
        int i11 = r0Var.f7340d;
        if (!p10 && -1 >= i11) {
            throw new C5388n();
        }
        int a2 = r0Var.a(this.f6962J);
        m0 P5 = P(this.f7012t0, r0Var, Q(r0Var, a2, -9223372036854775807L));
        int i12 = P5.f7285e;
        if (i12 == 1) {
            i12 = 1;
        } else {
            if (!r0Var.p()) {
                if (a2 != -1) {
                    if (a2 < i11) {
                        i12 = 2;
                    }
                }
            }
            i12 = 4;
        }
        m0 O6 = O(P5, i12);
        this.m.f7084h.a(17, new M(arrayList2, this.f6970R, a2, C2.P.Q(-9223372036854775807L))).b();
        k0(O6, 0, (this.f7012t0.f7282b.f23255a.equals(O6.f7282b.f23255a) || this.f7012t0.f7281a.p()) ? false : true, 4, I(O6), -1, false);
    }

    public final void Z(z2.H h6) {
        m0();
        if (h6 == null) {
            h6 = z2.H.f58768d;
        }
        if (this.f7012t0.f7293o.equals(h6)) {
            return;
        }
        m0 g8 = this.f7012t0.g(h6);
        this.f6963K++;
        this.m.f7084h.a(4, h6).b();
        k0(g8, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void a0(int i10) {
        m0();
        if (this.f6961I != i10) {
            this.f6961I = i10;
            C2.K k10 = this.m.f7084h;
            k10.getClass();
            C2.J b7 = C2.K.b();
            b7.f2279a = k10.f2281a.obtainMessage(11, i10, 0);
            b7.b();
            C0501t c0501t = new C0501t(i10, 0);
            C0223p c0223p = this.n;
            c0223p.c(8, c0501t);
            i0();
            c0223p.b();
        }
    }

    public final void b0(z2.W w6) {
        z2.W w10;
        m0();
        f3.v vVar = this.f6993j;
        vVar.getClass();
        z2.W N4 = N();
        if (this.f6966N) {
            this.f6967O = w6.f58854w;
            hd.S s6 = this.f6968P.f7364a;
            z2.V a2 = w6.a();
            cc.i it = s6.iterator();
            while (it.hasNext()) {
                a2.c(((Integer) it.next()).intValue());
            }
            w10 = a2.a();
        } else {
            w10 = w6;
        }
        if (!w10.equals(((f3.q) vVar).g())) {
            vVar.c(w10);
        }
        if (N4.equals(w6)) {
            return;
        }
        this.n.e(19, new Ch.d(8, w6));
    }

    public final void c0(Surface surface) {
        Object obj = this.f6976X;
        boolean z5 = true;
        boolean z6 = (obj == null || obj == surface) ? false : true;
        long j10 = z6 ? this.f6955C : -9223372036854775807L;
        Q q5 = this.m;
        if (!q5.f7055K && q5.f7086j.getThread().isAlive()) {
            C0213f c0213f = new C0213f(q5.f7091q);
            q5.f7084h.a(30, new Pair(surface, c0213f)).b();
            if (j10 != -9223372036854775807L) {
                z5 = c0213f.c(j10);
            }
        }
        if (z6) {
            Object obj2 = this.f6976X;
            Surface surface2 = this.f6977Y;
            if (obj2 == surface2) {
                surface2.release();
                this.f6977Y = null;
            }
        }
        this.f6976X = surface;
        if (z5) {
            return;
        }
        h0(C0493k.d(new S(3), 1003));
    }

    public final void d0(Surface surface) {
        m0();
        V();
        c0(surface);
        int i10 = surface == null ? 0 : -1;
        R(i10, i10);
    }

    public final void e0(SurfaceHolder surfaceHolder) {
        m0();
        if (surfaceHolder == null) {
            D();
            return;
        }
        V();
        this.b0 = true;
        this.f6978Z = surfaceHolder;
        surfaceHolder.addCallback(this.f7017x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            c0(null);
            R(0, 0);
        } else {
            c0(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            R(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void f0(SurfaceView surfaceView) {
        m0();
        if (!(surfaceView instanceof j3.k)) {
            e0(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        V();
        this.f6979a0 = (j3.k) surfaceView;
        p0 E10 = E(this.f7018y);
        P4.y.x(!E10.f7332f);
        E10.f7329c = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        j3.k kVar = this.f6979a0;
        P4.y.x(!E10.f7332f);
        E10.f7330d = kVar;
        E10.b();
        j3.k kVar2 = this.f6979a0;
        C c2 = this.f7017x;
        kVar2.a(c2);
        c0(this.f6979a0.getVideoSurface());
        SurfaceHolder holder = surfaceView.getHolder();
        this.b0 = false;
        this.f6978Z = holder;
        holder.addCallback(c2);
        Surface surface = this.f6978Z.getSurface();
        if (surface == null || !surface.isValid()) {
            R(0, 0);
        } else {
            Rect surfaceFrame = this.f6978Z.getSurfaceFrame();
            R(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void g0(float f6) {
        m0();
        final float i10 = C2.P.i(f6, BitmapDescriptorFactory.HUE_RED, 1.0f);
        if (this.f6988g0 == i10) {
            return;
        }
        this.f6988g0 = i10;
        this.m.f7084h.a(32, Float.valueOf(i10)).b();
        this.n.e(22, new InterfaceC0220m() { // from class: I2.r
            @Override // C2.InterfaceC0220m
            public final void invoke(Object obj) {
                ((z2.K) obj).onVolumeChanged(i10);
            }
        });
    }

    @Override // z2.M
    public final long getContentPosition() {
        m0();
        return H(this.f7012t0);
    }

    @Override // z2.M
    public final int getCurrentAdGroupIndex() {
        m0();
        if (isPlayingAd()) {
            return this.f7012t0.f7282b.f23256b;
        }
        return -1;
    }

    @Override // z2.M
    public final int getCurrentAdIndexInAdGroup() {
        m0();
        if (isPlayingAd()) {
            return this.f7012t0.f7282b.f23257c;
        }
        return -1;
    }

    @Override // z2.M
    public final int getCurrentMediaItemIndex() {
        m0();
        int J10 = J(this.f7012t0);
        if (J10 == -1) {
            return 0;
        }
        return J10;
    }

    @Override // z2.M
    public final int getCurrentPeriodIndex() {
        m0();
        if (!this.f7012t0.f7281a.p()) {
            m0 m0Var = this.f7012t0;
            return m0Var.f7281a.b(m0Var.f7282b.f23255a);
        }
        int i10 = this.f7013u0;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    @Override // z2.M
    public final long getCurrentPosition() {
        m0();
        return C2.P.e0(I(this.f7012t0));
    }

    @Override // z2.M
    public final z2.Q getCurrentTimeline() {
        m0();
        return this.f7012t0.f7281a;
    }

    @Override // z2.M
    public final z2.Y getCurrentTracks() {
        m0();
        return this.f7012t0.f7289i.f44538d;
    }

    @Override // z2.M
    public final boolean getPlayWhenReady() {
        m0();
        return this.f7012t0.f7292l;
    }

    @Override // z2.M
    public final int getPlaybackState() {
        m0();
        return this.f7012t0.f7285e;
    }

    @Override // z2.M
    public final int getPlaybackSuppressionReason() {
        m0();
        return this.f7012t0.n;
    }

    @Override // z2.M
    public final z2.G getPlayerError() {
        m0();
        return this.f7012t0.f7286f;
    }

    @Override // z2.M
    public final long getTotalBufferedDuration() {
        m0();
        return C2.P.e0(this.f7012t0.f7296r);
    }

    public final void h0(C0493k c0493k) {
        m0 m0Var = this.f7012t0;
        m0 c2 = m0Var.c(m0Var.f7282b);
        c2.f7295q = c2.f7297s;
        c2.f7296r = 0L;
        m0 O6 = O(c2, 1);
        if (c0493k != null) {
            O6 = O6.f(c0493k);
        }
        m0 m0Var2 = O6;
        this.f6963K++;
        C2.K k10 = this.m.f7084h;
        k10.getClass();
        C2.J b7 = C2.K.b();
        b7.f2279a = k10.f2281a.obtainMessage(6);
        b7.b();
        k0(m0Var2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void i0() {
        z2.I i10 = this.f6972T;
        String str = C2.P.f2293a;
        I i11 = this.f6987g;
        boolean isPlayingAd = i11.isPlayingAd();
        boolean r5 = i11.r();
        boolean n = i11.n();
        boolean m = i11.m();
        boolean q5 = i11.q();
        boolean p10 = i11.p();
        boolean p11 = i11.getCurrentTimeline().p();
        J0 j02 = new J0(15);
        C1636m c1636m = (C1636m) j02.f52359b;
        SparseBooleanArray sparseBooleanArray = this.f6981d.f58772a.f58900a;
        c1636m.getClass();
        boolean z5 = false;
        for (int i12 = 0; i12 < sparseBooleanArray.size(); i12++) {
            P4.y.n(i12, sparseBooleanArray.size());
            c1636m.a(sparseBooleanArray.keyAt(i12));
        }
        boolean z6 = !isPlayingAd;
        j02.f(4, z6);
        j02.f(5, r5 && !isPlayingAd);
        j02.f(6, n && !isPlayingAd);
        j02.f(7, !p11 && (n || !q5 || r5) && !isPlayingAd);
        j02.f(8, m && !isPlayingAd);
        j02.f(9, !p11 && (m || (q5 && p10)) && !isPlayingAd);
        j02.f(10, z6);
        j02.f(11, r5 && !isPlayingAd);
        if (r5 && !isPlayingAd) {
            z5 = true;
        }
        j02.f(12, z5);
        z2.I i13 = new z2.I(c1636m.b());
        this.f6972T = i13;
        if (i13.equals(i10)) {
            return;
        }
        this.n.c(13, new C0504w(this));
    }

    @Override // z2.M
    public final boolean isPlayingAd() {
        m0();
        return this.f7012t0.f7282b.b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        m0();
        return this.f6966N;
    }

    public final void j0(int i10, boolean z5) {
        int i11 = this.f6966N ? 4 : (this.f7012t0.n != 1 || z5) ? 0 : 1;
        m0 m0Var = this.f7012t0;
        if (m0Var.f7292l == z5 && m0Var.n == i11 && m0Var.m == i10) {
            return;
        }
        this.f6963K++;
        if (m0Var.f7294p) {
            m0Var = m0Var.a();
        }
        m0 e10 = m0Var.e(i10, i11, z5);
        int i12 = i10 | (i11 << 4);
        C2.K k10 = this.m.f7084h;
        k10.getClass();
        C2.J b7 = C2.K.b();
        b7.f2279a = k10.f2281a.obtainMessage(1, z5 ? 1 : 0, i12);
        b7.b();
        k0(e10, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void k0(final m0 m0Var, final int i10, boolean z5, final int i11, long j10, int i12, boolean z6) {
        Pair pair;
        int i13;
        final C5398y c5398y;
        boolean z10;
        boolean z11;
        boolean z12;
        int i14;
        int i15;
        Object obj;
        C5398y c5398y2;
        Object obj2;
        long j11;
        long j12;
        long j13;
        long M8;
        Object obj3;
        C5398y c5398y3;
        Object obj4;
        m0 m0Var2 = this.f7012t0;
        this.f7012t0 = m0Var;
        boolean equals = m0Var2.f7281a.equals(m0Var.f7281a);
        z2.P p10 = (z2.P) this.f50144b;
        z2.O o3 = this.f7003p;
        z2.Q q5 = m0Var2.f7281a;
        C1550C c1550c = m0Var2.f7282b;
        z2.Q q10 = m0Var.f7281a;
        C1550C c1550c2 = m0Var.f7282b;
        if (q10.p() && q5.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (q10.p() != q5.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (q5.m(q5.g(c1550c.f23255a, o3).f58785c, p10, 0L).f58792a.equals(q10.m(q10.g(c1550c2.f23255a, o3).f58785c, p10, 0L).f58792a)) {
            pair = (z5 && i11 == 0 && c1550c.f23258d < c1550c2.f23258d) ? new Pair(Boolean.TRUE, 0) : (z5 && i11 == 1 && z6) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z5 && i11 == 0) {
                i13 = 1;
            } else if (z5 && i11 == 1) {
                i13 = 2;
            } else {
                if (equals) {
                    throw new IllegalStateException();
                }
                i13 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i13));
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        final int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            c5398y = !m0Var.f7281a.p() ? m0Var.f7281a.m(m0Var.f7281a.g(m0Var.f7282b.f23255a, this.f7003p).f58785c, (z2.P) this.f50144b, 0L).f58794c : null;
            this.f7010s0 = C5373B.f58735B;
        } else {
            c5398y = null;
        }
        if (booleanValue || !m0Var2.f7290j.equals(m0Var.f7290j)) {
            C5372A a2 = this.f7010s0.a();
            List list = m0Var.f7290j;
            for (int i16 = 0; i16 < list.size(); i16++) {
                z2.D d7 = (z2.D) list.get(i16);
                int i17 = 0;
                while (true) {
                    InterfaceC5374C[] interfaceC5374CArr = d7.f58760a;
                    if (i17 < interfaceC5374CArr.length) {
                        interfaceC5374CArr[i17].b(a2);
                        i17++;
                    }
                }
            }
            this.f7010s0 = new C5373B(a2);
        }
        C5373B C9 = C();
        boolean equals2 = C9.equals(this.f6973U);
        this.f6973U = C9;
        boolean z13 = m0Var2.f7292l != m0Var.f7292l;
        boolean z14 = m0Var2.f7285e != m0Var.f7285e;
        if (z14 || z13) {
            l0();
        }
        boolean z15 = m0Var2.f7287g != m0Var.f7287g;
        if (!equals) {
            final int i18 = 0;
            this.n.c(0, new InterfaceC0220m() { // from class: I2.u
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj5) {
                    switch (i18) {
                        case 0:
                            ((z2.K) obj5).onTimelineChanged(((m0) m0Var).f7281a, i10);
                            break;
                        default:
                            ((z2.K) obj5).onMediaItemTransition((C5398y) m0Var, i10);
                            break;
                    }
                }
            });
        }
        if (z5) {
            z2.O o10 = new z2.O();
            if (m0Var2.f7281a.p()) {
                z10 = booleanValue;
                z11 = equals2;
                z12 = z14;
                i14 = i12;
                i15 = i14;
                obj = null;
                c5398y2 = null;
                obj2 = null;
            } else {
                Object obj5 = m0Var2.f7282b.f23255a;
                m0Var2.f7281a.g(obj5, o10);
                int i19 = o10.f58785c;
                int b7 = m0Var2.f7281a.b(obj5);
                z10 = booleanValue;
                z11 = equals2;
                z12 = z14;
                obj = m0Var2.f7281a.m(i19, (z2.P) this.f50144b, 0L).f58792a;
                c5398y2 = ((z2.P) this.f50144b).f58794c;
                obj2 = obj5;
                i14 = i19;
                i15 = b7;
            }
            if (i11 == 0) {
                if (m0Var2.f7282b.b()) {
                    C1550C c1550c3 = m0Var2.f7282b;
                    j13 = o10.a(c1550c3.f23256b, c1550c3.f23257c);
                    M8 = M(m0Var2);
                } else if (m0Var2.f7282b.f23259e != -1) {
                    j13 = M(this.f7012t0);
                    M8 = j13;
                } else {
                    j11 = o10.f58787e;
                    j12 = o10.f58786d;
                    j13 = j11 + j12;
                    M8 = j13;
                }
            } else if (m0Var2.f7282b.b()) {
                j13 = m0Var2.f7297s;
                M8 = M(m0Var2);
            } else {
                j11 = o10.f58787e;
                j12 = m0Var2.f7297s;
                j13 = j11 + j12;
                M8 = j13;
            }
            long e02 = C2.P.e0(j13);
            long e03 = C2.P.e0(M8);
            C1550C c1550c4 = m0Var2.f7282b;
            final z2.L l10 = new z2.L(obj, i14, c5398y2, obj2, i15, e02, e03, c1550c4.f23256b, c1550c4.f23257c);
            z2.P p11 = (z2.P) this.f50144b;
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            int currentPeriodIndex = getCurrentPeriodIndex();
            if (this.f7012t0.f7281a.p()) {
                obj3 = null;
                c5398y3 = null;
                obj4 = null;
            } else {
                m0 m0Var3 = this.f7012t0;
                Object obj6 = m0Var3.f7282b.f23255a;
                m0Var3.f7281a.g(obj6, this.f7003p);
                currentPeriodIndex = this.f7012t0.f7281a.b(obj6);
                Object obj7 = this.f7012t0.f7281a.m(currentMediaItemIndex, p11, 0L).f58792a;
                c5398y3 = p11.f58794c;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i20 = currentPeriodIndex;
            long e04 = C2.P.e0(j10);
            long e05 = this.f7012t0.f7282b.b() ? C2.P.e0(M(this.f7012t0)) : e04;
            C1550C c1550c5 = this.f7012t0.f7282b;
            final z2.L l11 = new z2.L(obj3, currentMediaItemIndex, c5398y3, obj4, i20, e04, e05, c1550c5.f23256b, c1550c5.f23257c);
            this.n.c(11, new InterfaceC0220m() { // from class: I2.y
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj8) {
                    z2.K k10 = (z2.K) obj8;
                    int i21 = i11;
                    k10.onPositionDiscontinuity(i21);
                    k10.onPositionDiscontinuity(l10, l11, i21);
                }
            });
        } else {
            z10 = booleanValue;
            z11 = equals2;
            z12 = z14;
        }
        if (z10) {
            final int i21 = 1;
            this.n.c(1, new InterfaceC0220m() { // from class: I2.u
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj52) {
                    switch (i21) {
                        case 0:
                            ((z2.K) obj52).onTimelineChanged(((m0) c5398y).f7281a, intValue);
                            break;
                        default:
                            ((z2.K) obj52).onMediaItemTransition((C5398y) c5398y, intValue);
                            break;
                    }
                }
            });
        }
        if (m0Var2.f7286f != m0Var.f7286f) {
            final int i22 = 8;
            this.n.c(10, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj8) {
                    z2.K k10 = (z2.K) obj8;
                    switch (i22) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
            if (m0Var.f7286f != null) {
                final int i23 = 9;
                this.n.c(10, new InterfaceC0220m() { // from class: I2.q
                    @Override // C2.InterfaceC0220m
                    public final void invoke(Object obj8) {
                        z2.K k10 = (z2.K) obj8;
                        switch (i23) {
                            case 0:
                                k10.onTracksChanged(m0Var.f7289i.f44538d);
                                break;
                            case 1:
                                m0 m0Var4 = m0Var;
                                k10.onLoadingChanged(m0Var4.f7287g);
                                k10.onIsLoadingChanged(m0Var4.f7287g);
                                break;
                            case 2:
                                m0 m0Var5 = m0Var;
                                k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                                break;
                            case 3:
                                k10.onPlaybackStateChanged(m0Var.f7285e);
                                break;
                            case 4:
                                m0 m0Var6 = m0Var;
                                k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                                break;
                            case 5:
                                k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                                break;
                            case 6:
                                k10.onIsPlayingChanged(m0Var.m());
                                break;
                            case 7:
                                k10.onPlaybackParametersChanged(m0Var.f7293o);
                                break;
                            case 8:
                                k10.onPlayerErrorChanged(m0Var.f7286f);
                                break;
                            default:
                                k10.onPlayerError(m0Var.f7286f);
                                break;
                        }
                    }
                });
            }
        }
        f3.x xVar = m0Var2.f7289i;
        f3.x xVar2 = m0Var.f7289i;
        if (xVar != xVar2) {
            f3.v vVar = this.f6993j;
            Object obj8 = xVar2.f44539e;
            vVar.getClass();
            final int i24 = 0;
            this.n.c(2, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i24) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (!z11) {
            this.n.c(14, new B5.K(3, this.f6973U));
        }
        if (z15) {
            final int i25 = 1;
            this.n.c(3, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i25) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (z12 || z13) {
            final int i26 = 2;
            this.n.c(-1, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i26) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (z12) {
            final int i27 = 3;
            this.n.c(4, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i27) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (z13 || m0Var2.m != m0Var.m) {
            final int i28 = 4;
            this.n.c(5, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i28) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (m0Var2.n != m0Var.n) {
            final int i29 = 5;
            this.n.c(6, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i29) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (m0Var2.m() != m0Var.m()) {
            final int i30 = 6;
            this.n.c(7, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i30) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        if (!m0Var2.f7293o.equals(m0Var.f7293o)) {
            final int i31 = 7;
            this.n.c(12, new InterfaceC0220m() { // from class: I2.q
                @Override // C2.InterfaceC0220m
                public final void invoke(Object obj82) {
                    z2.K k10 = (z2.K) obj82;
                    switch (i31) {
                        case 0:
                            k10.onTracksChanged(m0Var.f7289i.f44538d);
                            break;
                        case 1:
                            m0 m0Var4 = m0Var;
                            k10.onLoadingChanged(m0Var4.f7287g);
                            k10.onIsLoadingChanged(m0Var4.f7287g);
                            break;
                        case 2:
                            m0 m0Var5 = m0Var;
                            k10.onPlayerStateChanged(m0Var5.f7292l, m0Var5.f7285e);
                            break;
                        case 3:
                            k10.onPlaybackStateChanged(m0Var.f7285e);
                            break;
                        case 4:
                            m0 m0Var6 = m0Var;
                            k10.onPlayWhenReadyChanged(m0Var6.f7292l, m0Var6.m);
                            break;
                        case 5:
                            k10.onPlaybackSuppressionReasonChanged(m0Var.n);
                            break;
                        case 6:
                            k10.onIsPlayingChanged(m0Var.m());
                            break;
                        case 7:
                            k10.onPlaybackParametersChanged(m0Var.f7293o);
                            break;
                        case 8:
                            k10.onPlayerErrorChanged(m0Var.f7286f);
                            break;
                        default:
                            k10.onPlayerError(m0Var.f7286f);
                            break;
                    }
                }
            });
        }
        i0();
        this.n.b();
        if (m0Var2.f7294p != m0Var.f7294p) {
            Iterator it = this.f7001o.iterator();
            while (it.hasNext()) {
                ((C) it.next()).f6940a.l0();
            }
        }
    }

    public final void l0() {
        int playbackState = getPlaybackState();
        C2.U u = this.f6954B;
        C2.T t9 = this.f6953A;
        boolean z5 = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                m0();
                boolean z6 = this.f7012t0.f7294p;
                if (getPlayWhenReady() && !z6) {
                    z5 = true;
                }
                t9.b(z5);
                u.a(getPlayWhenReady());
                return;
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        t9.b(false);
        u.a(false);
    }

    public final void m0() {
        this.f6983e.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.u;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = C2.P.f2293a;
            Locale locale = Locale.US;
            String o3 = A.B.o("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f6994j0) {
                throw new IllegalStateException(o3);
            }
            AbstractC0209b.h("ExoPlayerImpl", o3, this.f6996k0 ? null : new IllegalStateException());
            this.f6996k0 = true;
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        m0();
        W(4, 15, imageOutput);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z5) {
        z2.W w6;
        m0();
        if (z5 == this.f6966N) {
            return;
        }
        this.f6966N = z5;
        u0 u0Var = this.f6968P;
        if (!u0Var.f7364a.isEmpty()) {
            f3.v vVar = this.f6993j;
            vVar.getClass();
            C3269j g8 = ((f3.q) vVar).g();
            if (z5) {
                this.f6967O = g8.f58854w;
                hd.S s6 = u0Var.f7364a;
                z2.V a2 = g8.a();
                cc.i it = s6.iterator();
                while (it.hasNext()) {
                    a2.c(((Integer) it.next()).intValue());
                }
                w6 = a2.a();
            } else {
                g8.getClass();
                C3268i c3268i = new C3268i(g8);
                c3268i.d(this.f6967O);
                C3269j c3269j = new C3269j(c3268i);
                this.f6967O = null;
                w6 = c3269j;
            }
            if (!w6.equals(g8)) {
                vVar.c(w6);
            }
        }
        this.m.f7084h.a(36, Boolean.valueOf(z5)).b();
        m0 m0Var = this.f7012t0;
        j0(m0Var.m, m0Var.f7292l);
    }

    @Override // ji.y
    public final void v(int i10, long j10, boolean z5) {
        m0();
        if (i10 == -1) {
            return;
        }
        P4.y.k(i10 >= 0);
        z2.Q q5 = this.f7012t0.f7281a;
        if (q5.p() || i10 < q5.o()) {
            J2.d dVar = this.f7011t;
            if (!dVar.f8152i) {
                J2.a g8 = dVar.g();
                dVar.f8152i = true;
                dVar.l(g8, -1, new J2.c(g8));
            }
            this.f6963K++;
            if (isPlayingAd()) {
                AbstractC0209b.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                N n = new N(this.f7012t0);
                n.a(1);
                I i11 = this.f6997l.f7371a;
                i11.f6995k.c(new Aa.c(10, i11, n));
                return;
            }
            m0 m0Var = this.f7012t0;
            int i12 = m0Var.f7285e;
            if (i12 == 3 || (i12 == 4 && !q5.p())) {
                m0Var = this.f7012t0.h(2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            m0 P5 = P(m0Var, q5, Q(q5, i10, j10));
            this.m.f7084h.a(3, new P(q5, i10, C2.P.Q(j10))).b();
            k0(P5, 0, true, 1, I(P5), currentMediaItemIndex, z5);
        }
    }
}
