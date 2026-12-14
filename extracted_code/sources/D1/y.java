package d1;

import A.AbstractC0032a;
import A0.C0076u;
import A0.P;
import Rj.InterfaceC0848d;
import a1.InterfaceC1098A;
import android.content.res.Resources;
import android.util.Log;
import com.checkout.address.model.State;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h1.AbstractC3530i;
import java.io.File;
import java.util.List;
import java.util.Locale;
import k1.C4000a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.C4464a;
import o1.C4467d;
import o1.C4468e;
import o1.C4469f;
import o1.C4470g;
import o1.C4471h;
import o1.C4472i;
import o1.C4474k;
import o1.C4475l;
import q1.C4636h;

/* loaded from: classes3.dex */
public final /* synthetic */ class y implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41726a;

    public /* synthetic */ y(int i10) {
        this.f41726a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r15 = null;
        P p10 = null;
        r15 = null;
        o1.s sVar = null;
        r15 = null;
        K k10 = null;
        r15 = null;
        C2840k c2840k = null;
        r15 = null;
        C2841l c2841l = null;
        r15 = null;
        N n = null;
        r15 = null;
        O o3 = null;
        r15 = null;
        E e10 = null;
        r15 = null;
        s sVar2 = null;
        switch (this.f41726a) {
            case 0:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                k1.c.f50310a.getClass();
                Locale forLanguageTag = Locale.forLanguageTag(str);
                if (Intrinsics.areEqual(forLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new C4000a(forLanguageTag);
            case 1:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C4469f c4469f = obj2 != null ? (C4469f) obj2 : null;
                Intrinsics.checkNotNull(c4469f);
                float f6 = c4469f.f53330a;
                Object obj3 = list.get(1);
                C4471h c4471h = obj3 != null ? (C4471h) obj3 : null;
                Intrinsics.checkNotNull(c4471h);
                int i10 = c4471h.f53331a;
                Object obj4 = list.get(2);
                C4470g c4470g = obj4 != null ? (C4470g) obj4 : null;
                Intrinsics.checkNotNull(c4470g);
                c4470g.getClass();
                return new C4472i(f6, i10);
            case 2:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list2 = (List) obj;
                Object obj5 = list2.get(0);
                EnumC2838i enumC2838i = obj5 != null ? (EnumC2838i) obj5 : null;
                Intrinsics.checkNotNull(enumC2838i);
                Object obj6 = list2.get(2);
                Integer num = obj6 != null ? (Integer) obj6 : null;
                Intrinsics.checkNotNull(num);
                int intValue = num.intValue();
                Object obj7 = list2.get(3);
                Integer num2 = obj7 != null ? (Integer) obj7 : null;
                Intrinsics.checkNotNull(num2);
                int intValue2 = num2.intValue();
                Object obj8 = list2.get(4);
                String str2 = obj8 != null ? (String) obj8 : null;
                Intrinsics.checkNotNull(str2);
                switch (enumC2838i.ordinal()) {
                    case 0:
                        Object obj9 = list2.get(1);
                        I7 i72 = C.f41589g;
                        if (!Intrinsics.areEqual(obj9, Boolean.FALSE) && obj9 != null) {
                            sVar2 = (s) ((Function1) i72.f31783b).invoke(obj9);
                        }
                        Intrinsics.checkNotNull(sVar2);
                        return new C2834e(sVar2, intValue, intValue2, str2);
                    case 1:
                        Object obj10 = list2.get(1);
                        I7 i73 = C.f41590h;
                        if (!Intrinsics.areEqual(obj10, Boolean.FALSE) && obj10 != null) {
                            e10 = (E) ((Function1) i73.f31783b).invoke(obj10);
                        }
                        Intrinsics.checkNotNull(e10);
                        return new C2834e(e10, intValue, intValue2, str2);
                    case 2:
                        Object obj11 = list2.get(1);
                        I7 i74 = C.f41585c;
                        if (!Intrinsics.areEqual(obj11, Boolean.FALSE) && obj11 != null) {
                            o3 = (O) ((Function1) i74.f31783b).invoke(obj11);
                        }
                        Intrinsics.checkNotNull(o3);
                        return new C2834e(o3, intValue, intValue2, str2);
                    case 3:
                        Object obj12 = list2.get(1);
                        I7 i75 = C.f41586d;
                        if (!Intrinsics.areEqual(obj12, Boolean.FALSE) && obj12 != null) {
                            n = (N) ((Function1) i75.f31783b).invoke(obj12);
                        }
                        Intrinsics.checkNotNull(n);
                        return new C2834e(n, intValue, intValue2, str2);
                    case 4:
                        Object obj13 = list2.get(1);
                        I7 i76 = C.f41587e;
                        if (!Intrinsics.areEqual(obj13, Boolean.FALSE) && obj13 != null) {
                            c2841l = (C2841l) ((Function1) i76.f31783b).invoke(obj13);
                        }
                        Intrinsics.checkNotNull(c2841l);
                        return new C2834e(c2841l, intValue, intValue2, str2);
                    case 5:
                        Object obj14 = list2.get(1);
                        I7 i77 = C.f41588f;
                        if (!Intrinsics.areEqual(obj14, Boolean.FALSE) && obj14 != null) {
                            c2840k = (C2840k) ((Function1) i77.f31783b).invoke(obj14);
                        }
                        Intrinsics.checkNotNull(c2840k);
                        return new C2834e(c2840k, intValue, intValue2, str2);
                    case 6:
                        Object obj15 = list2.get(1);
                        String str3 = obj15 != null ? (String) obj15 : null;
                        Intrinsics.checkNotNull(str3);
                        return new C2834e(new G(str3), intValue, intValue2, str2);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 3:
                String str4 = obj != null ? (String) obj : null;
                Intrinsics.checkNotNull(str4);
                return new O(str4);
            case 4:
                String str5 = obj != null ? (String) obj : null;
                Intrinsics.checkNotNull(str5);
                return new N(str5);
            case 5:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj16 = list3.get(0);
                String str6 = obj16 != null ? (String) obj16 : null;
                Intrinsics.checkNotNull(str6);
                Object obj17 = list3.get(1);
                I7 i78 = C.f41591i;
                if (!Intrinsics.areEqual(obj17, Boolean.FALSE) && obj17 != null) {
                    k10 = (K) ((Function1) i78.f31783b).invoke(obj17);
                }
                return new C2840k(str6, k10);
            case 6:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list4 = (List) obj;
                Object obj18 = list4.get(0);
                C4474k c4474k = obj18 != null ? (C4474k) obj18 : null;
                Intrinsics.checkNotNull(c4474k);
                int i11 = c4474k.f53338a;
                Object obj19 = list4.get(1);
                o1.m mVar = obj19 != null ? (o1.m) obj19 : null;
                Intrinsics.checkNotNull(mVar);
                int i12 = mVar.f53343a;
                Object obj20 = list4.get(2);
                q1.x[] xVarArr = q1.v.f54263b;
                B b7 = C.f41597q;
                Boolean bool = Boolean.FALSE;
                Intrinsics.areEqual(obj20, bool);
                q1.v vVar = obj20 != null ? (q1.v) b7.f41582b.invoke(obj20) : null;
                Intrinsics.checkNotNull(vVar);
                long j10 = vVar.f54265a;
                Object obj21 = list4.get(3);
                o1.q qVar = o1.q.f53348c;
                o1.q qVar2 = (Intrinsics.areEqual(obj21, bool) || obj21 == null) ? null : (o1.q) ((Function1) C.f41594l.f31783b).invoke(obj21);
                Object obj22 = list4.get(4);
                u uVar = (Intrinsics.areEqual(obj22, bool) || obj22 == null) ? null : (u) ((Function1) D.f41601a.f31783b).invoke(obj22);
                Object obj23 = list4.get(5);
                C4472i c4472i = C4472i.f53332c;
                C4472i c4472i2 = (Intrinsics.areEqual(obj23, bool) || obj23 == null) ? null : (C4472i) ((Function1) C.u.f31783b).invoke(obj23);
                Object obj24 = list4.get(6);
                C4468e c4468e = (Intrinsics.areEqual(obj24, bool) || obj24 == null) ? null : (C4468e) ((Function1) D.f41602b.f31783b).invoke(obj24);
                Intrinsics.checkNotNull(c4468e);
                int i13 = c4468e.f53326a;
                Object obj25 = list4.get(7);
                C4467d c4467d = obj25 != null ? (C4467d) obj25 : null;
                Intrinsics.checkNotNull(c4467d);
                int i14 = c4467d.f53323a;
                Object obj26 = list4.get(8);
                boolean areEqual = Intrinsics.areEqual(obj26, bool);
                I7 i79 = D.f41603c;
                if (!areEqual && obj26 != null) {
                    sVar = (o1.s) ((Function1) i79.f31783b).invoke(obj26);
                }
                return new s(i11, i12, j10, qVar2, uVar, c4472i2, i13, i14, sVar);
            case 7:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list5 = (List) obj;
                Object obj27 = list5.get(0);
                int i15 = C0076u.f327i;
                Boolean bool2 = Boolean.FALSE;
                Intrinsics.areEqual(obj27, bool2);
                C0076u c0076u = obj27 != null ? Intrinsics.areEqual(obj27, bool2) ? new C0076u(C0076u.f326h) : new C0076u(A0.M.c(((Integer) obj27).intValue())) : null;
                Intrinsics.checkNotNull(c0076u);
                long j11 = c0076u.f328a;
                Object obj28 = list5.get(1);
                q1.x[] xVarArr2 = q1.v.f54263b;
                Function1 function1 = C.f41597q.f41582b;
                Intrinsics.areEqual(obj28, bool2);
                q1.v vVar2 = obj28 != null ? (q1.v) function1.invoke(obj28) : null;
                Intrinsics.checkNotNull(vVar2);
                long j12 = vVar2.f54265a;
                Object obj29 = list5.get(2);
                h1.s sVar3 = h1.s.f46062b;
                h1.s sVar4 = (Intrinsics.areEqual(obj29, bool2) || obj29 == null) ? null : (h1.s) ((Function1) C.m.f31783b).invoke(obj29);
                Object obj30 = list5.get(3);
                h1.o oVar = obj30 != null ? (h1.o) obj30 : null;
                Object obj31 = list5.get(4);
                h1.p pVar = obj31 != null ? (h1.p) obj31 : null;
                Object obj32 = list5.get(6);
                String str7 = obj32 != null ? (String) obj32 : null;
                Object obj33 = list5.get(7);
                Intrinsics.areEqual(obj33, bool2);
                q1.v vVar3 = obj33 != null ? (q1.v) function1.invoke(obj33) : null;
                Intrinsics.checkNotNull(vVar3);
                long j13 = vVar3.f54265a;
                Object obj34 = list5.get(8);
                C4464a c4464a = (Intrinsics.areEqual(obj34, bool2) || obj34 == null) ? null : (C4464a) ((Function1) C.n.f31783b).invoke(obj34);
                Object obj35 = list5.get(9);
                o1.p pVar2 = (Intrinsics.areEqual(obj35, bool2) || obj35 == null) ? null : (o1.p) ((Function1) C.f41593k.f31783b).invoke(obj35);
                Object obj36 = list5.get(10);
                k1.b bVar = k1.b.f50307c;
                k1.b bVar2 = (Intrinsics.areEqual(obj36, bool2) || obj36 == null) ? null : (k1.b) ((Function1) C.f41599s.f31783b).invoke(obj36);
                Object obj37 = list5.get(11);
                Intrinsics.areEqual(obj37, bool2);
                C0076u c0076u2 = obj37 != null ? Intrinsics.areEqual(obj37, bool2) ? new C0076u(C0076u.f326h) : new C0076u(A0.M.c(((Integer) obj37).intValue())) : null;
                Intrinsics.checkNotNull(c0076u2);
                long j14 = c0076u2.f328a;
                Object obj38 = list5.get(12);
                C4475l c4475l = (Intrinsics.areEqual(obj38, bool2) || obj38 == null) ? null : (C4475l) ((Function1) C.f41592j.f31783b).invoke(obj38);
                Object obj39 = list5.get(13);
                P p11 = P.f264d;
                I7 i710 = C.f41595o;
                if (!Intrinsics.areEqual(obj39, bool2) && obj39 != null) {
                    p10 = (P) ((Function1) i710.f31783b).invoke(obj39);
                }
                return new E(j11, j12, sVar4, oVar, pVar, (AbstractC3530i) null, str7, j13, c4464a, pVar2, bVar2, j14, c4475l, p10, 49184);
            case 8:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj40 = list6.get(0);
                Boolean bool3 = obj40 != null ? (Boolean) obj40 : null;
                Intrinsics.checkNotNull(bool3);
                boolean booleanValue = bool3.booleanValue();
                Object obj41 = list6.get(1);
                C2839j c2839j = obj41 != null ? (C2839j) obj41 : null;
                Intrinsics.checkNotNull(c2839j);
                c2839j.getClass();
                return new u(booleanValue);
            case 9:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C4468e(((Integer) obj).intValue());
            case 10:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list7 = (List) obj;
                Object obj42 = list7.get(0);
                o1.r rVar = obj42 != null ? (o1.r) obj42 : null;
                Intrinsics.checkNotNull(rVar);
                int i16 = rVar.f53351a;
                Object obj43 = list7.get(1);
                Boolean bool4 = obj43 != null ? (Boolean) obj43 : null;
                Intrinsics.checkNotNull(bool4);
                return new o1.s(i16, bool4.booleanValue());
            case 11:
                Resources resources = (Resources) obj;
                Intrinsics.d(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 12:
                return "  at " + ((StackTraceElement) obj);
            case 13:
                return Unit.INSTANCE;
            case 14:
                InterfaceC0848d it = (InterfaceC0848d) obj;
                Intrinsics.d(it, "it");
                return qm.a.a(it);
            case 15:
                return com.braze.triggers.managers.a.a((File) obj);
            case 16:
                InterfaceC1098A semantics = (InterfaceC1098A) obj;
                Intrinsics.d(semantics, "$this$semantics");
                a1.y.a(semantics);
                return Unit.INSTANCE;
            case 17:
                InterfaceC1098A semantics2 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics2, "$this$semantics");
                a1.y.a(semantics2);
                return Unit.INSTANCE;
            case 18:
                InterfaceC1098A semantics3 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics3, "$this$semantics");
                a1.y.a(semantics3);
                return Unit.INSTANCE;
            case 19:
                B.P keyframes = (B.P) obj;
                Intrinsics.d(keyframes, "$this$keyframes");
                keyframes.f1060a = 1000;
                return Unit.INSTANCE;
            case 20:
                throw AbstractC0032a.d(obj);
            case 21:
                InterfaceC1098A semantics4 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics4, "$this$semantics");
                a1.y.a(semantics4);
                return Unit.INSTANCE;
            case 22:
                Intrinsics.d((String) obj, "it");
                return Unit.INSTANCE;
            case 23:
                InterfaceC1098A semantics5 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics5, "$this$semantics");
                a1.y.a(semantics5);
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                String line = (String) obj;
                Intrinsics.d(line, "line");
                return line;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                InterfaceC1098A semantics6 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics6, "$this$semantics");
                a1.y.a(semantics6);
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                InterfaceC1098A semantics7 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics7, "$this$semantics");
                a1.y.a(semantics7);
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                State it2 = (State) obj;
                Intrinsics.d(it2, "it");
                return j0.f.h(it2.getCode(), it2.getDisplayName());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                InterfaceC1098A semantics8 = (InterfaceC1098A) obj;
                Intrinsics.d(semantics8, "$this$semantics");
                a1.y.a(semantics8);
                return Unit.INSTANCE;
            default:
                return null;
        }
    }

    public /* synthetic */ y(C4636h c4636h) {
        this.f41726a = 20;
    }
}
