package q1;

import B5.b0;
import Q0.M;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0876k;
import a1.C1108h;
import aa.C1138d;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import e0.AbstractC3091a1;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.q;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import ug.C4937i;
import w9.C5093d;
import z0.C5365c;
import z0.C5366d;
import z9.C5405b;
import z9.InterfaceC5404a;

/* loaded from: classes3.dex */
public abstract class q {
    public static final void a(DiComponent di2, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1020508587);
        int i11 = (c3507s.f(di2) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC5404a authInfoRepository = di2.authInfoRepository();
            C5405b c5405b = (C5405b) authInfoRepository;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(c5405b.f59066b, c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(c5405b.f59068d, c3507s, 0);
            String str = "ChallengeViewModel_" + b7.getValue() + "_" + b8.getValue();
            boolean h6 = c3507s.h(authInfoRepository) | ((i11 & 14) == 4);
            Object K5 = c3507s.K();
            Object obj = C3498n.f45850a;
            if (h6 || K5 == obj) {
                K5 = new C5093d(authInfoRepository, di2);
                c3507s.g0(K5);
            }
            Function1 function1 = (Function1) K5;
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            InterfaceC0848d b10 = xVar.b(x9.e.class);
            ai.n nVar = new ai.n(4);
            nVar.a(xVar.b(x9.e.class), function1);
            x9.e eVar = (x9.e) AbstractC4629a.i(b10, a2, str, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            G9.e eVar2 = (G9.e) androidx.compose.runtime.d.b(eVar.f57497D, c3507s, 0).getValue();
            DesignTokens designTokens = di2.designTokens();
            G9.b bVar = eVar2.f5700f;
            HintItem hintItem = eVar2.f5697c;
            HintItem hintItem2 = eVar2.f5698d;
            HintItem hintItem3 = eVar2.f5696b;
            boolean z5 = eVar2.f5699e;
            boolean h10 = c3507s.h(eVar);
            Object K9 = c3507s.K();
            if (h10 || K9 == obj) {
                K9 = new O2(1, eVar, x9.e.class, "createChallenge", "createChallenge$rememberme_standardRelease(Lcom/checkout/components/interfaces/model/rememberme/HintItem;)V", 0, 29);
                c3507s.g0(K9);
            }
            InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K9;
            boolean h11 = c3507s.h(eVar);
            Object K10 = c3507s.K();
            if (h11 || K10 == obj) {
                v9.x xVar2 = new v9.x(0, eVar, x9.e.class, "cancelChallengeRequest", "cancelChallengeRequest$rememberme_standardRelease()V", 0, 2);
                c3507s.g0(xVar2);
                K10 = xVar2;
            }
            Function1 function12 = (Function1) interfaceC0851g;
            int i12 = DesignTokens.$stable;
            int i13 = HintItem.$stable;
            e(designTokens, bVar, z5, (Function0) ((InterfaceC0851g) K10), hintItem3, hintItem, hintItem2, function12, c3507s, i12 | (i13 << 12) | (i13 << 15) | (i13 << 18));
            c3507s = c3507s;
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.l(di2, i10, 3);
        }
    }

    public static final p b(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new p(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (j11 & 4294967295L)) + i11);
    }

    public static final C5366d c(float f6, float f10, float f11, float f12, long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2));
        return new C5366d(f6, f10, f11, f12, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits);
    }

    public static C0872i d(C0876k c0876k, InterfaceC3500o interfaceC3500o, M m, InterfaceC3500o interfaceC3500o2, InterfaceC3489i0 interfaceC3489i0) {
        c0876k.getClass();
        C3474b.q(interfaceC3500o, m, C0876k.f14849f);
        C3474b.q(interfaceC3500o2, interfaceC3489i0, C0876k.f14848e);
        return C0876k.f14850g;
    }

    public static final void e(final DesignTokens designTokens, final G9.b bVar, final boolean z5, final Function0 function0, final HintItem hintItem, final HintItem hintItem2, final HintItem hintItem3, final Function1 function1, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        Function1 function12;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-975540369);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s2.f(bVar) : c3507s2.h(bVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.g(z5) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(function0) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s2.f(hintItem) : c3507s2.h(hintItem) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= (262144 & i10) == 0 ? c3507s2.f(hintItem2) : c3507s2.h(hintItem2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? c3507s2.f(hintItem3) : c3507s2.h(hintItem3) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            function12 = function1;
            i11 |= c3507s2.h(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if (!c3507s2.N(i11 & 1, (4793491 & i11) != 4793490)) {
            c3507s = c3507s2;
            c3507s.Q();
        } else if (z5) {
            c3507s2.W(1720893800);
            InterfaceC4837r k10 = androidx.compose.foundation.layout.c.k(C4834o.f54997a, 32);
            Utils utils = Utils.INSTANCE;
            AbstractC3091a1.a(k10, A0.M.d(utils.secondaryColor(designTokens)), BitmapDescriptorFactory.HUE_RED, A0.M.d(utils.backgroundColor(designTokens)), 0, c3507s2, 6);
            C1138d c1138d = bVar.f5683i.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            C1108h c1108h = new C1108h(0);
            boolean z6 = (i11 & 7168) == 2048;
            Object K5 = c3507s2.K();
            if (z6 || K5 == C3498n.f45850a) {
                K5 = new b0(16, function0);
                c3507s2.g0(K5);
            }
            Ol.d.c(C1138d.a(c1138d, androidx.compose.ui.platform.a.a(androidx.compose.foundation.a.e(interfaceC4837r, null, c1108h, (Function0) K5, 11), "rm_challenge_different_method_button"), null, 126), bVar.f5683i.f17849b, c3507s2, 0);
            c3507s2.p(false);
            c3507s = c3507s2;
        } else {
            c3507s2.W(1721472322);
            int i12 = DesignTokens.$stable | (i11 & 14) | (i11 & 112);
            int i13 = HintItem.$stable;
            int i14 = i11 >> 6;
            c3507s = c3507s2;
            o.a(designTokens, bVar, hintItem, hintItem2, hintItem3, function12, c3507s, i12 | (i13 << 6) | (i14 & 896) | (i13 << 9) | (i14 & 7168) | (i13 << 12) | (57344 & i14) | (i14 & 458752));
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: x9.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q.e(DesignTokens.this, bVar, z5, function0, hintItem, hintItem2, hintItem3, function1, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static C4937i f(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj2).longValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
        long longValue2 = ((Long) obj3).longValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
        long longValue3 = ((Long) obj4).longValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
        return new C4937i(longValue, longValue2, longValue3, ((Long) obj5).longValue(), str);
    }

    public static final boolean g(C5366d c5366d) {
        long j10 = c5366d.f58668e;
        return (j10 >>> 32) == (4294967295L & j10) && j10 == c5366d.f58669f && j10 == c5366d.f58670g && j10 == c5366d.f58671h;
    }

    public static final p h(C5365c c5365c) {
        return new p(Math.round(c5365c.f58660a), Math.round(c5365c.f58661b), Math.round(c5365c.f58662c), Math.round(c5365c.f58663d));
    }
}
