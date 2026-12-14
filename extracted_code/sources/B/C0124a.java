package B;

import A.C0042k;
import A0.AbstractC0073q;
import A0.C0065i;
import A0.C0076u;
import A0.InterfaceC0074s;
import F.C0335h;
import F.C0358t;
import R1.C0770n;
import S0.AbstractC0880o;
import T0.C0920o0;
import a0.C1057K;
import a0.C1059M;
import a0.C1067V;
import am.C1213b;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.lifecycle.InterfaceC1349x;
import com.braze.BrazeUser;
import com.braze.enums.Month;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CountryPickerType;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.tracker.InternalAdTracker;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import d1.C2834e;
import d1.C2836g;
import d1.C2843n;
import d9.C2876h;
import dl.InterfaceC3061p0;
import f7.C3280a;
import h0.InterfaceC3475b0;
import h1.AbstractC3530i;
import h7.C3553a;
import h9.AbstractC3557a;
import h9.AbstractC3561e;
import h9.C3560d;
import i1.C3640C;
import i1.C3645a;
import i1.C3652h;
import ig.C3765c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kg.C4044d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import o1.C4464a;
import o1.C4475l;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q0.C4621d;
import q0.C4626i;
import qg.InterfaceC4664b;
import r2.C4690d;
import t2.AbstractC4845c;
import w9.C5092c;
import y.C5248F;
import y.C5252J;
import z0.C5365c;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;

/* renamed from: B.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0124a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1107c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1108d;

    public /* synthetic */ C0124a(C0335h c0335h, F.V0 v02, InterfaceC3061p0 interfaceC3061p0, F.D0 d02) {
        this.f1105a = 2;
        this.f1106b = c0335h;
        this.f1107c = interfaceC3061p0;
        this.f1108d = d02;
    }

    private final Object a(Object obj) {
        C0920o0 c0920o0;
        final C1067V c1067v = (C1067V) this.f1106b;
        dl.G g8 = (dl.G) this.f1107c;
        Context context = (Context) this.f1108d;
        R.a aVar = (R.a) obj;
        C5248F c5248f = aVar.f13067a;
        C5248F c5248f2 = aVar.f13067a;
        S.f fVar = S.f.f14628b;
        c5248f.g(fVar);
        P.g0 g0Var = P.g0.f11822d;
        final int i10 = 0;
        final int i11 = 1;
        boolean z5 = !d1.L.c(c1067v.o().f46638b) && ((Boolean) ((h0.H0) c1067v.f19492l).getValue()).booleanValue();
        Continuation continuation = null;
        U.l lVar = new U.l(g8, new C1059M(c1067v, continuation, i11));
        Resources resources = context.getResources();
        int i12 = 3;
        W7.h hVar = new W7.h(i12, lVar, continuation);
        if (z5) {
            c5248f2.g(new S.d(S.e.f14623a, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, hVar));
        }
        P.g0 g0Var2 = P.g0.f11822d;
        boolean c2 = d1.L.c(c1067v.o().f46638b);
        final int i13 = 2;
        U.l lVar2 = new U.l(g8, new C1059M(c1067v, continuation, i13));
        Resources resources2 = context.getResources();
        W7.h hVar2 = new W7.h(i12, lVar2, continuation);
        if (!c2) {
            c5248f2.g(new S.d(S.e.f14624b, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, hVar2));
        }
        P.g0 g0Var3 = P.g0.f11822d;
        boolean z6 = ((Boolean) ((h0.H0) c1067v.f19492l).getValue()).booleanValue() && (c0920o0 = (C0920o0) ((h0.H0) c1067v.f19500w).getValue()) != null && c0920o0.f15431a.getDescription().hasMimeType("text/*");
        U.l lVar3 = new U.l(g8, new C1059M(c1067v, continuation, i12));
        Resources resources3 = context.getResources();
        W7.h hVar3 = new W7.h(i12, lVar3, continuation);
        if (z6) {
            c5248f2.g(new S.d(S.e.f14625c, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, hVar3));
        }
        P.g0 g0Var4 = P.g0.f11822d;
        boolean z10 = d1.L.d(c1067v.o().f46638b) != c1067v.o().f46637a.f41673b.length();
        Function0 function0 = new Function0() { // from class: a0.Y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        break;
                    case 1:
                        C1067V c1067v2 = c1067v;
                        i1.w g9 = C1067V.g(c1067v2.o().f46637a, d1.D.b(0, c1067v2.o().f46637a.f41673b.length()));
                        c1067v2.f19483c.invoke(g9);
                        long j10 = g9.f46638b;
                        c1067v2.f19499v = new d1.L(j10);
                        c1067v2.f19498t = i1.w.a(c1067v2.f19498t, null, j10, 5);
                        c1067v2.j(true);
                        break;
                    default:
                        Function0 function02 = c1067v.f19486f;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        Function0 function02 = new Function0() { // from class: a0.Y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        break;
                    case 1:
                        C1067V c1067v2 = c1067v;
                        i1.w g9 = C1067V.g(c1067v2.o().f46637a, d1.D.b(0, c1067v2.o().f46637a.f41673b.length()));
                        c1067v2.f19483c.invoke(g9);
                        long j10 = g9.f46638b;
                        c1067v2.f19499v = new d1.L(j10);
                        c1067v2.f19498t = i1.w.a(c1067v2.f19498t, null, j10, 5);
                        c1067v2.j(true);
                        break;
                    default:
                        Function0 function022 = c1067v.f19486f;
                        if (function022 != null) {
                            function022.invoke();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        Resources resources4 = context.getResources();
        W7.h hVar4 = new W7.h(i12, function02, function0);
        if (z10) {
            c5248f2.g(new S.d(S.e.f14626d, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, hVar4));
        }
        P.g0 g0Var5 = P.g0.f11822d;
        if (((Boolean) ((h0.H0) c1067v.f19492l).getValue()).booleanValue() && d1.L.c(c1067v.o().f46638b)) {
            i10 = 1;
        }
        Function0 function03 = new Function0() { // from class: a0.Y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        break;
                    case 1:
                        C1067V c1067v2 = c1067v;
                        i1.w g9 = C1067V.g(c1067v2.o().f46637a, d1.D.b(0, c1067v2.o().f46637a.f41673b.length()));
                        c1067v2.f19483c.invoke(g9);
                        long j10 = g9.f46638b;
                        c1067v2.f19499v = new d1.L(j10);
                        c1067v2.f19498t = i1.w.a(c1067v2.f19498t, null, j10, 5);
                        c1067v2.j(true);
                        break;
                    default:
                        Function0 function022 = c1067v.f19486f;
                        if (function022 != null) {
                            function022.invoke();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        Resources resources5 = context.getResources();
        W7.h hVar5 = new W7.h(i12, function03, continuation);
        if (i10 != 0) {
            c5248f2.g(new S.d(g0Var5.f11824a, resources5.getString(g0Var5.f11825b), g0Var5.f11826c, hVar5));
        }
        c5248f2.g(fVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v212, types: [java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0073q b7;
        o1.n nVar;
        InterfaceC0074s interfaceC0074s;
        C2834e c2834e;
        Integer d7;
        Integer e10;
        Integer e11;
        Integer d8;
        d1.J j10;
        d1.J j11;
        P.y0 y0Var;
        P.y0 y0Var2;
        Integer d10;
        Integer e12;
        Integer e13;
        Integer d11;
        d1.J j12;
        d1.J j13;
        P.y0 y0Var3;
        P.y0 y0Var4;
        Y.i iVar;
        int collectionSizeOrDefault;
        P.Z z5;
        Unit executeTracker$lambda$0;
        int collectionSizeOrDefault2;
        Unit dateOfBirth$lambda$8;
        Unit customLocationAttribute$lambda$27;
        int i10 = this.f1105a;
        int i11 = 2;
        int i12 = 11;
        int i13 = 3;
        ?? r11 = 0;
        r11 = false;
        r11 = false;
        r11 = false;
        boolean z6 = false;
        i1.w wVar = null;
        int i14 = 1;
        Object obj2 = this.f1108d;
        Object obj3 = this.f1107c;
        Object obj4 = this.f1106b;
        switch (i10) {
            case 0:
                C0128c c0128c = (C0128c) obj4;
                C0150n c0150n = (C0150n) obj3;
                kotlin.jvm.internal.s sVar = (kotlin.jvm.internal.s) obj2;
                C0146l c0146l = (C0146l) obj;
                AbstractC0168w0.h(c0146l, c0128c.f1134c);
                h0.H0 h02 = (h0.H0) c0146l.f1223e;
                Object a2 = C0128c.a(c0128c, h02.getValue());
                if (!Intrinsics.areEqual(a2, h02.getValue())) {
                    ((h0.H0) c0128c.f1134c.f1235b).setValue(a2);
                    ((h0.H0) c0150n.f1235b).setValue(a2);
                    ((h0.H0) c0146l.f1227i).setValue(Boolean.FALSE);
                    c0146l.f1222d.invoke();
                    sVar.f50898a = true;
                }
                return Unit.INSTANCE;
            case 1:
                Function0 function0 = (Function0) obj3;
                Function0 function02 = (Function0) obj2;
                int intValue = ((Integer) obj).intValue();
                if (((C2834e) CollectionsKt.L(((C2836g) obj4).b(intValue, intValue, "checkout"))) != null) {
                    function0.invoke();
                } else {
                    function02.invoke();
                }
                return Unit.INSTANCE;
            case 2:
                C0335h c0335h = (C0335h) obj4;
                InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) obj3;
                F.D0 d02 = (F.D0) obj2;
                float floatValue = ((Float) obj).floatValue();
                float f6 = c0335h.f4668q ? 1.0f : -1.0f;
                F.F0 f02 = c0335h.f4667p;
                long e14 = f02.e(f02.h(f6 * floatValue));
                F.F0 f03 = d02.f4505a;
                float g8 = f02.g(f02.e(f03.c(f03.f4525k, e14, 1))) * f6;
                if (Math.abs(g8) < Math.abs(floatValue)) {
                    interfaceC3061p0.b(kotlin.jvm.internal.k.a("Scroll animation cancelled because scroll was not consumed (" + g8 + " < " + floatValue + ')', null));
                }
                return Unit.INSTANCE;
            case 3:
                N0.d dVar = (N0.d) obj4;
                N0.c cVar = (N0.c) dVar.f10481c;
                N0.c cVar2 = (N0.c) dVar.f10480b;
                F.I i15 = (F.I) obj2;
                kotlin.jvm.internal.j.l(dVar, (M0.w) obj, 0L);
                M0.O o3 = (M0.O) ((M0.A) obj3);
                o3.getClass();
                float e15 = AbstractC0880o.g(o3).f20972z.e();
                long a10 = q1.z.a(e15, e15);
                float b8 = q1.y.b(a10);
                float f10 = BitmapDescriptorFactory.HUE_RED;
                if (b8 <= BitmapDescriptorFactory.HUE_RED || q1.y.c(a10) <= BitmapDescriptorFactory.HUE_RED) {
                    P0.a.b("maximumVelocity should be a positive value. You specified=" + ((Object) q1.y.g(a10)));
                }
                long a11 = q1.z.a(cVar2.b(q1.y.b(a10)), cVar.b(q1.y.c(a10)));
                ArraysKt.E(0, r6.length, null, (N0.a[]) cVar2.f10475e);
                cVar2.f10472b = 0;
                ArraysKt.E(0, r3.length, null, (N0.a[]) cVar.f10475e);
                cVar.f10472b = 0;
                dVar.f10479a = 0L;
                fl.i iVar2 = i15.u;
                if (iVar2 != null) {
                    F.K k10 = F.L.f4557a;
                    float b10 = Float.isNaN(q1.y.b(a11)) ? 0.0f : q1.y.b(a11);
                    if (!Float.isNaN(q1.y.c(a11))) {
                        f10 = q1.y.c(a11);
                    }
                    iVar2.n(new F.r(q1.z.a(b10, f10)));
                }
                return Unit.INSTANCE;
            case 4:
                DiComponent diComponent = (DiComponent) obj3;
                AbstractC4845c viewModel = (AbstractC4845c) obj;
                Intrinsics.d(viewModel, "$this$viewModel");
                return new H9.l((InterfaceC5406c) obj4, diComponent.respondChallengeUseCase(), (InterfaceC5404a) obj2, diComponent.createHintChallengeUseCase(), new B9.e(i12, diComponent), diComponent.logger());
            case 5:
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                List list = (List) obj2;
                Q0.a0 a0Var = (Q0.a0) obj;
                a0Var.f12595a = true;
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((K.o) arrayList.get(i16)).b(a0Var);
                }
                int size2 = list.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ((K.o) list.get(i17)).b(a0Var);
                }
                Unit unit = Unit.INSTANCE;
                a0Var.f12595a = false;
                interfaceC3475b0.getValue();
                return Unit.INSTANCE;
            case 6:
                Function1 function1 = (Function1) obj4;
                InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) obj2;
                i1.w wVar2 = (i1.w) obj;
                ((InterfaceC3475b0) obj3).setValue(wVar2);
                boolean areEqual = Intrinsics.areEqual((String) interfaceC3475b02.getValue(), wVar2.f46637a.f41673b);
                C2836g c2836g = wVar2.f46637a;
                interfaceC3475b02.setValue(c2836g.f41673b);
                if (!areEqual) {
                    function1.invoke(c2836g.f41673b);
                }
                return Unit.INSTANCE;
            case 7:
                P.Z z10 = (P.Z) obj4;
                long j14 = ((i1.w) obj3).f46638b;
                i1.q qVar = (i1.q) obj2;
                C0.d dVar2 = (C0.d) obj;
                P.y0 d12 = z10.d();
                if (d12 != null) {
                    InterfaceC0074s v10 = dVar2.j0().v();
                    long j15 = ((d1.L) ((h0.H0) z10.f11748A).getValue()).f41647a;
                    long j16 = ((d1.L) ((h0.H0) z10.f11749B).getValue()).f41647a;
                    d1.J j17 = d12.f11994a;
                    d1.I i18 = j17.f41635a;
                    C2843n c2843n = j17.f41636b;
                    C0065i c0065i = z10.f11771y;
                    long j18 = z10.f11772z;
                    if (!d1.L.c(j15)) {
                        c0065i.i(j18);
                        int r5 = qVar.r(d1.L.f(j15));
                        int r6 = qVar.r(d1.L.e(j15));
                        if (r5 != r6) {
                            v10.e(j17.h(r5, r6), c0065i);
                        }
                    } else if (!d1.L.c(j16)) {
                        long b11 = i18.f41626b.b();
                        C0076u c0076u = b11 == 16 ? null : new C0076u(b11);
                        long j19 = c0076u != null ? c0076u.f328a : C0076u.f320b;
                        c0065i.i(C0076u.b(C0076u.d(j19) * 0.2f, j19));
                        int r7 = qVar.r(d1.L.f(j16));
                        int r10 = qVar.r(d1.L.e(j16));
                        if (r7 != r10) {
                            v10.e(j17.h(r7, r10), c0065i);
                        }
                    } else if (!d1.L.c(j14)) {
                        c0065i.i(j18);
                        int r12 = qVar.r(d1.L.f(j14));
                        int r13 = qVar.r(d1.L.e(j14));
                        if (r12 != r13) {
                            v10.e(j17.h(r12, r13), c0065i);
                        }
                    }
                    long j20 = j17.f41637c;
                    boolean z11 = ((((float) ((int) (j20 >> 32))) > c2843n.f41692d ? 1 : (((float) ((int) (j20 >> 32))) == c2843n.f41692d ? 0 : -1)) < 0 || c2843n.f41691c || (((float) ((int) (j20 & 4294967295L))) > c2843n.f41693e ? 1 : (((float) ((int) (j20 & 4294967295L))) == c2843n.f41693e ? 0 : -1)) < 0) && i18.f41630f != 3;
                    if (z11) {
                        C5365c b12 = q1.o.b(0L, (Float.floatToRawIntBits((int) (j20 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j20 & 4294967295L)) & 4294967295L));
                        v10.k();
                        InterfaceC0074s.f(v10, b12);
                    }
                    d1.E e16 = i18.f41626b.f41649a;
                    C4475l c4475l = e16.m;
                    o1.o oVar = e16.f41604a;
                    if (c4475l == null) {
                        c4475l = C4475l.f53339b;
                    }
                    C4475l c4475l2 = c4475l;
                    A0.P p10 = e16.n;
                    if (p10 == null) {
                        p10 = A0.P.f264d;
                    }
                    A0.P p11 = p10;
                    C0.e eVar = e16.f41617p;
                    if (eVar == null) {
                        eVar = C0.g.f2206a;
                    }
                    C0.e eVar2 = eVar;
                    try {
                        b7 = oVar.b();
                        nVar = o1.n.f53344a;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        if (b7 != null) {
                            interfaceC0074s = v10;
                            C2843n.j(c2843n, interfaceC0074s, b7, oVar != nVar ? oVar.getAlpha() : 1.0f, p11, c4475l2, eVar2);
                        } else {
                            interfaceC0074s = v10;
                            C2843n.i(c2843n, interfaceC0074s, oVar != nVar ? oVar.a() : C0076u.f320b, p11, c4475l2, eVar2);
                        }
                        if (z11) {
                            interfaceC0074s.i();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (z11) {
                            v10.i();
                        }
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            case 8:
                kotlin.jvm.internal.s sVar2 = (kotlin.jvm.internal.s) obj2;
                C2834e c2834e2 = (C2834e) obj4;
                d1.E e17 = (d1.E) obj3;
                C2834e c2834e3 = (C2834e) obj;
                if (sVar2.f50898a) {
                    Object obj5 = c2834e3.f41667a;
                    int i19 = c2834e3.f41669c;
                    int i20 = c2834e3.f41668b;
                    if ((obj5 instanceof d1.E) && i20 == c2834e2.f41668b && i19 == c2834e2.f41669c) {
                        if (e17 == null) {
                            e17 = new d1.E(0L, 0L, (h1.s) null, (h1.o) null, (h1.p) null, (AbstractC3530i) null, (String) null, 0L, (C4464a) null, (o1.p) null, (k1.b) null, 0L, (C4475l) null, (A0.P) null, 65535);
                        }
                        c2834e = new C2834e(i20, i19, e17);
                        sVar2.f50898a = Intrinsics.areEqual(c2834e2, c2834e3);
                        return c2834e;
                    }
                }
                c2834e = c2834e3;
                sVar2.f50898a = Intrinsics.areEqual(c2834e2, c2834e3);
                return c2834e;
            case 9:
                Function1 function12 = (Function1) obj3;
                C3640C c3640c = (C3640C) ((Ref.ObjectRef) obj2).f50892a;
                i1.w a12 = ((C3652h) obj4).a((List) obj);
                if (c3640c != null) {
                    c3640c.a(null, a12);
                }
                function12.invoke(a12);
                return Unit.INSTANCE;
            case 10:
                P.o0 o0Var = (P.o0) obj3;
                kotlin.jvm.internal.s sVar3 = (kotlin.jvm.internal.s) obj2;
                C1057K c1057k = (C1057K) obj;
                switch (P.n0.f11874a[((P.S) obj4).ordinal()]) {
                    case 1:
                        o0Var.f11889b.f(false);
                        break;
                    case 2:
                        o0Var.f11889b.q();
                        break;
                    case 3:
                        o0Var.f11889b.h();
                        break;
                    case 4:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (d1.L.c(c1057k.f19449f)) {
                                c1057k.i();
                                Unit unit2 = Unit.INSTANCE;
                                break;
                            } else if (c1057k.f()) {
                                int f11 = d1.L.f(c1057k.f19449f);
                                c1057k.q(f11, f11);
                                break;
                            } else {
                                int e18 = d1.L.e(c1057k.f19449f);
                                c1057k.q(e18, e18);
                                break;
                            }
                        }
                        break;
                    case 5:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (d1.L.c(c1057k.f19449f)) {
                                c1057k.m();
                                Unit unit3 = Unit.INSTANCE;
                                break;
                            } else if (c1057k.f()) {
                                int e19 = d1.L.e(c1057k.f19449f);
                                c1057k.q(e19, e19);
                                break;
                            } else {
                                int f12 = d1.L.f(c1057k.f19449f);
                                c1057k.q(f12, f12);
                                break;
                            }
                        }
                        break;
                    case 6:
                        a0.b0 b0Var = c1057k.f19448e;
                        b0Var.f19526a = null;
                        C2836g c2836g2 = c1057k.f19450g;
                        String str = c2836g2.f41673b;
                        String str2 = c2836g2.f41673b;
                        if (str.length() > 0) {
                            if (c1057k.f()) {
                                b0Var.f19526a = null;
                                if (str2.length() > 0 && (e10 = c1057k.e()) != null) {
                                    int intValue2 = e10.intValue();
                                    c1057k.q(intValue2, intValue2);
                                    break;
                                }
                            } else {
                                b0Var.f19526a = null;
                                if (str2.length() > 0 && (d7 = c1057k.d()) != null) {
                                    int intValue3 = d7.intValue();
                                    c1057k.q(intValue3, intValue3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 7:
                        a0.b0 b0Var2 = c1057k.f19448e;
                        b0Var2.f19526a = null;
                        C2836g c2836g3 = c1057k.f19450g;
                        String str3 = c2836g3.f41673b;
                        String str4 = c2836g3.f41673b;
                        if (str3.length() > 0) {
                            if (c1057k.f()) {
                                b0Var2.f19526a = null;
                                if (str4.length() > 0 && (d8 = c1057k.d()) != null) {
                                    int intValue4 = d8.intValue();
                                    c1057k.q(intValue4, intValue4);
                                    break;
                                }
                            } else {
                                b0Var2.f19526a = null;
                                if (str4.length() > 0 && (e11 = c1057k.e()) != null) {
                                    int intValue5 = e11.intValue();
                                    c1057k.q(intValue5, intValue5);
                                    break;
                                }
                            }
                        }
                        break;
                    case 8:
                        c1057k.l();
                        break;
                    case 9:
                        c1057k.j();
                        break;
                    case 10:
                        if (c1057k.f19450g.f41673b.length() > 0 && (j10 = c1057k.f19446c) != null) {
                            int g9 = c1057k.g(j10, -1);
                            c1057k.q(g9, g9);
                            break;
                        }
                        break;
                    case 11:
                        if (c1057k.f19450g.f41673b.length() > 0 && (j11 = c1057k.f19446c) != null) {
                            int g10 = c1057k.g(j11, 1);
                            c1057k.q(g10, g10);
                            break;
                        }
                        break;
                    case 12:
                        if (c1057k.f19450g.f41673b.length() > 0 && (y0Var = c1057k.f19452i) != null) {
                            int h6 = c1057k.h(y0Var, -1);
                            c1057k.q(h6, h6);
                            break;
                        }
                        break;
                    case 13:
                        if (c1057k.f19450g.f41673b.length() > 0 && (y0Var2 = c1057k.f19452i) != null) {
                            int h10 = c1057k.h(y0Var2, 1);
                            c1057k.q(h10, h10);
                            break;
                        }
                        break;
                    case 14:
                        c1057k.o();
                        break;
                    case 15:
                        c1057k.n();
                        break;
                    case 16:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (c1057k.f()) {
                                c1057k.o();
                                break;
                            } else {
                                c1057k.n();
                                break;
                            }
                        }
                        break;
                    case 17:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (c1057k.f()) {
                                c1057k.n();
                                break;
                            } else {
                                c1057k.o();
                                break;
                            }
                        }
                        break;
                    case 18:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            c1057k.q(0, 0);
                            break;
                        }
                        break;
                    case 19:
                        c1057k.f19448e.f19526a = null;
                        C2836g c2836g4 = c1057k.f19450g;
                        if (c2836g4.f41673b.length() > 0) {
                            int length = c2836g4.f41673b.length();
                            c1057k.q(length, length);
                            break;
                        }
                        break;
                    case 20:
                        List a13 = c1057k.a(new Mi.c(8));
                        if (a13 != null) {
                            o0Var.a(a13);
                            Unit unit4 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case 21:
                        List a14 = c1057k.a(new Mi.c(9));
                        if (a14 != null) {
                            o0Var.a(a14);
                            Unit unit5 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case 22:
                        List a15 = c1057k.a(new Mi.c(10));
                        if (a15 != null) {
                            o0Var.a(a15);
                            Unit unit6 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case 23:
                        List a16 = c1057k.a(new Mi.c(i12));
                        if (a16 != null) {
                            o0Var.a(a16);
                            Unit unit7 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        List a17 = c1057k.a(new Mi.c(12));
                        if (a17 != null) {
                            o0Var.a(a17);
                            Unit unit8 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        List a18 = c1057k.a(new Mi.c(13));
                        if (a18 != null) {
                            o0Var.a(a18);
                            Unit unit9 = Unit.INSTANCE;
                            break;
                        }
                        break;
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        if (o0Var.f11892e) {
                            sVar3.f50898a = o0Var.f11888a.f11770x.f11592b.f11765r.F(o0Var.f11899l);
                        } else {
                            o0Var.a(kotlin.collections.o.h(new C3645a("\n", 1)));
                        }
                        Unit unit10 = Unit.INSTANCE;
                        break;
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        if (o0Var.f11892e) {
                            sVar3.f50898a = false;
                        } else {
                            o0Var.a(kotlin.collections.o.h(new C3645a("\t", 1)));
                        }
                        Unit unit11 = Unit.INSTANCE;
                        break;
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        c1057k.f19448e.f19526a = null;
                        C2836g c2836g5 = c1057k.f19450g;
                        if (c2836g5.f41673b.length() > 0) {
                            c1057k.q(0, c2836g5.f41673b.length());
                            break;
                        }
                        break;
                    case AvailableCode.HMS_IS_SPOOF /* 29 */:
                        c1057k.i();
                        c1057k.p();
                        break;
                    case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                        c1057k.m();
                        c1057k.p();
                        break;
                    case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                        a0.b0 b0Var3 = c1057k.f19448e;
                        b0Var3.f19526a = null;
                        C2836g c2836g6 = c1057k.f19450g;
                        String str5 = c2836g6.f41673b;
                        String str6 = c2836g6.f41673b;
                        if (str5.length() > 0) {
                            if (c1057k.f()) {
                                b0Var3.f19526a = null;
                                if (str6.length() > 0 && (e12 = c1057k.e()) != null) {
                                    int intValue6 = e12.intValue();
                                    c1057k.q(intValue6, intValue6);
                                }
                            } else {
                                b0Var3.f19526a = null;
                                if (str6.length() > 0 && (d10 = c1057k.d()) != null) {
                                    int intValue7 = d10.intValue();
                                    c1057k.q(intValue7, intValue7);
                                }
                            }
                        }
                        c1057k.p();
                        break;
                    case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                        a0.b0 b0Var4 = c1057k.f19448e;
                        b0Var4.f19526a = null;
                        C2836g c2836g7 = c1057k.f19450g;
                        String str7 = c2836g7.f41673b;
                        String str8 = c2836g7.f41673b;
                        if (str7.length() > 0) {
                            if (c1057k.f()) {
                                b0Var4.f19526a = null;
                                if (str8.length() > 0 && (d11 = c1057k.d()) != null) {
                                    int intValue8 = d11.intValue();
                                    c1057k.q(intValue8, intValue8);
                                }
                            } else {
                                b0Var4.f19526a = null;
                                if (str8.length() > 0 && (e13 = c1057k.e()) != null) {
                                    int intValue9 = e13.intValue();
                                    c1057k.q(intValue9, intValue9);
                                }
                            }
                        }
                        c1057k.p();
                        break;
                    case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                        c1057k.l();
                        c1057k.p();
                        break;
                    case 34:
                        c1057k.j();
                        c1057k.p();
                        break;
                    case 35:
                        c1057k.o();
                        c1057k.p();
                        break;
                    case 36:
                        c1057k.n();
                        c1057k.p();
                        break;
                    case 37:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (c1057k.f()) {
                                c1057k.o();
                            } else {
                                c1057k.n();
                            }
                        }
                        c1057k.p();
                        break;
                    case 38:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            if (c1057k.f()) {
                                c1057k.n();
                            } else {
                                c1057k.o();
                            }
                        }
                        c1057k.p();
                        break;
                    case 39:
                        if (c1057k.f19450g.f41673b.length() > 0 && (j12 = c1057k.f19446c) != null) {
                            int g11 = c1057k.g(j12, -1);
                            c1057k.q(g11, g11);
                        }
                        c1057k.p();
                        break;
                    case 40:
                        if (c1057k.f19450g.f41673b.length() > 0 && (j13 = c1057k.f19446c) != null) {
                            int g12 = c1057k.g(j13, 1);
                            c1057k.q(g12, g12);
                        }
                        c1057k.p();
                        break;
                    case 41:
                        if (c1057k.f19450g.f41673b.length() > 0 && (y0Var3 = c1057k.f19452i) != null) {
                            int h11 = c1057k.h(y0Var3, -1);
                            c1057k.q(h11, h11);
                        }
                        c1057k.p();
                        break;
                    case 42:
                        if (c1057k.f19450g.f41673b.length() > 0 && (y0Var4 = c1057k.f19452i) != null) {
                            int h12 = c1057k.h(y0Var4, 1);
                            c1057k.q(h12, h12);
                        }
                        c1057k.p();
                        break;
                    case 43:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            c1057k.q(0, 0);
                        }
                        c1057k.p();
                        break;
                    case 44:
                        c1057k.f19448e.f19526a = null;
                        C2836g c2836g8 = c1057k.f19450g;
                        if (c2836g8.f41673b.length() > 0) {
                            int length2 = c2836g8.f41673b.length();
                            c1057k.q(length2, length2);
                        }
                        c1057k.p();
                        break;
                    case 45:
                        c1057k.f19448e.f19526a = null;
                        if (c1057k.f19450g.f41673b.length() > 0) {
                            long j21 = c1057k.f19449f;
                            int i21 = d1.L.f41646c;
                            int i22 = (int) (j21 & 4294967295L);
                            c1057k.q(i22, i22);
                            break;
                        }
                        break;
                    case 46:
                        P.D0 d03 = o0Var.f11895h;
                        if (d03 != null) {
                            d03.a(i1.w.a(c1057k.f19451h, c1057k.f19450g, c1057k.f19449f, 4));
                        }
                        P.D0 d04 = o0Var.f11895h;
                        if (d04 != null) {
                            Y.i iVar3 = d04.f11613a;
                            if (iVar3 != null && (iVar = (Y.i) iVar3.f18534a) != null) {
                                d04.f11613a = iVar;
                                d04.f11615c -= ((i1.w) iVar3.f18535b).f46637a.f41673b.length();
                                d04.f11614b = new Y.i(d04.f11614b, (i1.w) iVar3.f18535b, r11);
                                wVar = (i1.w) iVar.f18535b;
                            }
                            if (wVar != null) {
                                o0Var.f11898k.invoke(wVar);
                                Unit unit12 = Unit.INSTANCE;
                                break;
                            }
                        }
                        break;
                    case 47:
                        P.D0 d05 = o0Var.f11895h;
                        if (d05 != null) {
                            Y.i iVar4 = d05.f11614b;
                            if (iVar4 != null) {
                                d05.f11614b = (Y.i) iVar4.f18534a;
                                i1.w wVar3 = (i1.w) iVar4.f18535b;
                                d05.f11613a = new Y.i(d05.f11613a, wVar3, r11);
                                d05.f11615c = wVar3.f46637a.f41673b.length() + d05.f11615c;
                                wVar = (i1.w) iVar4.f18535b;
                            }
                            if (wVar != null) {
                                o0Var.f11898k.invoke(wVar);
                                Unit unit13 = Unit.INSTANCE;
                                break;
                            }
                        }
                        break;
                    case 48:
                    case 49:
                        Unit unit14 = Unit.INSTANCE;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            case 11:
                String str9 = (String) obj4;
                R9.q qVar2 = (R9.q) obj3;
                String str10 = (String) obj2;
                F9.i iVar5 = (F9.i) obj;
                if (iVar5 == null) {
                    return null;
                }
                List<SavedCardRowItem> list2 = iVar5.f5052i;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                for (SavedCardRowItem savedCardRowItem : list2) {
                    if (Intrinsics.areEqual(savedCardRowItem.getId(), str9)) {
                        W9.p pVar = qVar2.f13898B.f5042j;
                        savedCardRowItem = savedCardRowItem.copy((r29 & 1) != 0 ? savedCardRowItem.id : null, (r29 & 2) != 0 ? savedCardRowItem.bin : null, (r29 & 4) != 0 ? savedCardRowItem.cardImageStyles : null, (r29 & 8) != 0 ? savedCardRowItem.isDefault : false, (r29 & 16) != 0 ? savedCardRowItem.isSupported : false, (r29 & 32) != 0 ? savedCardRowItem.isExpired : false, (r29 & 64) != 0 ? savedCardRowItem.expiredLabelViewItem : null, (r29 & 128) != 0 ? savedCardRowItem.defaultLabelViewItem : null, (r29 & 256) != 0 ? savedCardRowItem.textLabelItem : null, (r29 & 512) != 0 ? savedCardRowItem.infoImageStyle : null, (r29 & 1024) != 0 ? savedCardRowItem.infoLabelItem : W9.p.a(pVar, null, Y9.d.a(pVar.f17849b, androidx.compose.runtime.d.j(str10)), 1), (r29 & 2048) != 0 ? savedCardRowItem.onClick : null, (r29 & 4096) != 0 ? savedCardRowItem.showCvvInputField : false, (r29 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? savedCardRowItem.content : null);
                    }
                    arrayList2.add(savedCardRowItem);
                }
                return F9.i.a(iVar5, "", null, false, arrayList2, 1790);
            case 12:
                Context context = (Context) obj3;
                S.g gVar = (S.g) obj2;
                E.e eVar3 = (E.e) obj;
                ?? r22 = ((S.c) obj4).f14619a;
                int size3 = ((Collection) r22).size();
                while (r11 < size3) {
                    S.b bVar = (S.b) r22.get(r11);
                    if (bVar instanceof S.d) {
                        S.d dVar3 = (S.d) bVar;
                        E.e.b(eVar3, new I.F(i14, dVar3), dVar3.f14621c == 0 ? null : new C4557b(true, -1930700965, new I.r0(i13, dVar3)), new U.l(i14, dVar3, gVar), 6);
                    } else if (bVar instanceof S.h) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            U.t.c(eVar3, context, (S.h) bVar);
                        }
                    } else if (bVar instanceof S.f) {
                        eVar3.f3608a.add(E.b.f3599a);
                    }
                    r11++;
                }
                return Unit.INSTANCE;
            case 13:
                R6.p pVar2 = (R6.p) obj4;
                Sd.a aVar = (Sd.a) obj3;
                kotlin.jvm.internal.s sVar4 = (kotlin.jvm.internal.s) obj2;
                M0.w wVar4 = (M0.w) obj;
                long j22 = wVar4.f10028c;
                C1067V c1067v = (C1067V) pVar2.f13782d;
                if (c1067v.l() && c1067v.o().f46637a.f41673b.length() != 0 && (z5 = c1067v.f19484d) != null && z5.d() != null) {
                    pVar2.C(c1067v.o(), j22, false, aVar);
                    z6 = true;
                }
                if (z6) {
                    wVar4.a();
                    sVar4.f50898a = true;
                }
                return Unit.INSTANCE;
            case 14:
                return a(obj);
            case 15:
                executeTracker$lambda$0 = InternalAdTracker.executeTracker$lambda$0((AdtechSDKSettings) obj4, (InternalAdTracker) obj3, (InternalAdTrackerType) obj2, (AdtechSDKError) obj);
                return executeTracker$lambda$0;
            case 16:
                return com.checkout.address.ui.navigation.a.a((C3553a) obj4, (CountryPickerType) obj3, (C3280a) obj2, (Country) obj);
            case 17:
                Integer num = (Integer) obj4;
                Function0 function03 = (Function0) obj3;
                Function1 function13 = (Function1) obj2;
                String input = (String) obj;
                Intrinsics.d(input, "input");
                if (num != null) {
                    input = StringsKt.d2(num.intValue(), input);
                }
                if (!Intrinsics.areEqual(input, function03.invoke())) {
                    function13.invoke(input);
                }
                return Unit.INSTANCE;
            case 18:
                c9.c cVar3 = (c9.c) obj4;
                C2876h c2876h = (C2876h) obj3;
                Function0 function04 = (Function0) obj2;
                K.h LazyColumn = (K.h) obj;
                Intrinsics.d(LazyColumn, "$this$LazyColumn");
                K.h.d(LazyColumn, AbstractC3557a.f46171a);
                K.h.d(LazyColumn, new C4557b(true, -1271804233, new C0358t(i12, cVar3)));
                List<Triple> list3 = AbstractC3561e.f46187a;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
                for (Triple triple : list3) {
                    K.h.d(LazyColumn, new C4557b(true, 711928237, new J9.q(cVar3, (C1213b) triple.f50801a, c2876h, (am.y) triple.f50802b, (am.y) triple.f50803c, 3)));
                    arrayList3.add(Unit.INSTANCE);
                }
                K.h.d(LazyColumn, new C4557b(true, -1782816392, new C3560d(cVar3, function04, c2876h)));
                return Unit.INSTANCE;
            case 19:
                dateOfBirth$lambda$8 = UserJavascriptInterfaceBase.setDateOfBirth$lambda$8((Integer) obj4, (Month) obj3, (Integer) obj2, (BrazeUser) obj);
                return dateOfBirth$lambda$8;
            case 20:
                customLocationAttribute$lambda$27 = UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$27((String) obj4, (Double) obj3, (Double) obj2, (BrazeUser) obj);
                return customLocationAttribute$lambda$27;
            case 21:
                InterfaceC4664b interfaceC4664b = ((C3765c) obj4).f47177f;
                Intrinsics.checkNotNull(interfaceC4664b);
                interfaceC4664b.c((C4044d) obj3);
                ((io.flutter.plugin.common.a) obj2).success(null);
                return Unit.INSTANCE;
            case 22:
                C4621d c4621d = (C4621d) obj4;
                C4626i c4626i = (C4626i) obj2;
                C5252J c5252j = c4621d.f54231b;
                if (c5252j.b(obj3)) {
                    throw new IllegalArgumentException(Rh.C.q("Key ", " was used multiple times ", obj3).toString());
                }
                c4621d.f54230a.remove(obj3);
                c5252j.m(obj3, c4626i);
                return new C0042k(c4621d, obj3, c4626i, i11);
            case 23:
                InterfaceC1349x interfaceC1349x = (InterfaceC1349x) obj4;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C0770n c0770n = new C0770n((C4690d) obj3, objectRef, (Function1) obj2, i11);
                interfaceC1349x.getLifecycle().a(c0770n);
                return new C0042k(interfaceC1349x, c0770n, objectRef, i13);
            default:
                DiComponent diComponent2 = (DiComponent) obj4;
                AbstractC4845c viewModel2 = (AbstractC4845c) obj;
                Intrinsics.d(viewModel2, "$this$viewModel");
                InterfaceC5406c challengeRepository = diComponent2.challengeRepository();
                G9.b Q7 = K0.c.Q(diComponent2.styleProvider());
                Q7.f5684j.f17849b.f18696a.setValue(((InterfaceC3475b0) obj2).getValue());
                Unit unit15 = Unit.INSTANCE;
                return new C5092c(challengeRepository, (InterfaceC5404a) obj3, Q7);
        }
    }

    public /* synthetic */ C0124a(InterfaceC3475b0 interfaceC3475b0, ArrayList arrayList, List list, boolean z5) {
        this.f1105a = 5;
        this.f1106b = interfaceC3475b0;
        this.f1107c = arrayList;
        this.f1108d = list;
    }

    public /* synthetic */ C0124a(Object obj, Object obj2, Object obj3, int i10) {
        this.f1105a = i10;
        this.f1106b = obj;
        this.f1107c = obj2;
        this.f1108d = obj3;
    }

    public /* synthetic */ C0124a(kotlin.jvm.internal.s sVar, C2834e c2834e, d1.E e10) {
        this.f1105a = 8;
        this.f1108d = sVar;
        this.f1106b = c2834e;
        this.f1107c = e10;
    }
}
