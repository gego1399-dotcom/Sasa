package ci;

import A0.C0076u;
import com.deliveryhero.adtechsdk.data.repository.FriendlyObstructionRepositoryImpl;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController;
import com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d1.C2834e;
import d1.C2836g;
import d1.C2841l;
import d1.InterfaceC2831b;
import dm.C3074a;
import java.util.ArrayList;
import java.util.List;
import k1.C4000a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.C4464a;
import o1.C4475l;
import org.w3c.dom.Node;
import z0.C5364b;

/* loaded from: classes4.dex */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24013a;

    public /* synthetic */ r(int i10) {
        this.f24013a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean removeAllGlobal$lambda$1;
        boolean all$lambda$2;
        Unit sendEventToFlutter$lambda$0;
        Unit _init_$lambda$0;
        d1.E e10 = null;
        r5 = null;
        d1.K k10 = null;
        e10 = null;
        int i10 = 0;
        switch (this.f24013a) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Unit.INSTANCE;
            case 3:
                return Unit.INSTANCE;
            case 4:
                return Unit.INSTANCE;
            case 5:
                return Unit.INSTANCE;
            case 6:
                return Unit.INSTANCE;
            case 7:
                return Unit.INSTANCE;
            case 8:
                return Unit.INSTANCE;
            case 9:
                C3074a it = (C3074a) obj;
                Intrinsics.d(it, "it");
                String nodeName = ((Node) it.f29522b).getNodeName();
                Intrinsics.c(nodeName, "getNodeName(...)");
                return Boolean.valueOf(Intrinsics.areEqual(nodeName, "item"));
            case 10:
                removeAllGlobal$lambda$1 = FriendlyObstructionRepositoryImpl.removeAllGlobal$lambda$1((FriendlyObstruction) obj);
                return Boolean.valueOf(removeAllGlobal$lambda$1);
            case 11:
                all$lambda$2 = FriendlyObstructionRepositoryImpl.getAll$lambda$2((FriendlyObstruction) obj);
                return Boolean.valueOf(all$lambda$2);
            case 12:
                sendEventToFlutter$lambda$0 = AdPlayerController.sendEventToFlutter$lambda$0((Result) obj);
                return sendEventToFlutter$lambda$0;
            case 13:
                _init_$lambda$0 = SerialCoroutineWorker._init_$lambda$0((Throwable) obj);
                return _init_$lambda$0;
            case 14:
                return Boolean.valueOf(!(((InterfaceC2831b) obj) instanceof d1.s));
            case 15:
                d1.p pVar = (d1.p) obj;
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(pVar.f41700b);
                sb2.append(", ");
                return j0.f.j(sb2, pVar.f41701c, ')');
            case 16:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Function1 function1 = (Function1) d1.C.f41590h.f31783b;
                Boolean bool = Boolean.FALSE;
                d1.E e11 = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : (d1.E) function1.invoke(obj2);
                Object obj3 = list.get(1);
                d1.E e12 = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : (d1.E) function1.invoke(obj3);
                Object obj4 = list.get(2);
                d1.E e13 = (Intrinsics.areEqual(obj4, bool) || obj4 == null) ? null : (d1.E) function1.invoke(obj4);
                Object obj5 = list.get(3);
                if (!Intrinsics.areEqual(obj5, bool) && obj5 != null) {
                    e10 = (d1.E) function1.invoke(obj5);
                }
                return new d1.K(e11, e12, e13, e10);
            case 17:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (Intrinsics.areEqual(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((Function1) d1.C.f41583a.f31783b).invoke(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                Intrinsics.checkNotNull(str);
                return new C2836g(list3, str);
            case 18:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C4475l(((Integer) obj).intValue());
            case 19:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list4 = (List) obj;
                return new o1.p(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 20:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                q1.x[] xVarArr = q1.v.f54263b;
                Function1 function12 = d1.C.f41597q.f41582b;
                Boolean bool2 = Boolean.FALSE;
                Intrinsics.areEqual(obj8, bool2);
                q1.v vVar = obj8 != null ? (q1.v) function12.invoke(obj8) : null;
                Intrinsics.checkNotNull(vVar);
                long j10 = vVar.f54265a;
                Object obj9 = list5.get(1);
                Intrinsics.areEqual(obj9, bool2);
                q1.v vVar2 = obj9 != null ? (q1.v) function12.invoke(obj9) : null;
                Intrinsics.checkNotNull(vVar2);
                return new o1.q(j10, vVar2.f54265a);
            case 21:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Int");
                return new h1.s(((Integer) obj).intValue());
            case 22:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Float");
                return new C4464a(((Float) obj).floatValue());
            case 23:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                Intrinsics.checkNotNull(num);
                int intValue = num.intValue();
                Object obj11 = list6.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                Intrinsics.checkNotNull(num2);
                return new d1.L(d1.D.b(intValue, num2.intValue()));
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                int i11 = C0076u.f327i;
                Boolean bool3 = Boolean.FALSE;
                Intrinsics.areEqual(obj12, bool3);
                C0076u c0076u = obj12 != null ? Intrinsics.areEqual(obj12, Boolean.FALSE) ? new C0076u(C0076u.f326h) : new C0076u(A0.M.c(((Integer) obj12).intValue())) : null;
                Intrinsics.checkNotNull(c0076u);
                long j11 = c0076u.f328a;
                Object obj13 = list7.get(1);
                d1.B b7 = d1.C.f41598r;
                Intrinsics.areEqual(obj13, bool3);
                C5364b c5364b = obj13 != null ? (C5364b) b7.f41582b.invoke(obj13) : null;
                Intrinsics.checkNotNull(c5364b);
                long j12 = c5364b.f58658a;
                Object obj14 = list7.get(2);
                Float f6 = obj14 != null ? (Float) obj14 : null;
                Intrinsics.checkNotNull(f6);
                return new A0.P(j11, j12, f6.floatValue());
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                    return new q1.v(q1.v.f54264c);
                }
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                Float f10 = obj15 != null ? (Float) obj15 : null;
                Intrinsics.checkNotNull(f10);
                float floatValue = f10.floatValue();
                Object obj16 = list8.get(1);
                q1.x xVar = obj16 != null ? (q1.x) obj16 : null;
                Intrinsics.checkNotNull(xVar);
                return new q1.v(q1.w.l(floatValue, xVar.f54266a));
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list9 = (List) obj;
                Object obj17 = list9.get(0);
                String str2 = obj17 != null ? (String) obj17 : null;
                Intrinsics.checkNotNull(str2);
                Object obj18 = list9.get(1);
                I7 i72 = d1.C.f41591i;
                if (!Intrinsics.areEqual(obj18, Boolean.FALSE) && obj18 != null) {
                    k10 = (d1.K) ((Function1) i72.f31783b).invoke(obj18);
                }
                return new C2841l(str2, k10);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                    return new C5364b(9205357640488583168L);
                }
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj19 = list10.get(0);
                Float f11 = obj19 != null ? (Float) obj19 : null;
                Intrinsics.checkNotNull(f11);
                float floatValue2 = f11.floatValue();
                Object obj20 = list10.get(1);
                Intrinsics.checkNotNull(obj20 != null ? (Float) obj20 : null);
                return new C5364b((Float.floatToRawIntBits(floatValue2) << 32) | (Float.floatToRawIntBits(r5.floatValue()) & 4294967295L));
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list11 = (List) obj;
                ArrayList arrayList = new ArrayList(list11.size());
                int size = list11.size();
                while (i10 < size) {
                    Object obj21 = list11.get(i10);
                    C4000a c4000a = (Intrinsics.areEqual(obj21, Boolean.FALSE) || obj21 == null) ? null : (C4000a) ((Function1) d1.C.f41600t.f31783b).invoke(obj21);
                    Intrinsics.checkNotNull(c4000a);
                    arrayList.add(c4000a);
                    i10++;
                }
                return new k1.b(arrayList);
            default:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size2 = list12.size();
                while (i10 < size2) {
                    Object obj22 = list12.get(i10);
                    C2834e c2834e = (Intrinsics.areEqual(obj22, Boolean.FALSE) || obj22 == null) ? null : (C2834e) ((Function1) d1.C.f41584b.f31783b).invoke(obj22);
                    Intrinsics.checkNotNull(c2834e);
                    arrayList2.add(c2834e);
                    i10++;
                }
                return arrayList2;
        }
    }
}
