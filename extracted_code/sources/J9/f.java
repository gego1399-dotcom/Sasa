package J9;

import A.AbstractC0032a;
import B5.b0;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import a.AbstractC1046a;
import aa.C1137c;
import am.C1213b;
import androidx.compose.foundation.layout.FillElement;
import b9.EnumC1484D;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import d9.AbstractC2870b;
import d9.C2876h;
import gl.j0;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import h9.AbstractC3557a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import w9.AbstractC5091b;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8315c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8318f;

    public /* synthetic */ f(W9.p pVar, W9.p pVar2, W9.p pVar3, Function0 function0, String str, int i10) {
        this.f8313a = 0;
        this.f8315c = pVar;
        this.f8316d = pVar2;
        this.f8317e = pVar3;
        this.f8314b = function0;
        this.f8318f = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String a2;
        int i10 = this.f8313a;
        C4834o c4834o = C4834o.f54997a;
        int i11 = 1;
        Object obj3 = this.f8314b;
        Object obj4 = this.f8318f;
        Object obj5 = this.f8317e;
        Object obj6 = this.f8316d;
        Object obj7 = this.f8315c;
        switch (i10) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC2205j0.c((W9.p) obj7, (W9.p) obj6, (W9.p) obj5, (Function0) obj3, (String) obj4, (InterfaceC3500o) obj, C3474b.t(24577));
                return Unit.INSTANCE;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC1046a.c((C1137c) obj7, (Y9.c) obj6, (Function0) obj3, (j0) obj5, (j0) obj4, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 2:
                DesignTokens designTokens = (DesignTokens) obj5;
                W9.p pVar = (W9.p) obj7;
                W9.p pVar2 = (W9.p) obj6;
                Z9.c cVar = (Z9.c) obj4;
                Function0 function0 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(1 & intValue, (intValue & 3) != 2)) {
                    Qb.a.c(designTokens, pVar, pVar2, cVar, function0, c3507s, DesignTokens.$stable);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 3:
                c9.c cVar2 = (c9.c) obj7;
                C2876h c2876h = (C2876h) obj6;
                EnumC1484D enumC1484D = (EnumC1484D) obj5;
                Z8.b bVar = (Z8.b) obj4;
                Function0 function02 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    float f6 = 16;
                    InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(c4834o, f6);
                    C0475s a10 = I.r.a(AbstractC0467j.g(f6), C4822c.n, c3507s2, 54);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l10 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, e10);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a10, C0876k.f14849f);
                    C3474b.q(c3507s2, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    long g8 = AbstractC2870b.g(cVar2);
                    c9.m mVar = cVar2.f23614b;
                    com.bumptech.glide.d.d(null, g8, mVar.f23645a, c2876h.a((am.y) W8.d.f17774E.getValue(), c3507s2, 0), 0, null, c3507s2, 0, 49);
                    if (enumC1484D == null) {
                        c3507s2.W(-1396849290);
                    } else {
                        c3507s2.W(-1396849289);
                        long h6 = AbstractC2870b.h(cVar2);
                        c9.d dVar = mVar.f23646b;
                        int ordinal = enumC1484D.ordinal();
                        if (ordinal == 0) {
                            c3507s2.W(1096941751);
                            a2 = c2876h.a((am.y) W8.d.f17777c.getValue(), c3507s2, 0);
                            c3507s2.p(false);
                        } else if (ordinal == 1) {
                            c3507s2.W(1096945463);
                            a2 = c2876h.a((am.y) W8.d.f17778d.getValue(), c3507s2, 0);
                            c3507s2.p(false);
                        } else {
                            if (ordinal != 2) {
                                c3507s2.W(1096939660);
                                c3507s2.p(false);
                                throw new NoWhenBranchMatchedException();
                            }
                            c3507s2.W(1096950298);
                            a2 = c2876h.a((am.y) W8.d.f17779e.getValue(), c3507s2, 0);
                            c3507s2.p(false);
                        }
                        com.bumptech.glide.d.d(null, h6, dVar, a2, 0, null, c3507s2, 0, 49);
                    }
                    c3507s2.p(false);
                    int ordinal2 = bVar.ordinal();
                    if (ordinal2 == 0) {
                        c3507s2.W(1617531200);
                        AbstractC5192a.d(c3507s2, 0);
                        c3507s2.p(false);
                    } else {
                        if (ordinal2 != 1) {
                            c3507s2.W(1617529718);
                            c3507s2.p(false);
                            throw new NoWhenBranchMatchedException();
                        }
                        c3507s2.W(1617532645);
                        boolean f10 = c3507s2.f(function02);
                        Object K5 = c3507s2.K();
                        if (f10 || K5 == C3498n.f45850a) {
                            K5 = new b0(6, function02);
                            c3507s2.g0(K5);
                        }
                        kc.d.i((Function0) K5, c3507s2, 0);
                        c3507s2.p(false);
                    }
                    c3507s2.p(true);
                } else {
                    c3507s2.Q();
                }
                return Unit.INSTANCE;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC3557a.a((InterfaceC4837r) obj7, (c9.c) obj6, (C1213b) obj5, (String) obj4, (String) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 5:
                k9.b bVar2 = (k9.b) obj7;
                Function2 function2 = (Function2) obj6;
                O0 o02 = (O0) obj5;
                O0 o03 = (O0) obj3;
                O0 o04 = (O0) obj4;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
                    C0475s a11 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s3, 6);
                    int hashCode2 = Long.hashCode(c3507s3.f45926T);
                    InterfaceC3489i0 l11 = c3507s3.l();
                    InterfaceC4837r c4 = AbstractC4820a.c(c3507s3, fillElement);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j2 = C0876k.f14845b;
                    c3507s3.Z();
                    if (c3507s3.f45925S) {
                        c3507s3.k(c0874j2);
                    } else {
                        c3507s3.j0();
                    }
                    C3474b.q(c3507s3, a11, C0876k.f14849f);
                    C3474b.q(c3507s3, l11, C0876k.f14848e);
                    C0872i c0872i2 = C0876k.f14850g;
                    if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode2))) {
                        AbstractC0032a.k(hashCode2, c3507s3, hashCode2, c0872i2);
                    }
                    C3474b.q(c3507s3, c4, C0876k.f14847d);
                    C3474b.a(AbstractC0931u0.n.a(bVar2.f50560g), p0.h.d(-675826113, new G7.a(bVar2, o02, o03, o04, 6), c3507s3), c3507s3, 56);
                    if (function2 != null) {
                        c3507s3.W(-813620853);
                        androidx.compose.animation.b.d(((k9.k) o04.getValue()).f50605a == k9.h.f50579b, null, null, null, null, p0.h.d(-420366862, new k9.c(i11, function2), c3507s3), c3507s3, 1572870, 30);
                    } else {
                        c3507s3.W(-821416733);
                    }
                    c3507s3.p(false);
                    c3507s3.p(true);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
            default:
                G9.b bVar3 = (G9.b) obj7;
                HintType hintType = (HintType) obj6;
                G9.d dVar2 = (G9.d) obj5;
                DiComponent diComponent = (DiComponent) obj4;
                Function0 function03 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    float f11 = 16;
                    InterfaceC4837r e11 = androidx.compose.foundation.layout.b.e(c4834o, f11);
                    C0475s a12 = I.r.a(AbstractC0467j.g(f11), C4822c.n, c3507s4, 54);
                    int hashCode3 = Long.hashCode(c3507s4.f45926T);
                    InterfaceC3489i0 l12 = c3507s4.l();
                    InterfaceC4837r c10 = AbstractC4820a.c(c3507s4, e11);
                    C0876k c0876k = InterfaceC0877l.f14859d0;
                    c0876k.getClass();
                    C0874j c0874j3 = C0876k.f14845b;
                    c3507s4.Z();
                    if (c3507s4.f45925S) {
                        c3507s4.k(c0874j3);
                    } else {
                        c3507s4.j0();
                    }
                    C0872i d7 = q1.q.d(c0876k, c3507s4, a12, c3507s4, l12);
                    if (c3507s4.f45925S || !Intrinsics.areEqual(c3507s4.K(), Integer.valueOf(hashCode3))) {
                        q1.s.b(hashCode3, c3507s4, hashCode3, d7);
                    }
                    C3474b.q(c3507s4, c10, C0876k.f14847d);
                    W9.p pVar3 = bVar3.f5675a;
                    Ol.d.c(pVar3.f17848a, pVar3.f17849b, c3507s4, 0);
                    if (hintType == null) {
                        c3507s4.W(-1785142803);
                        c3507s4.p(false);
                    } else {
                        c3507s4.W(-1785142802);
                        W9.p a13 = bVar3.a(hintType);
                        if (a13 == null) {
                            c3507s4.W(-1669853264);
                            c3507s4.p(false);
                        } else {
                            c3507s4.W(-1669853263);
                            Ol.d.c(a13.f17848a, a13.f17849b, c3507s4, 0);
                            c3507s4.p(false);
                            Unit unit = Unit.INSTANCE;
                        }
                        c3507s4.p(false);
                    }
                    int i12 = AbstractC5091b.f56950a[dVar2.ordinal()];
                    if (i12 == 1) {
                        c3507s4.W(-334670941);
                        q1.q.a(diComponent, c3507s4, 0);
                        c3507s4.p(false);
                    } else {
                        if (i12 != 2) {
                            c3507s4.W(-334673136);
                            c3507s4.p(false);
                            throw new NoWhenBranchMatchedException();
                        }
                        c3507s4.W(-334668752);
                        com.bumptech.glide.c.c(diComponent, function03, c3507s4, 0);
                        c3507s4.p(false);
                    }
                    c3507s4.p(true);
                } else {
                    c3507s4.Q();
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ f(C1137c c1137c, Y9.c cVar, Function0 function0, j0 j0Var, j0 j0Var2, int i10) {
        this.f8313a = 1;
        this.f8315c = c1137c;
        this.f8316d = cVar;
        this.f8314b = function0;
        this.f8317e = j0Var;
        this.f8318f = j0Var2;
    }

    public /* synthetic */ f(DesignTokens designTokens, W9.p pVar, W9.p pVar2, Z9.c cVar, Function0 function0) {
        this.f8313a = 2;
        this.f8317e = designTokens;
        this.f8315c = pVar;
        this.f8316d = pVar2;
        this.f8318f = cVar;
        this.f8314b = function0;
    }

    public /* synthetic */ f(Object obj, Object obj2, Enum r32, Object obj3, Function0 function0, int i10) {
        this.f8313a = i10;
        this.f8315c = obj;
        this.f8316d = obj2;
        this.f8317e = r32;
        this.f8318f = obj3;
        this.f8314b = function0;
    }

    public /* synthetic */ f(k9.b bVar, Function2 function2, InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02, InterfaceC3475b0 interfaceC3475b03) {
        this.f8313a = 5;
        this.f8315c = bVar;
        this.f8316d = function2;
        this.f8317e = interfaceC3475b0;
        this.f8314b = interfaceC3475b02;
        this.f8318f = interfaceC3475b03;
    }

    public /* synthetic */ f(InterfaceC4837r interfaceC4837r, c9.c cVar, C1213b c1213b, String str, String str2, int i10) {
        this.f8313a = 4;
        this.f8315c = interfaceC4837r;
        this.f8316d = cVar;
        this.f8317e = c1213b;
        this.f8318f = str;
        this.f8314b = str2;
    }
}
