package I;

import A.AbstractC0032a;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4828i;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class G {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(t0.InterfaceC4837r r18, I.InterfaceC0464g r19, I.InterfaceC0466i r20, t0.C4828i r21, int r22, int r23, final p0.C4557b r24, h0.InterfaceC3500o r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I.G.a(t0.r, I.g, I.i, t0.i, int, int, p0.b, h0.o, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public static final void b(InterfaceC4837r interfaceC4837r, InterfaceC0464g interfaceC0464g, M m, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        M m6;
        ?? r7;
        Object obj;
        C4828i c4828i = C4822c.f54980j;
        C0462e c0462e = AbstractC0467j.f6827c;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1956591841);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(interfaceC0464g) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(c0462e) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(c4828i) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.d(Integer.MAX_VALUE) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.d(Integer.MAX_VALUE) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            m6 = m;
            i11 |= c3507s.f(m6) ? 1048576 : 524288;
        } else {
            m6 = m;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c3507s.h(c4557b) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (i12 & 4793491) != 4793490)) {
            int i13 = i12 & 3670016;
            boolean z5 = i13 == 1048576;
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (z5 || K5 == w6) {
                m6.getClass();
                H h6 = H.f6731a;
                K5 = new J();
                c3507s.g0(K5);
            }
            J j10 = (J) K5;
            int i14 = i12 >> 3;
            boolean f6 = ((((i14 & 896) ^ 384) > 256 && c3507s.f(c4828i)) || (i14 & 384) == 256) | ((((i14 & 14) ^ 6) > 4 && c3507s.f(interfaceC0464g)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && c3507s.f(c0462e)) || (i14 & 48) == 32) | ((((i14 & 7168) ^ 3072) > 2048 && c3507s.d(Integer.MAX_VALUE)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && c3507s.d(Integer.MAX_VALUE)) || (i14 & 24576) == 16384) | c3507s.f(j10);
            Object K9 = c3507s.K();
            if (f6 || K9 == w6) {
                L l10 = new L(interfaceC0464g, c0462e, interfaceC0464g.a(), new C0479w(), 0, j10);
                c3507s.g0(l10);
                K9 = l10;
            }
            L l11 = (L) K9;
            boolean z6 = (i13 == 1048576) | ((i12 & 29360128) == 8388608) | ((i12 & 458752) == 131072);
            Object K10 = c3507s.K();
            if (z6 || K10 == w6) {
                ArrayList arrayList = new ArrayList();
                r7 = 1;
                arrayList.add(new C4557b(true, -1192950673, new F(0, c4557b)));
                m.getClass();
                H h10 = H.f6731a;
                c3507s.g0(arrayList);
                obj = arrayList;
            } else {
                r7 = 1;
                obj = K10;
            }
            C4557b c4557b2 = new C4557b(r7, 1271844412, new Ba.j(r7, (List) obj));
            boolean f10 = c3507s.f(l11);
            Object K11 = c3507s.K();
            if (f10 || K11 == w6) {
                K11 = new Q0.T(l11);
                c3507s.g0(K11);
            }
            Q0.M m8 = (Q0.M) K11;
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, m8, C0876k.f14849f);
            C3474b.q(c3507s, l12, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c4557b2.invoke(c3507s, 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(interfaceC4837r, interfaceC0464g, m, c4557b, i10);
        }
    }

    public static final void c(Q0.L l10, L l11, long j10, Function1 function1) {
        if (AbstractC0461d.f(AbstractC0461d.e(l10)) != BitmapDescriptorFactory.HUE_RED) {
            l11.getClass();
            l10.x(l10.E(Integer.MAX_VALUE));
            return;
        }
        AbstractC0461d.e(l10);
        Q0.b0 L10 = l10.L(j10);
        function1.invoke(L10);
        l11.getClass();
        L10.X();
        L10.W();
    }
}
