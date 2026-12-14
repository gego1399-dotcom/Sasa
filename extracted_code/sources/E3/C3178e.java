package e3;

import E6.v;
import G0.C0398g;
import H2.f;
import H3.j;
import I2.AbstractC0483a;
import I2.C;
import P4.y;
import Rd.A0;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c3.C1550C;
import c3.e0;
import hd.l0;
import io.sentry.util.g;
import java.io.IOException;
import java.util.Objects;
import z2.E;

/* renamed from: e3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3178e extends AbstractC0483a implements Handler.Callback {

    /* renamed from: A, reason: collision with root package name */
    public H3.d f43918A;

    /* renamed from: B, reason: collision with root package name */
    public H3.d f43919B;

    /* renamed from: C, reason: collision with root package name */
    public int f43920C;

    /* renamed from: D, reason: collision with root package name */
    public final Handler f43921D;

    /* renamed from: E, reason: collision with root package name */
    public final C f43922E;

    /* renamed from: F, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f43923F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f43924G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f43925H;

    /* renamed from: I, reason: collision with root package name */
    public androidx.media3.common.b f43926I;

    /* renamed from: J, reason: collision with root package name */
    public long f43927J;

    /* renamed from: K, reason: collision with root package name */
    public long f43928K;

    /* renamed from: s, reason: collision with root package name */
    public final v f43929s;

    /* renamed from: t, reason: collision with root package name */
    public final f f43930t;
    public InterfaceC3174a u;

    /* renamed from: v, reason: collision with root package name */
    public final InterfaceC3177d f43931v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f43932w;

    /* renamed from: x, reason: collision with root package name */
    public int f43933x;

    /* renamed from: y, reason: collision with root package name */
    public H3.f f43934y;

    /* renamed from: z, reason: collision with root package name */
    public j f43935z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3178e(C c2, Looper looper) {
        super(3);
        Zg.a aVar = InterfaceC3177d.f43917w0;
        this.f43922E = c2;
        this.f43921D = looper == null ? null : new Handler(looper, this);
        this.f43931v = aVar;
        this.f43929s = new v(14);
        this.f43930t = new f(1);
        this.f43923F = new io.sentry.internal.debugmeta.b(10);
        this.f43928K = -9223372036854775807L;
        this.f43927J = -9223372036854775807L;
    }

    @Override // I2.AbstractC0483a
    public final int D(androidx.media3.common.b bVar) {
        boolean equals = Objects.equals(bVar.n, "application/x-media3-cues");
        String str = bVar.n;
        if (!equals) {
            Zg.a aVar = (Zg.a) this.f43931v;
            aVar.getClass();
            if (!((g) aVar.f19319b).j(bVar) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return E.n(str) ? AbstractC0483a.f(1, 0, 0, 0) : AbstractC0483a.f(0, 0, 0, 0);
            }
        }
        return AbstractC0483a.f(bVar.f21795O == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void G() {
        boolean z5 = Objects.equals(this.f43926I.n, "application/cea-608") || Objects.equals(this.f43926I.n, "application/x-mp4-cea-608") || Objects.equals(this.f43926I.n, "application/cea-708");
        String str = this.f43926I.n;
        if (!z5) {
            throw new IllegalStateException(A0.C("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
        }
    }

    public final long H() {
        if (this.f43920C == -1) {
            return Long.MAX_VALUE;
        }
        this.f43918A.getClass();
        if (this.f43920C >= this.f43918A.n()) {
            return Long.MAX_VALUE;
        }
        return this.f43918A.i(this.f43920C);
    }

    public final long I(long j10) {
        y.x(j10 != -9223372036854775807L);
        return j10 - this.f7145k;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            r7 = this;
            r0 = 1
            r7.f43932w = r0
            androidx.media3.common.b r1 = r7.f43926I
            r1.getClass()
            e3.d r2 = r7.f43931v
            Zg.a r2 = (Zg.a) r2
            java.lang.Object r2 = r2.f19319b
            io.sentry.util.g r2 = (io.sentry.util.g) r2
            java.lang.String r3 = r1.n
            int r4 = r1.f21791K
            if (r3 == 0) goto L50
            int r5 = r3.hashCode()
            r6 = -1
            switch(r5) {
                case 930165504: goto L34;
                case 1566015601: goto L2b;
                case 1566016562: goto L20;
                default: goto L1e;
            }
        L1e:
            r0 = r6
            goto L3e
        L20:
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L29
            goto L1e
        L29:
            r0 = 2
            goto L3e
        L2b:
            java.lang.String r5 = "application/cea-608"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L3e
            goto L1e
        L34:
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3d
            goto L1e
        L3d:
            r0 = 0
        L3e:
            switch(r0) {
                case 0: goto L4a;
                case 1: goto L4a;
                case 2: goto L42;
                default: goto L41;
            }
        L41:
            goto L50
        L42:
            I3.h r0 = new I3.h
            java.util.List r1 = r1.f21811q
            r0.<init>(r4, r1)
            goto L6d
        L4a:
            I3.c r0 = new I3.c
            r0.<init>(r3, r4)
            goto L6d
        L50:
            boolean r0 = r2.j(r1)
            if (r0 == 0) goto L75
            H3.m r0 = r2.h(r1)
            e3.b r1 = new e3.b
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "Decoder"
            r2.concat(r3)
            r1.<init>(r0)
            r0 = r1
        L6d:
            r7.f43934y = r0
            long r1 = r7.f7146l
            r0.c(r1)
            return
        L75:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Attempted to create decoder for unsupported MIME type: "
            java.lang.String r1 = Rh.C.p(r1, r3)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.C3178e.J():void");
    }

    public final void K() {
        this.f43935z = null;
        this.f43920C = -1;
        H3.d dVar = this.f43918A;
        if (dVar != null) {
            dVar.l();
            this.f43918A = null;
        }
        H3.d dVar2 = this.f43919B;
        if (dVar2 != null) {
            dVar2.l();
            this.f43919B = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        B2.d dVar = (B2.d) message.obj;
        l0 l0Var = dVar.f1463a;
        C c2 = this.f43922E;
        c2.b(l0Var);
        c2.a(dVar);
        return true;
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "TextRenderer";
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        return this.f43925H;
    }

    @Override // I2.AbstractC0483a
    public final boolean o() {
        androidx.media3.common.b bVar = this.f43926I;
        if (bVar != null) {
            if (Objects.equals(bVar.n, "application/x-media3-cues")) {
                InterfaceC3174a interfaceC3174a = this.u;
                interfaceC3174a.getClass();
                if (interfaceC3174a.c(this.f43927J) == Long.MIN_VALUE) {
                    try {
                        e0 e0Var = this.f7143i;
                        e0Var.getClass();
                        e0Var.a();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f43925H) {
                    return false;
                }
                if (this.f43924G) {
                    H3.d dVar = this.f43918A;
                    long j10 = this.f43927J;
                    if (dVar == null || dVar.n() <= 0 || dVar.i(dVar.n() - 1) <= j10) {
                        H3.d dVar2 = this.f43919B;
                        long j11 = this.f43927J;
                        if ((dVar2 == null || dVar2.n() <= 0 || dVar2.i(dVar2.n() - 1) <= j11) && this.f43935z != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // I2.AbstractC0483a
    public final void p() {
        this.f43926I = null;
        this.f43928K = -9223372036854775807L;
        l0 l0Var = l0.f46302e;
        I(this.f43927J);
        B2.d dVar = new B2.d(l0Var);
        Handler handler = this.f43921D;
        if (handler != null) {
            handler.obtainMessage(1, dVar).sendToTarget();
        } else {
            l0 l0Var2 = dVar.f1463a;
            C c2 = this.f43922E;
            c2.b(l0Var2);
            c2.a(dVar);
        }
        this.f43927J = -9223372036854775807L;
        if (this.f43934y != null) {
            K();
            H3.f fVar = this.f43934y;
            fVar.getClass();
            fVar.release();
            this.f43934y = null;
            this.f43933x = 0;
        }
    }

    @Override // I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        this.f43927J = j10;
        InterfaceC3174a interfaceC3174a = this.u;
        if (interfaceC3174a != null) {
            interfaceC3174a.clear();
        }
        l0 l0Var = l0.f46302e;
        I(this.f43927J);
        B2.d dVar = new B2.d(l0Var);
        Handler handler = this.f43921D;
        if (handler != null) {
            handler.obtainMessage(1, dVar).sendToTarget();
        } else {
            l0 l0Var2 = dVar.f1463a;
            C c2 = this.f43922E;
            c2.b(l0Var2);
            c2.a(dVar);
        }
        this.f43924G = false;
        this.f43925H = false;
        this.f43928K = -9223372036854775807L;
        androidx.media3.common.b bVar = this.f43926I;
        if (bVar == null || Objects.equals(bVar.n, "application/x-media3-cues")) {
            return;
        }
        if (this.f43933x == 0) {
            K();
            H3.f fVar = this.f43934y;
            fVar.getClass();
            fVar.flush();
            fVar.c(this.f7146l);
            return;
        }
        K();
        H3.f fVar2 = this.f43934y;
        fVar2.getClass();
        fVar2.release();
        this.f43934y = null;
        this.f43933x = 0;
        J();
    }

    @Override // I2.AbstractC0483a
    public final void w(androidx.media3.common.b[] bVarArr, long j10, long j11, C1550C c1550c) {
        androidx.media3.common.b bVar = bVarArr[0];
        this.f43926I = bVar;
        if (Objects.equals(bVar.n, "application/x-media3-cues")) {
            this.u = this.f43926I.f21792L == 1 ? new C3176c() : new C0398g(7, (byte) 0);
            return;
        }
        G();
        if (this.f43934y != null) {
            this.f43933x = 1;
        } else {
            J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0230 A[EXC_TOP_SPLITTER, LOOP:1: B:94:0x0230->B:116:0x029e, LOOP_START, PHI: r7 r16
      0x0230: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:93:0x022c, B:116:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r16v2 io.sentry.internal.debugmeta.b) = (r16v1 io.sentry.internal.debugmeta.b), (r16v3 io.sentry.internal.debugmeta.b) binds: [B:93:0x022c, B:116:0x029e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // I2.AbstractC0483a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(long r20, long r22) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.C3178e.z(long, long):void");
    }
}
