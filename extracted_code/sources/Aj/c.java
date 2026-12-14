package Aj;

import A0.C0076u;
import A0.P;
import D.x0;
import F.EnumC0338i0;
import Fi.v;
import K.s;
import L.G;
import P.w0;
import b9.EnumC1486F;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import d1.B;
import d1.C;
import d1.C2834e;
import d1.C2836g;
import d1.C2841l;
import d1.L;
import f9.C3285e;
import h0.C3474b;
import h0.H0;
import h0.InterfaceC3500o;
import i9.C3710e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import lm.C4179a;
import o1.C4464a;
import o1.C4475l;
import o1.p;
import o1.q;
import q0.C4619b;
import q1.t;
import z0.C5364b;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f835a;

    public /* synthetic */ c(int i10) {
        this.f835a = 19;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f835a) {
            case 0:
                String acc = (String) obj;
                i element = (i) obj2;
                Intrinsics.d(acc, "acc");
                Intrinsics.d(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 1:
                return Integer.valueOf(((x0) obj2).f());
            case 2:
                CharSequence s6 = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                Intrinsics.d(s6, "s");
                return Character.valueOf(s6.charAt(intValue));
            case 3:
                v m = (v) obj;
                int intValue2 = ((Integer) obj2).intValue();
                Intrinsics.d(m, "m");
                return Character.valueOf(m.f5248a.charAt(intValue2));
            case 4:
                return Integer.valueOf(Math.round((1 + (((t) obj2) != t.f54259a ? (-1.0f) * (-1) : -1.0f)) * (((Integer) obj).intValue() / 2.0f)));
            case 5:
                t tVar = (t) obj2;
                float intValue3 = (((Integer) obj).intValue() + 0) / 2.0f;
                t tVar2 = t.f54259a;
                float f6 = BitmapDescriptorFactory.HUE_RED;
                if (tVar != tVar2) {
                    f6 = BitmapDescriptorFactory.HUE_RED * (-1);
                }
                return Integer.valueOf(Math.round((1 + f6) * intValue3));
            case 6:
                s sVar = (s) obj2;
                return CollectionsKt.listOf(Integer.valueOf(sVar.f8751e.i()), Integer.valueOf(sVar.f8751e.j()));
            case 7:
                Map e10 = ((G) obj2).e();
                if (e10.isEmpty()) {
                    return null;
                }
                return e10;
            case 8:
                w0 w0Var = (w0) obj2;
                return CollectionsKt.listOf(Float.valueOf(w0Var.a()), Boolean.valueOf(((EnumC0338i0) ((H0) w0Var.f11982f).getValue()) == EnumC0338i0.f4684a));
            case 9:
                pm.a factory = (pm.a) obj;
                C4179a it = (C4179a) obj2;
                Intrinsics.d(factory, "$this$factory");
                Intrinsics.d(it, "it");
                x xVar = w.f50902a;
                return new e9.b((T8.b) factory.a(xVar.b(T8.b.class), null), (T8.a) factory.a(xVar.b(T8.a.class), null));
            case 10:
                pm.a factory2 = (pm.a) obj;
                C4179a it2 = (C4179a) obj2;
                Intrinsics.d(factory2, "$this$factory");
                Intrinsics.d(it2, "it");
                x xVar2 = w.f50902a;
                return new C3285e((T8.a) factory2.a(xVar2.b(T8.a.class), null), (U8.b) factory2.a(xVar2.b(U8.b.class), null), (T8.b) factory2.a(xVar2.b(T8.b.class), null));
            case 11:
                pm.a factory3 = (pm.a) obj;
                C4179a it3 = (C4179a) obj2;
                Intrinsics.d(factory3, "$this$factory");
                Intrinsics.d(it3, "it");
                x xVar3 = w.f50902a;
                return new C3710e((T8.b) factory3.a(xVar3.b(T8.b.class), null), (U8.f) factory3.a(xVar3.b(U8.f.class), null), (T8.a) factory3.a(xVar3.b(T8.a.class), null), (U8.b) factory3.a(xVar3.b(U8.b.class), null), (Function1) factory3.a(xVar3.b(Function1.class), V8.a.f16903d), (Y8.b) factory3.a(xVar3.b(Y8.b.class), null));
            case 12:
                pm.a single = (pm.a) obj;
                C4179a it4 = (C4179a) obj2;
                Intrinsics.d(single, "$this$single");
                Intrinsics.d(it4, "it");
                return new S8.a((EnumC1486F) single.a(w.f50902a.b(EnumC1486F.class), null));
            case 13:
                pm.a single2 = (pm.a) obj;
                C4179a it5 = (C4179a) obj2;
                Intrinsics.d(single2, "$this$single");
                Intrinsics.d(it5, "it");
                x xVar4 = w.f50902a;
                return new S8.b((String) single2.a(xVar4.b(String.class), V8.a.f16901b), (String) single2.a(xVar4.b(String.class), V8.a.f16902c), (S8.a) single2.a(xVar4.b(S8.a.class), null));
            case 14:
                pm.a single3 = (pm.a) obj;
                C4179a it6 = (C4179a) obj2;
                Intrinsics.d(single3, "$this$single");
                Intrinsics.d(it6, "it");
                x xVar5 = w.f50902a;
                return new T8.f((S8.b) single3.a(xVar5.b(S8.b.class), null), (EnumC1486F) single3.a(xVar5.b(EnumC1486F.class), null));
            case 15:
                pm.a single4 = (pm.a) obj;
                C4179a it7 = (C4179a) obj2;
                Intrinsics.d(single4, "$this$single");
                Intrinsics.d(it7, "it");
                x xVar6 = w.f50902a;
                return new U8.d((T8.f) single4.a(xVar6.b(T8.f.class), null), (T8.b) single4.a(xVar6.b(T8.b.class), null), (T8.a) single4.a(xVar6.b(T8.a.class), null), (Y8.b) single4.a(xVar6.b(Y8.b.class), null));
            case 16:
                pm.a single5 = (pm.a) obj;
                C4179a it8 = (C4179a) obj2;
                Intrinsics.d(single5, "$this$single");
                Intrinsics.d(it8, "it");
                x xVar7 = w.f50902a;
                return new U8.b((T8.f) single5.a(xVar7.b(T8.f.class), null), (String) single5.a(xVar7.b(String.class), V8.a.f16900a), (Y8.b) single5.a(xVar7.b(Y8.b.class), null));
            case 17:
                pm.a single6 = (pm.a) obj;
                C4179a it9 = (C4179a) obj2;
                Intrinsics.d(single6, "$this$single");
                Intrinsics.d(it9, "it");
                x xVar8 = w.f50902a;
                return new U8.f((T8.f) single6.a(xVar8.b(T8.f.class), null), (Y8.b) single6.a(xVar8.b(Y8.b.class), null));
            case 18:
                C4179a it10 = (C4179a) obj2;
                Intrinsics.d((pm.a) obj, "$this$single");
                Intrinsics.d(it10, "it");
                return new T8.b();
            case 19:
                ((Integer) obj2).getClass();
                Cm.l.f((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 20:
                C2836g c2836g = (C2836g) obj2;
                return CollectionsKt.z(c2836g.f41673b, C.a(c2836g.f41672a, C.f41583a, (C4619b) obj));
            case 21:
                return Integer.valueOf(((C4475l) obj2).f53342a);
            case 22:
                p pVar = (p) obj2;
                return CollectionsKt.z(Float.valueOf(pVar.f53346a), Float.valueOf(pVar.f53347b));
            case 23:
                C4619b c4619b = (C4619b) obj;
                q qVar = (q) obj2;
                q1.v vVar = new q1.v(qVar.f53349a);
                B b7 = C.f41597q;
                return CollectionsKt.z(C.a(vVar, b7, c4619b), C.a(new q1.v(qVar.f53350b), b7, c4619b));
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return Integer.valueOf(((h1.s) obj2).f46071a);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                C2841l c2841l = (C2841l) obj2;
                return CollectionsKt.z(c2841l.f41687a, C.a(c2841l.f41688b, C.f41591i, (C4619b) obj));
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return Float.valueOf(((C4464a) obj2).f53319a);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                C4619b c4619b2 = (C4619b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(C.a((C2834e) list.get(i10), C.f41584b, c4619b2));
                }
                return arrayList;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                L l10 = (L) obj2;
                return CollectionsKt.z(Integer.valueOf((int) (l10.f41647a >> 32)), Integer.valueOf((int) (l10.f41647a & 4294967295L)));
            default:
                C4619b c4619b3 = (C4619b) obj;
                P p10 = (P) obj2;
                return CollectionsKt.z(C.a(new C0076u(p10.f265a), C.f41596p, c4619b3), C.a(new C5364b(p10.f266b), C.f41598r, c4619b3), Float.valueOf(p10.f267c));
        }
    }

    public /* synthetic */ c(int i10, byte b7) {
        this.f835a = i10;
    }
}
