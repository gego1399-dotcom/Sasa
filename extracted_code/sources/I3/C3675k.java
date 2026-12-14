package i3;

import C2.AbstractC0209b;
import C2.AbstractC0211d;
import C2.I;
import C2.P;
import Fi.N;
import I2.AbstractC0483a;
import I2.C0485c;
import I2.C0486d;
import I2.C0487e;
import I2.s0;
import I2.u0;
import K2.C0557w;
import K2.RunnableC0555u;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import c3.C1550C;
import c3.e0;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import hd.J;
import hd.l0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import z2.C5382h;
import z2.C5387m;
import z2.O;
import z2.Q;
import z2.b0;
import z2.c0;

/* renamed from: i3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3675k extends T2.s {

    /* renamed from: n2, reason: collision with root package name */
    public static final int[] f46725n2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: o2, reason: collision with root package name */
    public static boolean f46726o2;

    /* renamed from: p2, reason: collision with root package name */
    public static boolean f46727p2;

    /* renamed from: A1, reason: collision with root package name */
    public final u f46728A1;

    /* renamed from: B1, reason: collision with root package name */
    public final Hh.G f46729B1;

    /* renamed from: C1, reason: collision with root package name */
    public final long f46730C1;

    /* renamed from: D1, reason: collision with root package name */
    public final v f46731D1;

    /* renamed from: E1, reason: collision with root package name */
    public final PriorityQueue f46732E1;

    /* renamed from: F1, reason: collision with root package name */
    public D2.j f46733F1;
    public boolean G1;

    /* renamed from: H1, reason: collision with root package name */
    public boolean f46734H1;

    /* renamed from: I1, reason: collision with root package name */
    public InterfaceC3664H f46735I1;
    public boolean J1;

    /* renamed from: K1, reason: collision with root package name */
    public int f46736K1;

    /* renamed from: L1, reason: collision with root package name */
    public List f46737L1;
    public Surface M1;

    /* renamed from: N1, reason: collision with root package name */
    public PlaceholderSurface f46738N1;

    /* renamed from: O1, reason: collision with root package name */
    public C2.A f46739O1;

    /* renamed from: P1, reason: collision with root package name */
    public boolean f46740P1;

    /* renamed from: Q1, reason: collision with root package name */
    public int f46741Q1;

    /* renamed from: R1, reason: collision with root package name */
    public int f46742R1;

    /* renamed from: S1, reason: collision with root package name */
    public long f46743S1;

    /* renamed from: T1, reason: collision with root package name */
    public int f46744T1;

    /* renamed from: U1, reason: collision with root package name */
    public int f46745U1;
    public int V1;

    /* renamed from: W1, reason: collision with root package name */
    public u0 f46746W1;

    /* renamed from: X1, reason: collision with root package name */
    public long f46747X1;
    public boolean Y1;

    /* renamed from: Z1, reason: collision with root package name */
    public long f46748Z1;
    public int a2;

    /* renamed from: b2, reason: collision with root package name */
    public long f46749b2;
    public c0 c2;

    /* renamed from: d2, reason: collision with root package name */
    public c0 f46750d2;

    /* renamed from: e2, reason: collision with root package name */
    public int f46751e2;

    /* renamed from: f2, reason: collision with root package name */
    public boolean f46752f2;

    /* renamed from: g2, reason: collision with root package name */
    public int f46753g2;

    /* renamed from: h2, reason: collision with root package name */
    public C3674j f46754h2;

    /* renamed from: i2, reason: collision with root package name */
    public t f46755i2;

    /* renamed from: j2, reason: collision with root package name */
    public long f46756j2;

    /* renamed from: k2, reason: collision with root package name */
    public long f46757k2;

    /* renamed from: l2, reason: collision with root package name */
    public boolean f46758l2;

    /* renamed from: m2, reason: collision with root package name */
    public int f46759m2;

    /* renamed from: v1, reason: collision with root package name */
    public final Context f46760v1;

    /* renamed from: w1, reason: collision with root package name */
    public final boolean f46761w1;

    /* renamed from: x1, reason: collision with root package name */
    public final C0557w f46762x1;

    /* renamed from: y1, reason: collision with root package name */
    public final int f46763y1;

    /* renamed from: z1, reason: collision with root package name */
    public final boolean f46764z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3675k(i3.C3673i r8) {
        /*
            r7 = this;
            android.content.Context r0 = r8.f46716a
            android.content.Context r1 = r0.getApplicationContext()
            T2.k r2 = r8.f46718c
            r3 = 1106247680(0x41f00000, float:30.0)
            r4 = 2
            r7.<init>(r1, r4, r2, r3)
            android.content.Context r0 = r0.getApplicationContext()
            r7.f46760v1 = r0
            int r1 = r8.f46722g
            r7.f46763y1 = r1
            r1 = 0
            r7.f46735I1 = r1
            K2.w r2 = new K2.w
            android.os.Handler r3 = r8.f46720e
            I2.C r4 = r8.f46721f
            r5 = 1
            r2.<init>(r3, r4, r5)
            r7.f46762x1 = r2
            i3.H r2 = r7.f46735I1
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L2f
            r2 = r3
            goto L30
        L2f:
            r2 = r4
        L30:
            r7.f46761w1 = r2
            i3.u r2 = new i3.u
            long r5 = r8.f46719d
            r2.<init>(r0, r7, r5)
            r7.f46728A1 = r2
            Hh.G r8 = new Hh.G
            r8.<init>()
            r7.f46729B1 = r8
            java.lang.String r8 = "NVIDIA"
            java.lang.String r0 = android.os.Build.MANUFACTURER
            boolean r8 = r8.equals(r0)
            r7.f46764z1 = r8
            C2.A r8 = C2.A.f2233c
            r7.f46739O1 = r8
            r7.f46741Q1 = r3
            r7.f46742R1 = r4
            z2.c0 r8 = z2.c0.f58876d
            r7.c2 = r8
            r7.f46753g2 = r4
            r7.f46750d2 = r1
            r8 = -1000(0xfffffffffffffc18, float:NaN)
            r7.f46751e2 = r8
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.f46756j2 = r2
            r7.f46757k2 = r2
            java.util.PriorityQueue r8 = new java.util.PriorityQueue
            r8.<init>()
            r7.f46732E1 = r8
            r7.f46730C1 = r2
            r7.f46731D1 = r1
            r7.f46746W1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.C3675k.<init>(i3.i):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0736, code lost:
    
        if (r0.equals("ELUGA_Ray_X") == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x08b7, code lost:
    
        if (r13.equals("JSN-L21") == false) goto L664;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean D0(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 3206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.C3675k.D0(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (r3.equals("video/av01") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int E0(T2.o r11, androidx.media3.common.b r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.C3675k.E0(T2.o, androidx.media3.common.b):int");
    }

    public static List F0(Context context, T2.i iVar, androidx.media3.common.b bVar, boolean z5, boolean z6) {
        String str = bVar.n;
        if (str == null) {
            return l0.f46302e;
        }
        if ("video/dolby-vision".equals(str) && !AbstractC2093y.s(context)) {
            String c2 = T2.x.c(bVar);
            List a2 = c2 == null ? l0.f46302e : iVar.a(c2, z5, z6);
            if (!a2.isEmpty()) {
                return a2;
            }
        }
        return T2.x.g(iVar, bVar, z5, z6);
    }

    public static int G0(T2.o oVar, androidx.media3.common.b bVar) {
        int i10 = bVar.f21809o;
        List list = bVar.f21811q;
        if (i10 == -1) {
            return E0(oVar, bVar);
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += ((byte[]) list.get(i12)).length;
        }
        return bVar.f21809o + i11;
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void C(float f6, float f10) {
        super.C(f6, f10);
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            interfaceC3664H.q(f6);
        } else {
            this.f46728A1.h(f6);
        }
        v vVar = this.f46731D1;
        if (vVar != null) {
            vVar.d(f6);
        }
    }

    @Override // I2.AbstractC0483a
    public final boolean F(long j10) {
        if (this.f15614e1 == -9223372036854775807L || j10 < this.f46747X1) {
            return false;
        }
        long j11 = this.f15622m1;
        return j11 == -9223372036854775807L || j10 > j11;
    }

    public final Surface H0(T2.o oVar) {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            return interfaceC3664H.l();
        }
        Surface surface = this.M1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && oVar.f15555h) {
            return null;
        }
        P4.y.x(P0(oVar));
        PlaceholderSurface placeholderSurface = this.f46738N1;
        if (placeholderSurface != null && placeholderSurface.f21867a != oVar.f15553f && placeholderSurface != null) {
            placeholderSurface.release();
            this.f46738N1 = null;
        }
        if (this.f46738N1 == null) {
            this.f46738N1 = PlaceholderSurface.b(oVar.f15553f);
        }
        return this.f46738N1;
    }

    @Override // T2.s
    public final C0487e I(T2.o oVar, androidx.media3.common.b bVar, androidx.media3.common.b bVar2) {
        int i10;
        C0487e b7 = oVar.b(bVar, bVar2);
        int i11 = b7.f7190e;
        D2.j jVar = this.f46733F1;
        jVar.getClass();
        if (bVar2.u > jVar.f3176a || bVar2.f21815v > jVar.f3177b) {
            i11 |= 256;
        }
        if (G0(oVar, bVar2) > jVar.f3178c) {
            i11 |= 64;
        }
        if (this.f46742R1 != Integer.MIN_VALUE) {
            float f6 = bVar.f21818y;
            if (f6 != -1.0f) {
                float f10 = bVar2.f21818y;
                if (f10 != -1.0f && Math.abs(f10 - f6) > 1.0f && ((i10 = Build.VERSION.SDK_INT) < 30 || (i10 == 30 && Build.MODEL.startsWith("MiTV")))) {
                    i11 |= 65536;
                }
            }
        }
        int i12 = i11;
        return new C0487e(oVar.f15548a, bVar, bVar2, i12 != 0 ? 0 : b7.f7189d, i12);
    }

    public final boolean I0(T2.o oVar) {
        if (this.f46735I1 != null) {
            return true;
        }
        Surface surface = this.M1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && oVar.f15555h) || P0(oVar);
        }
        return true;
    }

    @Override // T2.s
    public final T2.n J(IllegalStateException illegalStateException, T2.o oVar) {
        return new C3670f(illegalStateException, oVar, this.M1);
    }

    public final boolean J0(H2.f fVar) {
        if (l() || fVar.b(536870912)) {
            return true;
        }
        long j10 = this.f46757k2;
        return j10 == -9223372036854775807L || j10 - (fVar.f6106f - this.f15621l1.f15570c) <= 100000;
    }

    public final void K0() {
        if (this.f46744T1 > 0) {
            this.f7141g.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = elapsedRealtime - this.f46743S1;
            int i10 = this.f46744T1;
            C0557w c0557w = this.f46762x1;
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new RunnableC3659C(c0557w, i10, j10));
            }
            this.f46744T1 = 0;
            this.f46743S1 = elapsedRealtime;
        }
    }

    public final void L0() {
        T2.l lVar;
        if (this.f46752f2 && (lVar = this.f15587N) != null) {
            this.f46754h2 = new C3674j(this, lVar);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                lVar.b(bundle);
            }
        }
    }

    public final void M0(T2.l lVar, int i10, long j10) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        lVar.m(i10, j10);
        Trace.endSection();
        this.f15620k1.f7177e++;
        this.f46745U1 = 0;
        if (this.f46735I1 == null) {
            c0 c0Var = this.c2;
            boolean equals = c0Var.equals(c0.f58876d);
            C0557w c0557w = this.f46762x1;
            if (!equals && !c0Var.equals(this.f46750d2)) {
                this.f46750d2 = c0Var;
                c0557w.b(c0Var);
            }
            u uVar = this.f46728A1;
            boolean z5 = uVar.f46806e != 3;
            uVar.f46806e = 3;
            uVar.f46813l.getClass();
            uVar.f46808g = P.Q(SystemClock.elapsedRealtime());
            if (!z5 || (surface = this.M1) == null) {
                return;
            }
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new Od.m(c0557w, surface, SystemClock.elapsedRealtime()));
            }
            this.f46740P1 = true;
        }
    }

    public final void N0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.M1;
        C0557w c0557w = this.f46762x1;
        if (surface2 == surface) {
            if (surface != null) {
                c0 c0Var = this.f46750d2;
                if (c0Var != null) {
                    c0557w.b(c0Var);
                }
                Surface surface3 = this.M1;
                if (surface3 == null || !this.f46740P1 || (handler = c0557w.f9055a) == null) {
                    return;
                }
                handler.post(new Od.m(c0557w, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.M1 = surface;
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        u uVar = this.f46728A1;
        if (interfaceC3664H == null) {
            uVar.g(surface);
        }
        this.f46740P1 = false;
        int i10 = this.f7142h;
        T2.l lVar = this.f15587N;
        if (lVar != null && this.f46735I1 == null) {
            T2.o oVar = this.f15601V;
            oVar.getClass();
            if (!I0(oVar) || this.G1) {
                n0();
                X();
            } else {
                Surface H02 = H0(oVar);
                if (H02 != null) {
                    lVar.h(H02);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    lVar.e();
                }
            }
        }
        if (surface != null) {
            c0 c0Var2 = this.f46750d2;
            if (c0Var2 != null) {
                c0557w.b(c0Var2);
            }
        } else {
            this.f46750d2 = null;
            InterfaceC3664H interfaceC3664H2 = this.f46735I1;
            if (interfaceC3664H2 != null) {
                interfaceC3664H2.r();
            }
        }
        if (i10 == 2) {
            InterfaceC3664H interfaceC3664H3 = this.f46735I1;
            if (interfaceC3664H3 != null) {
                interfaceC3664H3.u(true);
            } else {
                uVar.c(true);
            }
        }
        L0();
    }

    @Override // T2.s
    public final int O(H2.f fVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f46746W1 == null && !this.f46752f2) || fVar.f6106f >= this.f7146l || J0(fVar)) ? 0 : 32;
        }
        return 0;
    }

    public final boolean O0(long j10, long j11, boolean z5, boolean z6) {
        if (this.f46735I1 != null && this.f46761w1) {
            j11 -= -this.f46756j2;
        }
        if (j10 < -500000 && !z5) {
            e0 e0Var = this.f7143i;
            e0Var.getClass();
            int m = e0Var.m(j11 - this.f7145k);
            if (m != 0) {
                this.f46747X1 = j11;
                PriorityQueue priorityQueue = this.f46732E1;
                if (z6) {
                    C0486d c0486d = this.f15620k1;
                    int i10 = c0486d.f7176d + m;
                    c0486d.f7176d = i10;
                    c0486d.f7178f += this.V1;
                    c0486d.f7176d = priorityQueue.size() + i10;
                } else {
                    this.f15620k1.f7182j++;
                    R0(priorityQueue.size() + m, this.V1);
                }
                if (this.f15587N != null) {
                    if (x0()) {
                        n0();
                        X();
                    } else if (v0()) {
                        M();
                    } else {
                        this.p1 = true;
                    }
                }
                InterfaceC3664H interfaceC3664H = this.f46735I1;
                if (interfaceC3664H != null) {
                    interfaceC3664H.s(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // T2.s
    public final float P(float f6, androidx.media3.common.b bVar, androidx.media3.common.b[] bVarArr) {
        T2.o oVar;
        float f10 = -1.0f;
        for (androidx.media3.common.b bVar2 : bVarArr) {
            float f11 = bVar2.f21818y;
            if (f11 != -1.0f) {
                f10 = Math.max(f10, f11);
            }
        }
        float f12 = f10 == -1.0f ? -1.0f : f10 * f6;
        if (this.f46746W1 == null || (oVar = this.f15601V) == null) {
            return f12;
        }
        int i10 = bVar.u;
        int i11 = bVar.f21815v;
        float f13 = -3.4028235E38f;
        if (oVar.f15556i) {
            float f14 = oVar.f15559l;
            if (f14 != -3.4028235E38f && oVar.f15557j == i10 && oVar.f15558k == i11) {
                f13 = f14;
            } else {
                float f15 = 1024.0f;
                if (!oVar.g(1024.0f, i10, i11)) {
                    f13 = BitmapDescriptorFactory.HUE_RED;
                    while (true) {
                        float f16 = f15 - f13;
                        if (Math.abs(f16) <= 5.0f) {
                            break;
                        }
                        float f17 = (f16 / 2.0f) + f13;
                        if (oVar.g(f17, i10, i11)) {
                            f13 = f17;
                        } else {
                            f15 = f17;
                        }
                    }
                } else {
                    f13 = 1024.0f;
                }
                oVar.f15559l = f13;
                oVar.f15557j = i10;
                oVar.f15558k = i11;
            }
        }
        return f12 != -1.0f ? Math.max(f12, f13) : f13;
    }

    public final boolean P0(T2.o oVar) {
        if (this.f46752f2 || D0(oVar.f15548a)) {
            return false;
        }
        return !oVar.f15553f || PlaceholderSurface.a();
    }

    @Override // T2.s
    public final ArrayList Q(T2.i iVar, androidx.media3.common.b bVar, boolean z5) {
        boolean z6 = this.f46752f2;
        Context context = this.f46760v1;
        List F02 = F0(context, iVar, bVar, z5, z6);
        HashMap hashMap = T2.x.f15641a;
        ArrayList arrayList = new ArrayList(F02);
        Collections.sort(arrayList, new T2.t(0, new Ag.b(5, context, bVar)));
        return arrayList;
    }

    public final void Q0(T2.l lVar, int i10) {
        Trace.beginSection("skipVideoBuffer");
        lVar.k(i10);
        Trace.endSection();
        this.f15620k1.f7178f++;
    }

    public final void R0(int i10, int i11) {
        C0486d c0486d = this.f15620k1;
        c0486d.f7180h += i10;
        int i12 = i10 + i11;
        c0486d.f7179g += i12;
        this.f46744T1 += i12;
        int i13 = this.f46745U1 + i12;
        this.f46745U1 = i13;
        c0486d.f7181i = Math.max(i13, c0486d.f7181i);
        int i14 = this.f46763y1;
        if (i14 <= 0 || this.f46744T1 < i14) {
            return;
        }
        K0();
    }

    public final void S0(C1550C c1550c) {
        Q q5 = this.f7148p;
        if (q5.p()) {
            this.f46757k2 = -9223372036854775807L;
            return;
        }
        int b7 = q5.b(c1550c.f23255a);
        if (b7 == -1) {
            this.f46757k2 = -9223372036854775807L;
        } else {
            this.f46757k2 = q5.f(b7, new O(), false).f58786d;
        }
    }

    @Override // T2.s
    public final A8.a T(T2.o oVar, androidx.media3.common.b bVar, MediaCrypto mediaCrypto, float f6) {
        C5382h c5382h;
        int i10;
        D2.j jVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i11;
        int i12;
        char c2;
        boolean z5;
        Pair c4;
        int E02;
        String str = oVar.f15550c;
        androidx.media3.common.b[] bVarArr = this.f7144j;
        bVarArr.getClass();
        int i13 = bVar.u;
        float f10 = bVar.f21818y;
        C5382h c5382h2 = bVar.f21784D;
        int i14 = bVar.f21815v;
        int G02 = G0(oVar, bVar);
        if (bVarArr.length == 1) {
            if (G02 != -1 && (E02 = E0(oVar, bVar)) != -1) {
                G02 = Math.min((int) (G02 * 1.5f), E02);
            }
            jVar = new D2.j(i13, i14, G02);
            c5382h = c5382h2;
            i10 = i14;
        } else {
            int length = bVarArr.length;
            int i15 = i13;
            int i16 = i14;
            int i17 = 0;
            boolean z6 = false;
            while (i17 < length) {
                androidx.media3.common.b bVar2 = bVarArr[i17];
                androidx.media3.common.b[] bVarArr2 = bVarArr;
                if (c5382h2 != null && bVar2.f21784D == null) {
                    C5387m a2 = bVar2.a();
                    a2.f58903C = c5382h2;
                    bVar2 = new androidx.media3.common.b(a2);
                }
                C0487e b7 = oVar.b(bVar, bVar2);
                int i18 = length;
                int i19 = bVar2.f21815v;
                if (b7.f7189d != 0) {
                    int i20 = bVar2.u;
                    i12 = i17;
                    c2 = 65535;
                    z6 |= i20 == -1 || i19 == -1;
                    i15 = Math.max(i15, i20);
                    i16 = Math.max(i16, i19);
                    G02 = Math.max(G02, G0(oVar, bVar2));
                } else {
                    i12 = i17;
                    c2 = 65535;
                }
                length = i18;
                i17 = i12 + 1;
                bVarArr = bVarArr2;
            }
            if (z6) {
                AbstractC0209b.g("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i15 + Param.f34045X + i16);
                boolean z10 = i14 > i13;
                int i21 = z10 ? i14 : i13;
                boolean z11 = z10;
                int i22 = z10 ? i13 : i14;
                float f11 = i22 / i21;
                int i23 = 0;
                while (true) {
                    c5382h = c5382h2;
                    if (i23 >= 9) {
                        break;
                    }
                    int i24 = f46725n2[i23];
                    int i25 = i23;
                    int i26 = (int) (i24 * f11);
                    if (i24 <= i21 || i26 <= i22) {
                        break;
                    }
                    if (!z11) {
                        i26 = i24;
                    }
                    if (!z11) {
                        i24 = i26;
                    }
                    int i27 = i22;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = oVar.f15551d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i11 = i21;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i11 = i21;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(P.g(i26, widthAlignment) * widthAlignment, P.g(i24, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i10 = i14;
                        if (oVar.g(f10, point.x, point.y)) {
                            break;
                        }
                    } else {
                        i10 = i14;
                    }
                    i23 = i25 + 1;
                    i14 = i10;
                    c5382h2 = c5382h;
                    i22 = i27;
                    i21 = i11;
                }
                i10 = i14;
                point = null;
                if (point != null) {
                    i15 = Math.max(i15, point.x);
                    i16 = Math.max(i16, point.y);
                    C5387m a10 = bVar.a();
                    a10.f58932t = i15;
                    a10.u = i16;
                    G02 = Math.max(G02, E0(oVar, new androidx.media3.common.b(a10)));
                    AbstractC0209b.g("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i15 + Param.f34045X + i16);
                }
            } else {
                c5382h = c5382h2;
                i10 = i14;
            }
            jVar = new D2.j(i15, i16, G02);
        }
        this.f46733F1 = jVar;
        int i28 = this.f46752f2 ? this.f46753g2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(Param.WIDTH, i13);
        mediaFormat.setInteger(Param.HEIGHT, i10);
        AbstractC2093y.H(mediaFormat, bVar.f21811q);
        AbstractC2093y.C(mediaFormat, f10);
        AbstractC2093y.D(mediaFormat, "rotation-degrees", bVar.f21819z);
        AbstractC2093y.B(mediaFormat, c5382h);
        if ("video/dolby-vision".equals(bVar.n) && (c4 = AbstractC0211d.c(bVar)) != null) {
            AbstractC2093y.D(mediaFormat, "profile", ((Integer) c4.first).intValue());
        }
        mediaFormat.setInteger("max-width", jVar.f3176a);
        mediaFormat.setInteger("max-height", jVar.f3177b);
        AbstractC2093y.D(mediaFormat, "max-input-size", jVar.f3178c);
        mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (f6 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f6);
        }
        if (this.f46764z1) {
            z5 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z5 = true;
        }
        if (i28 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z5);
            mediaFormat.setInteger("audio-session-id", i28);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f46751e2));
        }
        G(mediaFormat);
        Surface H02 = H0(oVar);
        if (this.f46735I1 != null && !P.N(this.f46760v1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return A8.a.y(oVar, mediaFormat, bVar, H02, mediaCrypto);
    }

    public final void T0(long j10) {
        C0486d c0486d = this.f15620k1;
        c0486d.f7183k += j10;
        c0486d.f7184l++;
        this.f46748Z1 += j10;
        this.a2++;
    }

    @Override // T2.s
    public final void U(H2.f fVar) {
        if (this.f46734H1) {
            ByteBuffer byteBuffer = fVar.f6107g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b7 = byteBuffer.get();
                short s6 = byteBuffer.getShort();
                short s10 = byteBuffer.getShort();
                byte b8 = byteBuffer.get();
                byte b10 = byteBuffer.get();
                byteBuffer.position(0);
                if (b7 == -75 && s6 == 60 && s10 == 1 && b8 == 4) {
                    if (b10 == 0 || b10 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        T2.l lVar = this.f15587N;
                        lVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        lVar.b(bundle);
                    }
                }
            }
        }
    }

    @Override // T2.s
    public final boolean Z(androidx.media3.common.b bVar) {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H == null || interfaceC3664H.isInitialized()) {
            return true;
        }
        try {
            return this.f46735I1.i(bVar);
        } catch (C3663G e10) {
            throw g(e10, bVar, false, 7000);
        }
    }

    @Override // T2.s
    public final void a0(Exception exc) {
        AbstractC0209b.d("MediaCodecVideoRenderer", "Video codec error", exc);
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC3658B(2, c0557w, exc));
        }
    }

    @Override // T2.s, I2.AbstractC0483a, I2.o0
    public final void b(int i10, Object obj) {
        if (i10 == 1) {
            N0(obj);
            return;
        }
        if (i10 == 7) {
            obj.getClass();
            t tVar = (t) obj;
            this.f46755i2 = tVar;
            InterfaceC3664H interfaceC3664H = this.f46735I1;
            if (interfaceC3664H != null) {
                interfaceC3664H.a(tVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.f46753g2 != intValue) {
                this.f46753g2 = intValue;
                if (this.f46752f2) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.f46741Q1 = intValue2;
            T2.l lVar = this.f15587N;
            if (lVar != null) {
                lVar.f(intValue2);
                return;
            }
            return;
        }
        if (i10 == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.f46742R1 = intValue3;
            InterfaceC3664H interfaceC3664H2 = this.f46735I1;
            if (interfaceC3664H2 != null) {
                interfaceC3664H2.o(intValue3);
                return;
            }
            z zVar = this.f46728A1.f46803b;
            if (zVar.f46832j == intValue3) {
                return;
            }
            zVar.f46832j = intValue3;
            zVar.d(true);
            return;
        }
        if (i10 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(b0.f58871a)) {
                InterfaceC3664H interfaceC3664H3 = this.f46735I1;
                if (interfaceC3664H3 == null || !interfaceC3664H3.isInitialized()) {
                    return;
                }
                this.f46735I1.h();
                return;
            }
            this.f46737L1 = list;
            InterfaceC3664H interfaceC3664H4 = this.f46735I1;
            if (interfaceC3664H4 != null) {
                interfaceC3664H4.e(list);
                return;
            }
            return;
        }
        if (i10 == 14) {
            obj.getClass();
            C2.A a2 = (C2.A) obj;
            if (a2.f2234a == 0 || a2.f2235b == 0) {
                return;
            }
            this.f46739O1 = a2;
            InterfaceC3664H interfaceC3664H5 = this.f46735I1;
            if (interfaceC3664H5 != null) {
                Surface surface = this.M1;
                surface.getClass();
                interfaceC3664H5.p(surface, a2);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                obj.getClass();
                this.f46751e2 = ((Integer) obj).intValue();
                T2.l lVar2 = this.f15587N;
                if (lVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f46751e2));
                    lVar2.b(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.M1;
                N0(null);
                obj.getClass();
                ((C3675k) obj).b(1, surface2);
                break;
            case 18:
                boolean z5 = this.f46746W1 != null;
                u0 u0Var = (u0) obj;
                this.f46746W1 = u0Var;
                if (z5 != (u0Var != null)) {
                    A0(this.f15588O);
                    break;
                }
                break;
            default:
                super.b(i10, obj);
                break;
        }
    }

    @Override // T2.s
    public final void b0(String str, long j10, long j11) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            str2 = str;
            handler.post(new RunnableC0555u(1, j10, j11, c0557w, str2));
        } else {
            str2 = str;
        }
        this.G1 = D0(str2);
        T2.o oVar = this.f15601V;
        oVar.getClass();
        boolean z5 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(oVar.f15549b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = oVar.f15551d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i10].profile == 16384) {
                    z5 = true;
                    break;
                }
                i10++;
            }
        }
        this.f46734H1 = z5;
        L0();
    }

    @Override // T2.s
    public final void c0(C0485c c0485c) {
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC3658B(0, c0557w, c0485c));
        }
    }

    @Override // T2.s
    public final void d0(String str) {
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC3658B(3, c0557w, str));
        }
    }

    @Override // T2.s
    public final C0487e e0(io.sentry.internal.debugmeta.b bVar) {
        C0487e e02 = super.e0(bVar);
        androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
        bVar2.getClass();
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new Ch.b(c0557w, bVar2, e02, 21));
        }
        v vVar = this.f46731D1;
        if (vVar != null) {
            vVar.c();
        }
        return e02;
    }

    @Override // T2.s
    public final void f0(androidx.media3.common.b bVar, MediaFormat mediaFormat) {
        int integer;
        int i10;
        T2.l lVar = this.f15587N;
        if (lVar != null) {
            lVar.f(this.f46741Q1);
        }
        if (this.f46752f2) {
            i10 = bVar.u;
            integer = bVar.f21815v;
        } else {
            mediaFormat.getClass();
            boolean z5 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z5 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(Param.WIDTH);
            integer = z5 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(Param.HEIGHT);
            i10 = integer2;
        }
        float f6 = bVar.f21781A;
        int i11 = bVar.f21819z;
        if (i11 == 90 || i11 == 270) {
            f6 = 1.0f / f6;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.c2 = new c0(f6, i10, integer);
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H == null || !this.f46758l2) {
            this.f46728A1.f(bVar.f21818y);
        } else {
            C5387m a2 = bVar.a();
            a2.f58932t = i10;
            a2.u = integer;
            a2.f58937z = f6;
            androidx.media3.common.b bVar2 = new androidx.media3.common.b(a2);
            int i13 = this.f46736K1;
            List list = this.f46737L1;
            if (list == null) {
                hd.F f10 = J.f46228b;
                list = l0.f46302e;
            }
            interfaceC3664H.d(bVar2, this.f15621l1.f15569b, i13, list);
            this.f46736K1 = 2;
        }
        this.f46758l2 = false;
    }

    @Override // I2.AbstractC0483a
    public final void h() {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H == null) {
            u uVar = this.f46728A1;
            if (uVar.f46806e == 0) {
                uVar.f46806e = 1;
                return;
            }
            return;
        }
        int i10 = this.f46736K1;
        if (i10 == 0 || i10 == 1) {
            this.f46736K1 = 0;
        } else {
            interfaceC3664H.k();
        }
    }

    @Override // T2.s
    public final void h0(long j10) {
        super.h0(j10);
        if (this.f46752f2) {
            return;
        }
        this.V1--;
    }

    @Override // T2.s
    public final void i0() {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            interfaceC3664H.c();
            if (this.f46756j2 == -9223372036854775807L) {
                this.f46756j2 = this.f15621l1.f15569b;
            }
            this.f46735I1.b(-this.f46756j2);
        } else {
            this.f46728A1.e(2);
        }
        this.f46758l2 = true;
        L0();
    }

    @Override // T2.s
    public final void j0(H2.f fVar) {
        this.f46759m2 = 0;
        int O6 = O(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (O6 & 32) == 0) && !this.f46752f2) {
            this.V1++;
        }
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "MediaCodecVideoRenderer";
    }

    @Override // T2.s
    public final boolean l0(long j10, long j11, T2.l lVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z5, boolean z6, androidx.media3.common.b bVar) {
        int i13;
        lVar.getClass();
        long j13 = j12 - this.f15621l1.f15570c;
        int i14 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f46732E1;
            Long l10 = (Long) priorityQueue.peek();
            if (l10 == null || l10.longValue() >= j12) {
                break;
            }
            i14++;
            priorityQueue.poll();
        }
        R0(i14, 0);
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            if (!z5 || z6) {
                return interfaceC3664H.g(j12, new C3672h(this, lVar, i10, j13));
            }
            Q0(lVar, i10);
            return true;
        }
        int a2 = this.f46728A1.a(j12, j10, j11, this.f15621l1.f15569b, z5, z6, this.f46729B1);
        Hh.G g8 = this.f46729B1;
        v vVar = this.f46731D1;
        if (vVar != null && a2 != 5 && a2 != 4) {
            vVar.a(j12, g8.f6528a);
        }
        if (a2 == 0) {
            this.f7141g.getClass();
            long nanoTime = System.nanoTime();
            t tVar = this.f46755i2;
            if (tVar != null) {
                tVar.d(j13, nanoTime, bVar, this.f15590P);
            }
            M0(lVar, i10, nanoTime);
            T0(g8.f6528a);
            return true;
        }
        if (a2 == 1) {
            long j14 = g8.f6529b;
            long j15 = g8.f6528a;
            if (j14 == this.f46749b2) {
                Q0(lVar, i10);
            } else {
                t tVar2 = this.f46755i2;
                if (tVar2 != null) {
                    i13 = i10;
                    tVar2.d(j13, j14, bVar, this.f15590P);
                } else {
                    i13 = i10;
                }
                M0(lVar, i13, j14);
            }
            T0(j15);
            this.f46749b2 = j14;
            return true;
        }
        if (a2 == 2) {
            Trace.beginSection("dropVideoBuffer");
            lVar.k(i10);
            Trace.endSection();
            R0(0, 1);
            T0(g8.f6528a);
            return true;
        }
        if (a2 == 3) {
            Q0(lVar, i10);
            T0(g8.f6528a);
            return true;
        }
        if (a2 == 4 || a2 == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(a2));
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        if (!this.f15616g1) {
            return false;
        }
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        return interfaceC3664H == null || interfaceC3664H.j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() < r7.f15591P0) goto L18;
     */
    @Override // I2.AbstractC0483a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o() {
        /*
            r7 = this;
            androidx.media3.common.b r0 = r7.f15578E
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3e
            boolean r0 = r7.l()
            if (r0 == 0) goto Lf
            boolean r0 = r7.n
            goto L18
        Lf:
            c3.e0 r0 = r7.f7143i
            r0.getClass()
            boolean r0 = r0.isReady()
        L18:
            if (r0 != 0) goto L3d
            int r0 = r7.f15595R0
            if (r0 < 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 != 0) goto L3d
            long r3 = r7.f15591P0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L3e
            C2.I r0 = r7.f7141g
            r0.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r7.f15591P0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L3e
        L3d:
            r1 = r2
        L3e:
            i3.H r0 = r7.f46735I1
            if (r0 == 0) goto L47
            boolean r0 = r0.f(r1)
            return r0
        L47:
            if (r1 == 0) goto L52
            T2.l r0 = r7.f15587N
            if (r0 == 0) goto L51
            boolean r0 = r7.f46752f2
            if (r0 == 0) goto L52
        L51:
            return r2
        L52:
            i3.u r0 = r7.f46728A1
            boolean r0 = r0.b(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.C3675k.o():boolean");
    }

    @Override // T2.s
    public final void o0() {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            interfaceC3664H.c();
        }
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void p() {
        C0557w c0557w = this.f46762x1;
        this.f46750d2 = null;
        this.f46757k2 = -9223372036854775807L;
        L0();
        this.f46740P1 = false;
        this.f46754h2 = null;
        this.Y1 = true;
        try {
            super.p();
            C0486d c0486d = this.f15620k1;
            c0557w.getClass();
            synchronized (c0486d) {
            }
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new RunnableC3660D(c0557w, c0486d, 1));
            }
            c0557w.b(c0.f58876d);
        } catch (Throwable th2) {
            C0486d c0486d2 = this.f15620k1;
            c0557w.getClass();
            synchronized (c0486d2) {
                Handler handler2 = c0557w.f9055a;
                if (handler2 != null) {
                    handler2.post(new RunnableC3660D(c0557w, c0486d2, 1));
                }
                c0557w.b(c0.f58876d);
                throw th2;
            }
        }
    }

    @Override // I2.AbstractC0483a
    public final void q(boolean z5, boolean z6) {
        this.f15620k1 = new C0486d();
        s0 s0Var = this.f7138d;
        s0Var.getClass();
        boolean z10 = s0Var.f7351b;
        P4.y.x((z10 && this.f46753g2 == 0) ? false : true);
        if (this.f46752f2 != z10) {
            this.f46752f2 = z10;
            n0();
        }
        C0486d c0486d = this.f15620k1;
        C0557w c0557w = this.f46762x1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC3660D(c0557w, c0486d, 0));
        }
        boolean z11 = this.J1;
        u uVar = this.f46728A1;
        if (!z11) {
            if (this.f46737L1 != null && this.f46735I1 == null) {
                m mVar = new m(this.f46760v1, uVar);
                mVar.d();
                long j10 = this.f46730C1;
                mVar.b(j10 != -9223372036854775807L ? -j10 : -9223372036854775807L);
                I i10 = this.f7141g;
                i10.getClass();
                mVar.c(i10);
                s a2 = mVar.a();
                a2.b();
                this.f46735I1 = a2.a();
            }
            this.J1 = true;
        }
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H == null) {
            I i11 = this.f7141g;
            i11.getClass();
            uVar.f46813l = i11;
            uVar.e(!z6 ? 1 : 0);
            return;
        }
        interfaceC3664H.v(new C3671g(this));
        t tVar = this.f46755i2;
        if (tVar != null) {
            this.f46735I1.a(tVar);
        }
        if (this.M1 != null && !this.f46739O1.equals(C2.A.f2233c)) {
            this.f46735I1.p(this.M1, this.f46739O1);
        }
        this.f46735I1.o(this.f46742R1);
        this.f46735I1.q(this.f15585L);
        List list = this.f46737L1;
        if (list != null) {
            this.f46735I1.e(list);
        }
        this.f46736K1 = !z6 ? 1 : 0;
        this.f15624o1 = true;
    }

    @Override // T2.s
    public final void q0() {
        super.q0();
        this.f46732E1.clear();
        this.V1 = 0;
        this.f46759m2 = 0;
        this.Y1 = false;
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null && !z5) {
            interfaceC3664H.s(true);
        }
        if (z6) {
            this.f46747X1 = j10;
        }
        super.r(j10, z5, z6);
        InterfaceC3664H interfaceC3664H2 = this.f46735I1;
        u uVar = this.f46728A1;
        if (interfaceC3664H2 == null) {
            uVar.f46803b.b();
            uVar.f46809h = -9223372036854775807L;
            uVar.f46807f = -9223372036854775807L;
            uVar.f46806e = Math.min(uVar.f46806e, 1);
            uVar.f46810i = -9223372036854775807L;
        }
        v vVar = this.f46731D1;
        if (vVar != null) {
            vVar.c();
        }
        if (z5) {
            InterfaceC3664H interfaceC3664H3 = this.f46735I1;
            if (interfaceC3664H3 != null) {
                interfaceC3664H3.u(false);
            } else {
                uVar.c(false);
            }
        }
        L0();
        this.f46745U1 = 0;
    }

    @Override // I2.AbstractC0483a
    public final void s() {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H == null || !this.f46761w1) {
            return;
        }
        interfaceC3664H.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I2.AbstractC0483a
    public final void t() {
        try {
            try {
                this.f15600U0 = false;
                p0();
                n0();
            } finally {
                N.z(this.f15581H, null);
                this.f15581H = null;
            }
        } finally {
            this.J1 = false;
            this.f46756j2 = -9223372036854775807L;
            PlaceholderSurface placeholderSurface = this.f46738N1;
            if (placeholderSurface != null) {
                placeholderSurface.release();
                this.f46738N1 = null;
            }
        }
    }

    @Override // I2.AbstractC0483a
    public final void u() {
        this.f46744T1 = 0;
        this.f7141g.getClass();
        this.f46743S1 = SystemClock.elapsedRealtime();
        this.f46748Z1 = 0L;
        this.a2 = 0;
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            interfaceC3664H.n();
        } else {
            this.f46728A1.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // T2.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u0(H2.f r8) {
        /*
            r7 = this;
            boolean r0 = r7.J0(r8)
            r1 = 0
            if (r0 == 0) goto L8
            goto L3b
        L8:
            long r2 = r8.f6106f
            long r4 = r7.f7146l
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r4 = 1
            if (r0 >= 0) goto L13
            r0 = r4
            goto L14
        L13:
            r0 = r1
        L14:
            i3.v r5 = r7.f46731D1
            if (r5 == 0) goto L2d
            long r2 = r5.b(r2)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 == 0) goto L2d
            long r5 = r7.f46730C1
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L2d
            r2 = r4
            goto L2e
        L2d:
            r2 = r1
        L2e:
            if (r0 != 0) goto L33
            if (r2 != 0) goto L33
            goto L3b
        L33:
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            boolean r2 = r8.b(r2)
            if (r2 == 0) goto L3c
        L3b:
            return r1
        L3c:
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            boolean r2 = r8.b(r2)
            if (r2 == 0) goto L48
            r8.k()
            r1 = r4
        L48:
            if (r1 == 0) goto L64
            if (r0 == 0) goto L54
            I2.d r8 = r7.f15620k1
            int r0 = r8.f7176d
            int r0 = r0 + r4
            r8.f7176d = r0
            return r1
        L54:
            long r2 = r8.f6106f
            java.lang.Long r8 = java.lang.Long.valueOf(r2)
            java.util.PriorityQueue r0 = r7.f46732E1
            r0.add(r8)
            int r8 = r7.f46759m2
            int r8 = r8 + r4
            r7.f46759m2 = r8
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.C3675k.u0(H2.f):boolean");
    }

    @Override // I2.AbstractC0483a
    public final void v() {
        K0();
        int i10 = this.a2;
        if (i10 != 0) {
            long j10 = this.f46748Z1;
            C0557w c0557w = this.f46762x1;
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new RunnableC3659C(c0557w, j10, i10, 1));
            }
            this.f46748Z1 = 0L;
            this.a2 = 0;
        }
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            interfaceC3664H.m();
        } else {
            u uVar = this.f46728A1;
            uVar.f46805d = false;
            uVar.f46810i = -9223372036854775807L;
            z zVar = uVar.f46803b;
            zVar.f46826d = false;
            w wVar = zVar.f46825c;
            if (wVar != null) {
                wVar.c();
            }
            zVar.a();
        }
        v vVar = this.f46731D1;
        if (vVar != null) {
            vVar.c();
        }
    }

    @Override // T2.s
    public final boolean v0() {
        boolean z5;
        androidx.media3.common.b bVar = this.f15588O;
        long j10 = this.f46757k2;
        if (j10 != -9223372036854775807L) {
            if (this.f15625q1 + 1 + j10 <= Long.MAX_VALUE - (this.f15621l1.f15570c + j10)) {
                z5 = false;
                return this.f46746W1 == null || this.Y1 || this.f46752f2 || (bVar != null && bVar.f21810p > 0) || z5 || this.f15621l1.f15572e != -9223372036854775807L;
            }
        }
        z5 = true;
        if (this.f46746W1 == null) {
        }
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void w(androidx.media3.common.b[] bVarArr, long j10, long j11, C1550C c1550c) {
        super.w(bVarArr, j10, j11, c1550c);
        S0(c1550c);
        v vVar = this.f46731D1;
        if (vVar != null) {
            vVar.c();
        }
    }

    @Override // T2.s
    public final boolean w0(T2.o oVar) {
        return I0(oVar);
    }

    @Override // I2.AbstractC0483a
    public final void x() {
        C1550C c1550c = this.f7149q;
        if (c1550c != null) {
            S0(c1550c);
        }
    }

    @Override // T2.s
    public final boolean x0() {
        T2.o oVar = this.f15601V;
        if (this.f46735I1 != null && oVar != null) {
            String str = oVar.f15548a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.x0();
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void z(long j10, long j11) {
        InterfaceC3664H interfaceC3664H = this.f46735I1;
        if (interfaceC3664H != null) {
            try {
                interfaceC3664H.t(j10, j11);
            } catch (C3663G e10) {
                throw g(e10, e10.f46686a, false, 7001);
            }
        }
        super.z(j10, j11);
    }

    @Override // T2.s
    public final int z0(T2.i iVar, androidx.media3.common.b bVar) {
        boolean z5;
        int i10 = 0;
        if (!z2.E.o(bVar.n)) {
            return AbstractC0483a.f(0, 0, 0, 0);
        }
        boolean z6 = bVar.f21812r != null;
        Context context = this.f46760v1;
        List F02 = F0(context, iVar, bVar, z6, false);
        if (z6 && F02.isEmpty()) {
            F02 = F0(context, iVar, bVar, false, false);
        }
        if (F02.isEmpty()) {
            return AbstractC0483a.f(1, 0, 0, 0);
        }
        int i11 = bVar.f21795O;
        if (i11 != 0 && i11 != 2) {
            return AbstractC0483a.f(2, 0, 0, 0);
        }
        T2.o oVar = (T2.o) F02.get(0);
        boolean e10 = oVar.e(context, bVar);
        if (!e10) {
            for (int i12 = 1; i12 < F02.size(); i12++) {
                T2.o oVar2 = (T2.o) F02.get(i12);
                if (oVar2.e(context, bVar)) {
                    z5 = false;
                    e10 = true;
                    oVar = oVar2;
                    break;
                }
            }
        }
        z5 = true;
        int i13 = e10 ? 4 : 3;
        int i14 = oVar.f(bVar) ? 16 : 8;
        int i15 = oVar.f15554g ? 64 : 0;
        int i16 = z5 ? 128 : 0;
        if ("video/dolby-vision".equals(bVar.n) && !AbstractC2093y.s(context)) {
            i16 = 256;
        }
        if (e10) {
            List F03 = F0(context, iVar, bVar, z6, true);
            if (!F03.isEmpty()) {
                HashMap hashMap = T2.x.f15641a;
                ArrayList arrayList = new ArrayList(F03);
                Collections.sort(arrayList, new T2.t(i10, new Ag.b(5, context, bVar)));
                T2.o oVar3 = (T2.o) arrayList.get(0);
                if (oVar3.e(context, bVar) && oVar3.f(bVar)) {
                    i10 = 32;
                }
            }
        }
        return i13 | i14 | i10 | i15 | i16;
    }
}
