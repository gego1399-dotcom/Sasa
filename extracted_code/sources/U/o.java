package U;

import A.s0;
import A0.C0070n;
import B.C0124a;
import I.AbstractC0471n;
import L.C0571n;
import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.C4834o;
import t0.InterfaceC4837r;
import u1.v;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final v f15949a = new v(14);

    public static final void a(S.g gVar, S.c cVar, InterfaceC3500o interfaceC3500o, int i10) {
        Context context;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1904307118);
        int i11 = (c3507s.f(gVar) ? 4 : 2) | i10 | (c3507s.h(cVar) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                c3507s.W(-1009462744);
                context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
                c3507s.p(false);
            } else {
                c3507s.W(-1009413640);
                c3507s.p(false);
                context = null;
            }
            boolean h6 = c3507s.h(cVar) | ((i11 & 14) == 4) | c3507s.h(context);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new C0124a(cVar, context, gVar, 12);
                c3507s.g0(K5);
            }
            E.g.b(null, null, (Function1) K5, c3507s, 0, 3);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(gVar, cVar, i10, 10);
        }
    }

    public static final void b(final int i10, final long j10, InterfaceC3500o interfaceC3500o, final int i11) {
        int i12;
        final int i13;
        final long j11;
        final int i14;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c3507s.e(j10) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
            boolean f6 = ((i12 & 14) == 4) | c3507s.f(context);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (f6 || K5 == w6) {
                K5 = Integer.valueOf(context.obtainStyledAttributes(new int[]{i10}).getResourceId(0, -1));
                c3507s.g0(K5);
            }
            int intValue = ((Number) K5).intValue();
            if (intValue == -1) {
                C3497m0 r5 = c3507s.r();
                if (r5 != null) {
                    final int i15 = 0;
                    r5.f45846d = new Function2() { // from class: U.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i16 = i15;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                            ((Integer) obj2).getClass();
                            switch (i16) {
                                case 0:
                                    o.b(i10, j10, interfaceC3500o2, C3474b.t(i11 | 1));
                                    break;
                                default:
                                    o.b(i10, j10, interfaceC3500o2, C3474b.t(i11 | 1));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i13 = i10;
            i14 = i11;
            boolean z5 = true;
            j11 = j10;
            F0.a G5 = Ol.d.G(intValue, c3507s, 0);
            if ((i12 & 112) != 32) {
                z5 = false;
            }
            Object K9 = c3507s.K();
            if (z5 || K9 == w6) {
                K9 = j11 == 16 ? null : new C0070n(j11, 5);
                c3507s.g0(K9);
            }
            AbstractC0471n.a(androidx.compose.ui.draw.a.d(androidx.compose.foundation.layout.c.g(C4834o.f54997a, E.f.f3618j), G5, BitmapDescriptorFactory.HUE_RED, (C0070n) K9, 22), c3507s, 0);
        } else {
            i13 = i10;
            j11 = j10;
            i14 = i11;
            c3507s.Q();
        }
        C3497m0 r6 = c3507s.r();
        if (r6 != null) {
            final int i16 = 1;
            r6.f45846d = new Function2() { // from class: U.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i162 = i16;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    ((Integer) obj2).getClass();
                    switch (i162) {
                        case 0:
                            o.b(i13, j11, interfaceC3500o2, C3474b.t(i14 | 1));
                            break;
                        default:
                            o.b(i13, j11, interfaceC3500o2, C3474b.t(i14 | 1));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(S.g gVar, W.e eVar, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2040393164);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(gVar) : c3507s.h(gVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(eVar) : c3507s.h(eVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function0) ? 256 : 128;
        }
        boolean z5 = false;
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            boolean z6 = (i11 & 112) == 32 || ((i11 & 64) != 0 && c3507s.f(eVar));
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (z6 || K5 == w6) {
                K5 = new q(new s0(19, new l(0, eVar, function0)));
                c3507s.g0(K5);
            }
            q qVar = (q) K5;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && c3507s.h(gVar))) {
                z5 = true;
            }
            Object K9 = c3507s.K();
            if (z5 || K9 == w6) {
                K9 = new m(0, gVar);
                c3507s.g0(K9);
            }
            u1.h.a(qVar, (Function0) K9, f15949a, p0.h.d(1315155414, new C0571n(2, eVar, gVar), c3507s), c3507s, 3456, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h((Object) gVar, (Object) eVar, function0, i10, 8);
        }
    }

    public static final void d(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1392105195);
        int i12 = 2;
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            C c2 = W.g.f17211a;
            C4557b c4557b2 = k.f15938a;
            AbstractC5192a.h(interfaceC4837r, c2, c4557b, c3507s, ((i11 << 6) & 7168) | (i11 & 14) | 432);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h(interfaceC4837r, c4557b, i10, i12);
        }
    }
}
