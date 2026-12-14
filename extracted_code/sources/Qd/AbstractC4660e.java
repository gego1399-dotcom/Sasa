package qd;

import A.B;
import A0.M;
import A0.T;
import B5.C0199z;
import Ck.f;
import G9.i;
import G9.j;
import I.AbstractC0467j;
import I.C0462e;
import I.C0475s;
import I.g0;
import I.i0;
import I.j0;
import I.r;
import J9.A;
import Ol.l;
import Qk.AbstractC0744z;
import Rj.InterfaceC0848d;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.L;
import V3.Y;
import W7.h;
import W9.p;
import aa.C1138d;
import ai.n;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import android.view.View;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CardScheme;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.recaptcha.internal.C2565v3;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import j6.C3927b;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.AbstractC4629a;
import q1.q;
import q1.s;
import q1.t;
import qd.AbstractC4660e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4827h;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import ug.E;
import w9.C5092c;
import w9.C5093d;
import y4.G;
import z9.C5405b;
import z9.C5407d;
import z9.InterfaceC5404a;

/* renamed from: qd.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4660e {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f54383a = true;

    /* renamed from: b, reason: collision with root package name */
    public static Field f54384b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f54385c;

    public static final void a(final DiComponent di2, final String str, final CardScheme cardScheme, final boolean z5, final Function0 function0, final Function0 function02, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Function1 function12;
        t tVar;
        Intrinsics.d(di2, "di");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-363668681);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(di2) : c3507s2.h(di2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.f(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.d(cardScheme == null ? -1 : cardScheme.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.g(z5) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(function0) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.h(function02) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s2.h(function1) ? 1048576 : 524288;
        }
        if (c3507s2.N(i11 & 1, (599187 & i11) != 599186)) {
            InterfaceC5404a authInfoRepository = di2.authInfoRepository();
            C5405b c5405b = (C5405b) authInfoRepository;
            final InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(c5405b.f59066b, c3507s2, 0);
            String B10 = B.B("AuthenticationViewModel_stored_card_", (String) b7.getValue(), "_", (String) androidx.compose.runtime.d.b(c5405b.f59068d, c3507s2, 0).getValue());
            int i12 = i11 & 14;
            boolean h6 = (i12 == 4 || ((i11 & 8) != 0 && c3507s2.h(di2))) | c3507s2.h(authInfoRepository);
            Object K5 = c3507s2.K();
            Object obj = C3498n.f45850a;
            if (h6 || K5 == obj) {
                K5 = new C5093d(di2, authInfoRepository);
                c3507s2.g0(K5);
            }
            Function1 function13 = (Function1) K5;
            n0 a2 = AbstractC4902a.a(c3507s2);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            x xVar = w.f50902a;
            InterfaceC0848d b8 = xVar.b(C5092c.class);
            int i13 = i11;
            n nVar = new n(4);
            nVar.a(xVar.b(C5092c.class), function13);
            final C5092c c5092c = (C5092c) AbstractC4629a.i(b8, a2, B10, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s2);
            final InterfaceC3475b0 b10 = androidx.compose.runtime.d.b(c5092c.f56951A, c3507s2, 0);
            final InterfaceC3475b0 b11 = androidx.compose.runtime.d.b(((C5407d) di2.challengeRepository()).f59074d, c3507s2, 0);
            boolean z6 = i12 == 4 || ((i13 & 8) != 0 && c3507s2.f(di2));
            Object K9 = c3507s2.K();
            if (z6 || K9 == obj) {
                K9 = di2.isRTL() ? t.f54260b : t.f54259a;
                c3507s2.g0(K9);
            }
            t tVar2 = (t) K9;
            boolean h10 = c3507s2.h(c5092c) | (i12 == 4 || ((i13 & 8) != 0 && c3507s2.h(di2)));
            Object K10 = c3507s2.K();
            if (h10 || K10 == obj) {
                K10 = new h(25, c5092c, di2);
                c3507s2.g0(K10);
            }
            Function1 function14 = (Function1) K10;
            boolean f6 = c3507s2.f(function14) | (i12 == 4 || ((i13 & 8) != 0 && c3507s2.h(di2))) | ((i13 & 3670016) == 1048576);
            Object K11 = c3507s2.K();
            if (f6 || K11 == obj) {
                function12 = function14;
                tVar = tVar2;
                Object c2565v3 = new C2565v3(di2, function12, function1, null, 20);
                c3507s2.g0(c2565v3);
                K11 = c2565v3;
            } else {
                tVar = tVar2;
                function12 = function14;
            }
            C3474b.f(c3507s2, di2, (Function2) K11);
            c3507s = c3507s2;
            final Function1 function15 = function12;
            c(di2, tVar, p0.h.d(-962795102, new Kj.n() { // from class: w9.f
                @Override // Kj.n
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    j iVar;
                    Integer imageId;
                    p pVar;
                    Function0 onInfoClick = (Function0) obj2;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    Intrinsics.d(onInfoClick, "onInfoClick");
                    if ((intValue & 6) == 0) {
                        intValue |= ((C3507s) interfaceC3500o2).h(onInfoClick) ? 4 : 2;
                    }
                    C3507s c3507s3 = (C3507s) interfaceC3500o2;
                    if (c3507s3.N(intValue & 1, (intValue & 19) != 18)) {
                        DiComponent diComponent = DiComponent.this;
                        DesignTokens designTokens = diComponent.designTokens();
                        O0 o02 = b10;
                        G9.b bVar = ((G9.c) o02.getValue()).f5691c;
                        boolean z10 = z5;
                        if (z10) {
                            p d7 = diComponent.styleProvider().d();
                            iVar = new G9.h(p.a(d7, null, Y9.d.a(d7.f17849b, androidx.compose.runtime.d.j((String) b7.getValue())), 1));
                        } else {
                            B9.c styleProvider = diComponent.styleProvider();
                            L8.a aVar = styleProvider.f1699d;
                            Lazy lazy = styleProvider.f1685C;
                            C1138d c1138d = (C1138d) aVar.a((Z9.g) lazy.getValue());
                            Y9.d b12 = V9.h.b((Z9.g) lazy.getValue());
                            O8.a aVar2 = styleProvider.f1696a;
                            String str2 = str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            p pVar2 = new p(c1138d, Y9.d.a(b12, androidx.compose.runtime.d.j(StringsKt.g2(aVar2.b(R.string.cko_stored_card_masked_card_number, str2)).toString())));
                            CardScheme cardScheme2 = cardScheme;
                            iVar = new i(pVar2, (cardScheme2 == null || (imageId = cardScheme2.getImageId()) == null) ? new Z9.c(Integer.valueOf(R.drawable.cko_ic_card), Long.valueOf(Utils.INSTANCE.primaryColor(diComponent.designTokens())), null, null, null, 252) : new Z9.c(Integer.valueOf(imageId.intValue()), null, null, null, null, 254));
                        }
                        if (z10) {
                            pVar = diComponent.styleProvider().g();
                        } else {
                            B9.c styleProvider2 = diComponent.styleProvider();
                            L8.a aVar3 = styleProvider2.f1699d;
                            Lazy lazy2 = styleProvider2.f1690H;
                            pVar = new p((C1138d) aVar3.a((Z9.g) lazy2.getValue()), Y9.d.a(V9.h.b((Z9.g) lazy2.getValue()), androidx.compose.runtime.d.j(styleProvider2.f1696a.a(R.string.cko_stored_card_verify_and_pay))));
                        }
                        HintType hintType = (HintType) b11.getValue();
                        F9.c config = diComponent.config();
                        boolean z11 = true ^ (config != null && config.f5011h);
                        boolean g8 = c3507s3.g(z10);
                        Function1 function16 = function15;
                        boolean f10 = g8 | c3507s3.f(function16);
                        Function0 function03 = function0;
                        boolean f11 = f10 | c3507s3.f(function03);
                        int i14 = intValue;
                        Object K12 = c3507s3.K();
                        Object obj5 = C3498n.f45850a;
                        if (f11 || K12 == obj5) {
                            K12 = new C0199z(z10, function16, function03);
                            c3507s3.g0(K12);
                        }
                        Function0 function04 = (Function0) K12;
                        boolean f12 = c3507s3.f(function16);
                        Object obj6 = function02;
                        boolean f13 = f12 | c3507s3.f(obj6);
                        Object K13 = c3507s3.K();
                        if (f13 || K13 == obj5) {
                            K13 = new C3927b(18, function16, obj6);
                            c3507s3.g0(K13);
                        }
                        AbstractC4660e.b(designTokens, bVar, iVar, pVar, hintType, z11, function04, (Function0) K13, onInfoClick, p0.h.d(-564832868, new D9.i(diComponent, c5092c, o02, 14), c3507s3), c3507s3, DesignTokens.$stable | 805306368 | ((i14 << 24) & 234881024));
                    } else {
                        c3507s3.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, i12 | 384);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.p(di2, str, cardScheme, z5, function0, function02, function1, i10, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [p0.b] */
    public static final void b(final DesignTokens designTokens, G9.b bVar, final j jVar, p pVar, final HintType hintType, final boolean z5, final Function0 function0, Function0 function02, final Function0 function03, C4557b c4557b, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        p pVar2;
        G9.b bVar2;
        final C4557b c4557b2;
        boolean z6;
        boolean z10;
        Function0 function04 = function02;
        C4557b c4557b3 = c4557b;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1640806884);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(bVar) : c3507s.h(bVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(jVar) : c3507s.h(jVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.d(hintType == null ? -1 : hintType.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.h(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c3507s.h(function04) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c3507s.h(function03) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c3507s.h(c4557b3) ? 536870912 : 268435456;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (306783379 & i12) != 306783378)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0462e c0462e = AbstractC0467j.f6827c;
            C0475s a2 = r.a(c0462e, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d7 = q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d7);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            Utils utils = Utils.INSTANCE;
            InterfaceC4837r d8 = androidx.compose.foundation.a.a(fillElement, M.d(utils.backgroundColor(designTokens)), utils.toFormShape(designTokens)).d(new BorderModifierNodeElement(1, new T(M.d(utils.borderColor(designTokens))), utils.toFormShape(designTokens)));
            C4827h c4827h = C4822c.n;
            C0475s a10 = r.a(c0462e, c4827h, c3507s, 48);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, d8);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d10 = q.d(c0876k, c3507s, a10, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                s.b(hashCode2, c3507s, hashCode2, d10);
            }
            C3474b.q(c3507s, c4, c0872i);
            float f6 = 12;
            float f10 = 16;
            float f11 = 8;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r h6 = androidx.compose.foundation.layout.b.h(c4834o, f10, f6, f11, f6);
            C4828i c4828i = C4822c.f54981k;
            i0 a11 = g0.a(AbstractC0467j.f6825a, c4828i, c3507s, 48);
            int hashCode3 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s, h6);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d11 = q.d(c0876k, c3507s, a11, c3507s, l12);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                s.b(hashCode3, c3507s, hashCode3, d11);
            }
            C3474b.q(c3507s, c10, c0872i);
            if (jVar instanceof i) {
                c3507s.W(1583054994);
                i iVar = (i) jVar;
                p pVar3 = iVar.f5710a;
                Mj.a.f(iVar.f5711b, null, c3507s, 0, 2);
                C1138d c1138d = pVar3.f17848a;
                Ol.d.c(C1138d.a(c1138d, androidx.compose.foundation.layout.b.i(j0.a(c1138d.f19884a, 1.0f), f11, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14), null, 126), pVar3.f17849b, c3507s, 0);
                c3507s.p(false);
            } else {
                if (!(jVar instanceof G9.h)) {
                    c3507s.W(2129274207);
                    c3507s.p(false);
                    throw new NoWhenBranchMatchedException();
                }
                c3507s.W(2129294649);
                p pVar4 = ((G9.h) jVar).f5709a;
                C1138d c1138d2 = pVar4.f17848a;
                Ol.d.c(C1138d.a(c1138d2, j0.a(c1138d2.f19884a, 1.0f), null, 126), pVar4.f17849b, c3507s, 0);
                c3507s.p(false);
            }
            int i13 = DesignTokens.$stable;
            q8.c.b(jVar, bVar, designTokens, function0, c3507s, ((i12 >> 6) & 14) | (i12 & 112) | (i13 << 6) | ((i12 << 6) & 896) | ((i12 >> 9) & 7168));
            c3507s.p(true);
            int i14 = (i12 & 14) | i13;
            kotlin.jvm.internal.j.d(designTokens, c3507s, i14);
            InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(c4834o, f10);
            C0475s a12 = r.a(AbstractC0467j.g(f10), c4827h, c3507s, 54);
            int hashCode4 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l13 = c3507s.l();
            InterfaceC4837r c11 = AbstractC4820a.c(c3507s, e10);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d12 = q.d(c0876k, c3507s, a12, c3507s, l13);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode4))) {
                s.b(hashCode4, c3507s, hashCode4, d12);
            }
            C3474b.q(c3507s, c11, c0872i);
            pVar2 = pVar;
            Ol.d.c(pVar2.f17848a, pVar2.f17849b, c3507s, 0);
            if (hintType == null) {
                c3507s.W(-292816435);
                c3507s.p(false);
            } else {
                c3507s.W(-292816434);
                p a13 = bVar.a(hintType);
                if (a13 == null) {
                    c3507s.W(-1039001876);
                } else {
                    c3507s.W(-1039001875);
                    Ol.d.c(a13.f17848a, a13.f17849b, c3507s, 0);
                    Unit unit = Unit.INSTANCE;
                }
                c3507s.p(false);
                c3507s.p(false);
            }
            ?? r10 = c4557b;
            r10.invoke(c3507s, Integer.valueOf((i12 >> 27) & 14));
            c3507s.p(true);
            if (z5) {
                c3507s.W(1945119755);
                kotlin.jvm.internal.j.d(designTokens, c3507s, i14);
                InterfaceC4837r d13 = androidx.compose.foundation.layout.b.e(c4834o, f10).d(fillElement);
                i0 a14 = g0.a(AbstractC0467j.f6830f, c4828i, c3507s, 54);
                int hashCode5 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l14 = c3507s.l();
                InterfaceC4837r c12 = AbstractC4820a.c(c3507s, d13);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C0872i d14 = q.d(c0876k, c3507s, a14, c3507s, l14);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode5))) {
                    s.b(hashCode5, c3507s, hashCode5, d14);
                }
                C3474b.q(c3507s, c12, c0872i);
                com.bumptech.glide.d.b(designTokens, null, c3507s, i14);
                bVar2 = bVar;
                com.bumptech.glide.c.a(designTokens, bVar.f5687o, function03, null, c3507s, ((i12 >> 18) & 896) | i14);
                z10 = true;
                c3507s.p(true);
                z6 = false;
            } else {
                bVar2 = bVar;
                z6 = false;
                z10 = true;
                c3507s.W(1934984026);
            }
            c3507s.p(z6);
            c3507s.p(z10);
            function04 = function02;
            k.c(bVar2.f5688p, function04, c3507s, (i12 >> 18) & 112);
            c3507s.p(z10);
            c4557b2 = r10;
        } else {
            pVar2 = pVar;
            bVar2 = bVar;
            c3507s.Q();
            c4557b2 = c4557b3;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            final G9.b bVar3 = bVar2;
            final p pVar5 = pVar2;
            final Function0 function05 = function04;
            r5.f45846d = new Function2() { // from class: w9.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC4660e.b(DesignTokens.this, bVar3, jVar, pVar5, hintType, z5, function0, function05, function03, c4557b2, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(DiComponent diComponent, t tVar, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C4557b c4557b2;
        C3507s c3507s;
        L l10;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1783588113);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(diComponent) : c3507s2.h(diComponent) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.d(tVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            c4557b2 = c4557b;
            i11 |= c3507s2.h(c4557b2) ? 256 : 128;
        } else {
            c4557b2 = c4557b;
        }
        boolean z5 = true;
        if (c3507s2.N(i11 & 1, (i11 & 147) != 146)) {
            L K5 = Ol.d.K(new Y[0], c3507s2);
            com.checkout.components.rememberme.model.i iVar = com.checkout.components.rememberme.model.i.INSTANCE;
            boolean h6 = ((i11 & 112) == 32) | ((i11 & 896) == 256) | c3507s2.h(K5);
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c3507s2.h(diComponent))) {
                z5 = false;
            }
            boolean z6 = h6 | z5;
            Object K9 = c3507s2.K();
            if (z6 || K9 == C3498n.f45850a) {
                l10 = K5;
                A a2 = new A(l10, diComponent, tVar, c4557b2, 1);
                c3507s2.g0(a2);
                K9 = a2;
            } else {
                l10 = K5;
            }
            c3507s = c3507s2;
            l.d(l10, iVar, null, null, null, null, null, null, null, (Function1) K9, c3507s, 48);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(diComponent, tVar, c4557b, i10, 17);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
    
        if ((r4 instanceof dk.J) == false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d(ak.InterfaceC1201t r4, int r5) {
        /*
            r0 = r5 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r5 = r5 & 2
            if (r5 == 0) goto Le
            r1 = r2
        Le:
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r4, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r1 == 0) goto L34
            boolean r1 = r4 instanceof ak.InterfaceC1190i
            if (r1 == 0) goto L21
            java.lang.String r1 = "<init>"
            goto L31
        L21:
            r1 = r4
            dk.m r1 = (dk.AbstractC3017m) r1
            zk.f r1 = r1.getName()
            java.lang.String r1 = r1.b()
            java.lang.String r2 = "name.asString()"
            kotlin.jvm.internal.Intrinsics.c(r1, r2)
        L31:
            r5.append(r1)
        L34:
            java.lang.String r1 = "("
            r5.append(r1)
            dk.u r1 = r4.A0()
            if (r1 == 0) goto L4f
            Qk.z r1 = r1.getType()
            java.lang.String r2 = "it.type"
            kotlin.jvm.internal.Intrinsics.c(r1, r2)
            sk.k r1 = j(r1)
            r5.append(r1)
        L4f:
            java.util.List r1 = r4.o0()
            java.util.Iterator r1 = r1.iterator()
        L57:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L76
            java.lang.Object r2 = r1.next()
            dk.S r2 = (dk.S) r2
            dk.T r2 = (dk.T) r2
            Qk.z r2 = r2.getType()
            java.lang.String r3 = "parameter.type"
            kotlin.jvm.internal.Intrinsics.c(r2, r3)
            sk.k r2 = j(r2)
            r5.append(r2)
            goto L57
        L76:
            java.lang.String r1 = ")"
            r5.append(r1)
            if (r0 == 0) goto Lc2
            boolean r0 = r4 instanceof ak.InterfaceC1190i
            if (r0 == 0) goto L82
            goto La6
        L82:
            Qk.z r0 = r4.getReturnType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            if (r0 == 0) goto Lbb
            zk.f r1 = Xj.h.f18399e
            zk.e r1 = Xj.m.f18455d
            boolean r0 = Xj.h.C(r0, r1)
            if (r0 == 0) goto Lac
            Qk.z r0 = r4.getReturnType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = Qk.c0.f(r0)
            if (r0 != 0) goto Lac
            boolean r0 = r4 instanceof dk.J
            if (r0 != 0) goto Lac
        La6:
            java.lang.String r4 = "V"
            r5.append(r4)
            goto Lc2
        Lac:
            Qk.z r4 = r4.getReturnType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            sk.k r4 = j(r4)
            r5.append(r4)
            goto Lc2
        Lbb:
            r4 = 142(0x8e, float:1.99E-43)
            Xj.h.a(r4)
            r4 = 0
            throw r4
        Lc2:
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.c(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: qd.AbstractC4660e.d(ak.t, int):java.lang.String");
    }

    public static final String e(InterfaceC1183b interfaceC1183b) {
        Intrinsics.d(interfaceC1183b, "<this>");
        if (!f.o(interfaceC1183b)) {
            InterfaceC1191j j10 = interfaceC1183b.j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e != null && !interfaceC1186e.getName().f59216b) {
                InterfaceC1183b c32 = interfaceC1183b.c3();
                dk.L l10 = c32 instanceof dk.L ? (dk.L) c32 : null;
                if (l10 != null) {
                    return q8.c.d(interfaceC1186e, d(l10, 3));
                }
            }
        }
        return null;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long i10 = i(0, bArr) & 67108863;
        int i11 = 3;
        long i12 = (i(3, bArr) >> 2) & 67108611;
        long i13 = (i(6, bArr) >> 4) & 67092735;
        long i14 = (i(9, bArr) >> 6) & 66076671;
        long i15 = (i(12, bArr) >> 8) & 1048575;
        long j10 = i12 * 5;
        long j11 = i13 * 5;
        long j12 = i14 * 5;
        long j13 = i15 * 5;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i16 = 0;
        while (i16 < bArr2.length) {
            int min = Math.min(16, bArr2.length - i16);
            System.arraycopy(bArr2, i16, bArr3, 0, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, 17, (byte) 0);
            }
            long i17 = j18 + (i(0, bArr3) & 67108863);
            long i18 = j14 + ((i(i11, bArr3) >> 2) & 67108863);
            long i19 = j15 + ((i(6, bArr3) >> 4) & 67108863);
            long i20 = j16 + ((i(9, bArr3) >> 6) & 67108863);
            long j19 = i12;
            long i21 = j17 + (((i(12, bArr3) >> 8) & 67108863) | (bArr3[16] << 24));
            long j20 = (i21 * j10) + (i20 * j11) + (i19 * j12) + (i18 * j13) + (i17 * i10);
            long j21 = (i21 * j11) + (i20 * j12) + (i19 * j13) + (i18 * i10) + (i17 * j19);
            long j22 = (i21 * j12) + (i20 * j13) + (i19 * i10) + (i18 * j19) + (i17 * i13);
            long j23 = (i21 * j13) + (i20 * i10) + (i19 * j19) + (i18 * i13) + (i17 * i14);
            long j24 = i20 * j19;
            long j25 = i21 * i10;
            long j26 = j21 + (j20 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j23 + (j27 >> 26);
            long j29 = j25 + j24 + (i19 * i13) + (i18 * i14) + (i17 * i15) + (j28 >> 26);
            long j30 = j29 >> 26;
            j17 = j29 & 67108863;
            long j31 = (j30 * 5) + (j20 & 67108863);
            i16 += 16;
            j15 = j27 & 67108863;
            j16 = j28 & 67108863;
            j18 = j31 & 67108863;
            j14 = (j26 & 67108863) + (j31 >> 26);
            i12 = j19;
            i11 = 3;
        }
        long j32 = j15 + (j14 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j16 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j17 + (j34 >> 26);
        long j37 = j36 & 67108863;
        long j38 = ((j36 >> 26) * 5) + j18;
        long j39 = j38 >> 26;
        long j40 = j38 & 67108863;
        long j41 = (j14 & 67108863) + j39;
        long j42 = j40 + 5;
        long j43 = j42 & 67108863;
        long j44 = j41 + (j42 >> 26);
        long j45 = j33 + (j44 >> 26);
        long j46 = j35 + (j45 >> 26);
        long j47 = j46 & 67108863;
        long j48 = (j37 + (j46 >> 26)) - 67108864;
        long j49 = j48 >> 63;
        long j50 = j40 & j49;
        long j51 = j41 & j49;
        long j52 = j33 & j49;
        long j53 = j35 & j49;
        long j54 = j37 & j49;
        long j55 = ~j49;
        long j56 = j51 | (j44 & 67108863 & j55);
        long j57 = j52 | (j45 & 67108863 & j55);
        long j58 = j53 | (j47 & j55);
        long j59 = (j50 | (j43 & j55) | (j56 << 26)) & 4294967295L;
        long j60 = ((j56 >> 6) | (j57 << 20)) & 4294967295L;
        long j61 = ((j57 >> 12) | (j58 << 14)) & 4294967295L;
        long j62 = ((j58 >> 18) | ((j54 | (j48 & j55)) << 8)) & 4294967295L;
        long i22 = i(16, bArr) + j59;
        long j63 = i22 & 4294967295L;
        long i23 = i(20, bArr) + j60 + (i22 >> 32);
        long i24 = i(24, bArr) + j61 + (i23 >> 32);
        long i25 = (i(28, bArr) + j62 + (i24 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m(0, j63, bArr4);
        m(4, i23 & 4294967295L, bArr4);
        m(8, i24 & 4294967295L, bArr4);
        m(12, i25, bArr4);
        return bArr4;
    }

    public static E g(List list) {
        return new E((byte[]) list.get(0), (Long) list.get(1), (Long) list.get(2));
    }

    public static long i(int i10, byte[] bArr) {
        return (((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16)) & 4294967295L;
    }

    public static final sk.k j(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        return (sk.k) q7.c.e(abstractC0744z, sk.r.f54939k, Zk.i.f19400b);
    }

    public static void m(int i10, long j10, byte[] bArr) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }

    public float h(View view) {
        if (f54383a) {
            try {
                return G.a(view);
            } catch (NoSuchMethodError unused) {
                f54383a = false;
            }
        }
        return view.getAlpha();
    }

    public void k(View view, float f6) {
        if (f54383a) {
            try {
                G.b(view, f6);
                return;
            } catch (NoSuchMethodError unused) {
                f54383a = false;
            }
        }
        view.setAlpha(f6);
    }

    public void l(View view, int i10) {
        if (!f54385c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f54384b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f54385c = true;
        }
        Field field = f54384b;
        if (field != null) {
            try {
                f54384b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
