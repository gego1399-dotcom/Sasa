package e0;

import A0.C0076u;
import D.C0248v;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d0.C2820e;
import g0.AbstractC3331f;
import g0.AbstractC3335j;
import g0.AbstractC3338m;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.f1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3106f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2820e f43586a = new C2820e(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Removed duplicated region for block: B:118:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(kotlin.jvm.functions.Function0 r26, t0.InterfaceC4837r r27, boolean r28, A0.Q r29, e0.C3142v r30, e0.C3148y r31, I.b0 r32, p0.C4557b r33, h0.InterfaceC3500o r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC3106f1.a(kotlin.jvm.functions.Function0, t0.r, boolean, A0.Q, e0.v, e0.y, I.b0, p0.b, h0.o, int, int):void");
    }

    public static final void b(InterfaceC4837r interfaceC4837r, A0.Q q5, C3088B c3088b, C c2, C0248v c0248v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C c4;
        C c10;
        C3507s c3507s;
        int i13;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1179621553);
        if ((i10 & 6) == 0) {
            i12 = (c3507s2.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.f(q5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.f(c3088b) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                c4 = c2;
                if (c3507s2.f(c4)) {
                    i13 = 2048;
                    i12 |= i13;
                }
            } else {
                c4 = c2;
            }
            i13 = 1024;
            i12 |= i13;
        } else {
            c4 = c2;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s2.f(c0248v) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i12 |= c3507s2.h(c4557b) ? 131072 : 65536;
        }
        if ((74899 & i12) == 74898 && c3507s2.z()) {
            c3507s2.Q();
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                if ((i11 & 8) != 0) {
                    c10 = new C(AbstractC3331f.f44914a, AbstractC3331f.f44921h, AbstractC3331f.f44919f, AbstractC3331f.f44920g, AbstractC3331f.f44918e, AbstractC3331f.f44916c);
                    i12 &= -7169;
                } else {
                    c10 = c4;
                }
                c4 = c10;
            } else {
                c3507s2.Q();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
            }
            c3507s2.q();
            long j10 = c3088b.f43126a;
            long j11 = c3088b.f43127b;
            float f6 = c4.f43145a;
            c3507s2.W(-1763481333);
            c3507s2.W(-734838460);
            Object K5 = c3507s2.K();
            if (K5 == C3498n.f45850a) {
                K5 = androidx.compose.runtime.d.j(new q1.i(f6));
                c3507s2.g0(K5);
            }
            c3507s2.p(false);
            c3507s2.p(false);
            c3507s = c3507s2;
            x1.a(interfaceC4837r, q5, j10, j11, BitmapDescriptorFactory.HUE_RED, ((q1.i) ((InterfaceC3475b0) K5).getValue()).f54249a, c0248v, p0.h.d(664103990, new C3129o(c4557b, 1), c3507s2), c3507s, (i12 & 14) | 12582912 | (i12 & 112) | ((i12 << 6) & 3670016), 16);
        }
        C c11 = c4;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D(interfaceC4837r, q5, c3088b, c11, c0248v, c4557b, i10, i11);
        }
    }

    public static final void c(InterfaceC4837r interfaceC4837r, float f6, long j10, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        InterfaceC4837r interfaceC4837r3;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(75144485);
        int i11 = i10 | 6 | (c3507s.e(j10) ? 256 : 128);
        if ((i11 & 147) == 146 && c3507s.z()) {
            c3507s.Q();
            interfaceC4837r3 = interfaceC4837r;
        } else {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                interfaceC4837r2 = C4834o.f54997a;
            } else {
                c3507s.Q();
                interfaceC4837r2 = interfaceC4837r;
            }
            c3507s.q();
            InterfaceC4837r b7 = androidx.compose.foundation.layout.c.b(interfaceC4837r2.d(androidx.compose.foundation.layout.c.f20740a), f6);
            boolean z5 = (((i11 & 896) ^ 384) > 256 && c3507s.e(j10)) || (i11 & 384) == 256;
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new X(f6, j10);
                c3507s.g0(K5);
            }
            za.i.a(b7, (Function1) K5, c3507s, 0);
            interfaceC4837r3 = interfaceC4837r2;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Y(interfaceC4837r3, f6, j10, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(kotlin.jvm.functions.Function0 r27, t0.InterfaceC4837r r28, boolean r29, e0.C3096c0 r30, p0.C4557b r31, h0.InterfaceC3500o r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC3106f1.d(kotlin.jvm.functions.Function0, t0.r, boolean, e0.c0, p0.b, h0.o, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0140, code lost:
    
        if (r1 == r0) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(kotlin.jvm.functions.Function0 r22, e0.J0 r23, B.C0128c r24, p0.C4557b r25, h0.InterfaceC3500o r26, int r27) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC3106f1.e(kotlin.jvm.functions.Function0, e0.J0, B.c, p0.b, h0.o, int):void");
    }

    public static final void f(A0.Q q5, C3088B c3088b, C c2, C0248v c0248v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C c4;
        C c10;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(740336179);
        int i12 = i10 | (c3507s.f(q5) ? 32 : 16) | (c3507s.f(c3088b) ? 256 : 128) | 1024 | (c3507s.f(c0248v) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if ((74899 & i12) == 74898 && c3507s.z()) {
            c3507s.Q();
            c10 = c2;
        } else {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                float f6 = AbstractC3335j.f44935a;
                i11 = i12 & (-7169);
                c4 = new C(f6, f6, f6, f6, AbstractC3335j.f44937c, AbstractC3335j.f44936b);
            } else {
                c3507s.Q();
                i11 = i12 & (-7169);
                c4 = c2;
            }
            c3507s.q();
            b(C4834o.f54997a, q5, c3088b, c4, c0248v, c4557b, c3507s, i11 & 524286, 0);
            c10 = c4;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new W3.k(q5, c3088b, c10, c0248v, c4557b, i10);
        }
    }

    public static C3088B g(long j10, InterfaceC3500o interfaceC3500o, int i10) {
        long j11;
        long b7 = P.b(j10, interfaceC3500o);
        long j12 = C0076u.f326h;
        long b8 = C0076u.b(0.38f, b7);
        N n = (N) ((C3507s) interfaceC3500o).j(P.f43390a);
        C3088B c3088b = n.f43334L;
        if (c3088b == null) {
            float f6 = AbstractC3331f.f44914a;
            j11 = b7;
            C3088B c3088b2 = new C3088B(P.c(n, 39), P.a(n, P.c(n, 39)), A0.M.k(C0076u.b(AbstractC3331f.f44917d, P.c(n, AbstractC3331f.f44915b)), P.c(n, 39)), C0076u.b(0.38f, P.a(n, P.c(n, 39))));
            n.f43334L = c3088b2;
            c3088b = c3088b2;
        } else {
            j11 = b7;
        }
        long j13 = j10 != 16 ? j10 : c3088b.f43126a;
        long j14 = j11 != 16 ? j11 : c3088b.f43127b;
        if (j12 == 16) {
            j12 = c3088b.f43128c;
        }
        long j15 = j12;
        if (b8 == 16) {
            b8 = c3088b.f43129d;
        }
        return new C3088B(j13, j14, j15, b8);
    }

    public static C3094b1 h(long j10, long j11, InterfaceC3500o interfaceC3500o) {
        long j12 = C0076u.f326h;
        N n = (N) ((C3507s) interfaceC3500o).j(P.f43390a);
        C3094b1 c3094b1 = n.f43339Q;
        if (c3094b1 == null) {
            float f6 = AbstractC3338m.f44969a;
            C3094b1 c3094b12 = new C3094b1(P.c(n, 26), P.c(n, 19), C0076u.b(0.38f, P.c(n, 18)), C0076u.b(0.38f, P.c(n, 18)));
            n.f43339Q = c3094b12;
            c3094b1 = c3094b12;
        }
        long j13 = j10 != 16 ? j10 : c3094b1.f43533a;
        long j14 = j11 != 16 ? j11 : c3094b1.f43534b;
        long j15 = j12 != 16 ? j12 : c3094b1.f43535c;
        if (j12 == 16) {
            j12 = c3094b1.f43536d;
        }
        return new C3094b1(j13, j14, j15, j12);
    }
}
