package y4;

import B.C0124a;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0851g;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import e0.AbstractC3100d1;
import e0.AbstractC3106f1;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.AbstractC4629a;
import r2.AbstractC4687a;
import t2.C4843a;
import u2.AbstractC4902a;
import w9.C5092c;
import x8.AbstractC5192a;
import y4.C5316i;
import z9.C5405b;
import z9.C5407d;
import z9.InterfaceC5404a;

/* renamed from: y4.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5316i {
    public static final void a(DiComponent di2, Function0 onChangeClick, Function0 onInfoClick, Function0 onContinueWithoutSavedDetailsClick, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        Intrinsics.d(onChangeClick, "onChangeClick");
        Intrinsics.d(onInfoClick, "onInfoClick");
        Intrinsics.d(onContinueWithoutSavedDetailsClick, "onContinueWithoutSavedDetailsClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-68534058);
        int i11 = i10 | (c3507s.f(di2) ? 4 : 2) | (c3507s.h(onChangeClick) ? 32 : 16) | (c3507s.h(onInfoClick) ? 256 : 128) | (c3507s.h(onContinueWithoutSavedDetailsClick) ? 2048 : 1024);
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            InterfaceC5404a authInfoRepository = di2.authInfoRepository();
            C5405b c5405b = (C5405b) authInfoRepository;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(c5405b.f59066b, c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(c5405b.f59068d, c3507s, 0);
            String str = "AuthenticationViewModel" + b7.getValue() + "_" + b8.getValue();
            boolean h6 = c3507s.h(authInfoRepository) | ((i11 & 14) == 4) | c3507s.f(b7);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (h6 || K5 == w6) {
                K5 = new C0124a(di2, authInfoRepository, b7, 24);
                c3507s.g0(K5);
            }
            Function1 function1 = (Function1) K5;
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            InterfaceC0848d b10 = xVar.b(C5092c.class);
            ai.n nVar = new ai.n(4);
            nVar.a(xVar.b(C5092c.class), function1);
            C5092c c5092c = (C5092c) AbstractC4629a.i(b10, a2, str, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            InterfaceC3475b0 b11 = androidx.compose.runtime.d.b(c5092c.f56951A, c3507s, 0);
            InterfaceC3475b0 b12 = androidx.compose.runtime.d.b(((C5407d) di2.challengeRepository()).f59074d, c3507s, 0);
            DesignTokens designTokens = di2.designTokens();
            G9.b bVar = ((G9.c) b11.getValue()).f5691c;
            G9.d dVar = ((G9.c) b11.getValue()).f5690b;
            HintType hintType = (HintType) b12.getValue();
            boolean h10 = c3507s.h(c5092c);
            Object K9 = c3507s.K();
            if (h10 || K9 == w6) {
                D.I i12 = new D.I(0, c5092c, C5092c.class, "goToChallengeView", "goToChallengeView$rememberme_standardRelease()V", 0, 29);
                c3507s.g0(i12);
                K9 = i12;
            }
            int i13 = i11 << 12;
            c(designTokens, bVar, dVar, hintType, (Function0) ((InterfaceC0851g) K9), onChangeClick, onInfoClick, onContinueWithoutSavedDetailsClick, di2, c3507s, ((i11 << 24) & 234881024) | DesignTokens.$stable | (458752 & i13) | (3670016 & i13) | (i13 & 29360128));
            c3507s = c3507s;
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G7.a(di2, onChangeClick, onInfoClick, onContinueWithoutSavedDetailsClick, i10, 9);
        }
    }

    public static final void b(boolean z5, Function0 function0, final long j10, final long j11, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        Function0 function02;
        final boolean z6;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1898138278);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.e(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.e(j11) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            function02 = function0;
            AbstractC3100d1.a(z5, function02, null, false, AbstractC3106f1.h(j10, j11, c3507s), c3507s, i11 & 126, 44);
            z6 = z5;
        } else {
            function02 = function0;
            z6 = z5;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            final Function0 function03 = function02;
            r5.f45846d = new Function2() { // from class: q8.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    C5316i.b(z6, function03, j10, j11, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(final DesignTokens designTokens, final G9.b bVar, final G9.d dVar, final HintType hintType, final Function0 function0, final Function0 function02, final Function0 function03, final Function0 function04, final DiComponent diComponent, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1381981907);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s2.f(bVar) : c3507s2.h(bVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.d(dVar.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.d(hintType == null ? -1 : hintType.ordinal()) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(function0) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.h(function02) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c3507s2.h(function03) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c3507s2.h(function04) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= (i10 & 134217728) == 0 ? c3507s2.f(diComponent) : c3507s2.h(diComponent) ? 67108864 : 33554432;
        }
        int i12 = i11;
        boolean z5 = true;
        if (c3507s2.N(i12 & 1, (38347923 & i12) != 38347922)) {
            if ((234881024 & i12) != 67108864 && ((i12 & 134217728) == 0 || !c3507s2.f(diComponent))) {
                z5 = false;
            }
            Object K5 = c3507s2.K();
            if (z5 || K5 == C3498n.f45850a) {
                F9.c config = diComponent.config();
                K5 = Boolean.valueOf(config != null ? config.f5011h : false);
                c3507s2.g0(K5);
            }
            int i13 = i12 >> 9;
            c3507s = c3507s2;
            AbstractC5192a.e(bVar, designTokens, function02, function03, function04, ((Boolean) K5).booleanValue(), p0.h.d(872294568, new J9.f(bVar, hintType, dVar, diComponent, function0, 6), c3507s2), c3507s, ((i12 >> 3) & 14) | 1572864 | (DesignTokens.$stable << 3) | ((i12 << 3) & 112) | (i13 & 896) | (i13 & 7168) | (i13 & 57344));
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: w9.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5316i.c(DesignTokens.this, bVar, dVar, hintType, function0, function02, function03, function04, diComponent, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static sk.p d(AbstractC4687a abstractC4687a) {
        if (abstractC4687a instanceof yk.e) {
            yk.e eVar = (yk.e) abstractC4687a;
            String name = eVar.f58553b;
            String desc = eVar.f58554c;
            Intrinsics.d(name, "name");
            Intrinsics.d(desc, "desc");
            return new sk.p(name.concat(desc));
        }
        if (!(abstractC4687a instanceof yk.d)) {
            throw new NoWhenBranchMatchedException();
        }
        yk.d dVar = (yk.d) abstractC4687a;
        String name2 = dVar.f58551b;
        String desc2 = dVar.f58552c;
        Intrinsics.d(name2, "name");
        Intrinsics.d(desc2, "desc");
        return new sk.p(name2 + '#' + desc2);
    }

    public static ug.B e(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        return new ug.B((byte[]) obj, (Long) list.get(1), (Long) list.get(2));
    }
}
