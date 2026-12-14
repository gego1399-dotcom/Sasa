package Pa;

import A2.k;
import Id.e;
import Na.C0622s;
import Na.EnumC0621q;
import Na.InterfaceC0620p;
import Na.M;
import P4.y;
import Rd.A0;
import Rd.U0;
import Rh.C;
import Rh.J;
import Va.j;
import Yd.h;
import ai.i;
import ai.m;
import ai.q;
import ai.t;
import android.app.ApplicationExitInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseRegistrar;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import gb.f;
import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s;
import nc.C4415t;
import org.json.JSONException;
import org.json.JSONObject;
import tc.C4881q;
import xe.C5200d;
import ya.E;
import ya.o;
import ya.v;
import ya.w;
import ya.x;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC0620p, f, e, Sh.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12436a;

    public /* synthetic */ d(int i10) {
        this.f12436a = i10;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    private final void j(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object obj2 = ((List) obj).get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Xh.c cVar = new Xh.c(j10, 16);
        try {
            m.b(bVar).i();
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void k(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj3).longValue();
        Xh.c cVar = new Xh.c(j10, 11);
        try {
            m.b(bVar).l(longValue);
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void l(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        int i10 = 1;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        Xh.c cVar = new Xh.c(j10, 26);
        try {
            h b7 = m.b(bVar);
            if (!booleanValue) {
                i10 = 5;
            }
            b7.k(i10);
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void m(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj3;
        Object obj4 = list.get(2);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj4).longValue();
        Xh.c cVar = new Xh.c(j10, 23);
        try {
            m.b(bVar).n((int) longValue, str);
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void n(java.lang.Object r4, Rh.J r5) {
        /*
            r3 = this;
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.b(r4, r0)
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r1 = "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp"
            kotlin.jvm.internal.Intrinsics.b(r0, r1)
            ai.b r0 = (ai.b) r0
            r1 = 1
            java.lang.Object r4 = r4.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            Xh.c r1 = new Xh.c
            r2 = 15
            r1.<init>(r5, r2)
            Yd.h r5 = ai.m.b(r0)     // Catch: java.lang.Exception -> L33
            if (r4 == 0) goto L35
            int r0 = r4.length()     // Catch: java.lang.Exception -> L33
            if (r0 != 0) goto L2e
            goto L35
        L2e:
            Yd.f r4 = r5.f(r4)     // Catch: java.lang.Exception -> L33
            goto L39
        L33:
            r4 = move-exception
            goto L55
        L35:
            Yd.f r4 = r5.e()     // Catch: java.lang.Exception -> L33
        L39:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Exception -> L33
            ai.d r5 = new ai.d     // Catch: java.lang.Exception -> L33
            java.lang.String r4 = r4.X()     // Catch: java.lang.Exception -> L33
            if (r4 != 0) goto L46
            java.lang.String r4 = "/"
        L46:
            r5.<init>(r4)     // Catch: java.lang.Exception -> L33
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r5)     // Catch: java.lang.Exception -> L33
            kotlin.Result r4 = kotlin.Result.m65boximpl(r4)     // Catch: java.lang.Exception -> L33
            r1.invoke(r4)     // Catch: java.lang.Exception -> L33
            return
        L55:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)
            kotlin.Result r4 = kotlin.Result.m65boximpl(r4)
            r1.invoke(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Pa.d.n(java.lang.Object, Rh.J):void");
    }

    private final void o(Object obj, J j10) {
        Serializable obj2;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj3 = list.get(0);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj3;
        Object obj4 = list.get(1);
        Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabaseReferenceRequest");
        ai.e eVar = (ai.e) obj4;
        Xh.c cVar = new Xh.c(j10, 10);
        try {
            Yd.f f6 = m.b(bVar).f(eVar.a());
            Object b7 = eVar.b();
            if (b7 instanceof String) {
                obj2 = (Serializable) eVar.b();
            } else if (b7 instanceof Number) {
                obj2 = (Serializable) eVar.b();
            } else {
                if (b7 == null) {
                    obj2 = null;
                } else {
                    Object b8 = eVar.b();
                    System.out.println((Object) ("Warning: Unexpected priority type: " + (b8 != null ? b8.getClass().getSimpleName() : null) + ", value: " + eVar + ".priority"));
                    obj2 = eVar.b().toString();
                }
            }
            Task c0 = f6.c0(eVar.c(), obj2);
            Intrinsics.c(c0, "setValue(...)");
            c0.c(new Ag.b(16, new s(), cVar));
            Intrinsics.checkNotNull(c0);
        } catch (Exception e10) {
            System.out.println((Object) C.p("Firebase Database setWithPriority error: ", e10.getMessage()));
            e10.printStackTrace();
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void p(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj3;
        Xh.c cVar = new Xh.c(j10, 25);
        try {
            String X10 = m.b(bVar).g(str).X();
            if (X10 == null) {
                X10 = "/";
            }
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(new ai.d(X10))));
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void q(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object obj2 = ((List) obj).get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Xh.c cVar = new Xh.c(j10, 19);
        try {
            m.b(bVar).j();
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void r(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabaseReferenceRequest");
        ai.e eVar = (ai.e) obj3;
        Xh.c cVar = new Xh.c(j10, 20);
        try {
            Task b0 = m.b(bVar).f(eVar.a()).b0(eVar.c());
            Intrinsics.c(b0, "setValue(...)");
            b0.c(new Ag.b(18, new s(), cVar));
            Intrinsics.checkNotNull(b0);
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void s(Object obj, J j10) {
        Serializable obj2;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj3 = list.get(0);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj3;
        Object obj4 = list.get(1);
        Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabaseReferenceRequest");
        ai.e eVar = (ai.e) obj4;
        Xh.c cVar = new Xh.c(j10, 13);
        try {
            Yd.f f6 = m.b(bVar).f(eVar.a());
            Object b7 = eVar.b();
            if (b7 instanceof String) {
                obj2 = (Serializable) eVar.b();
            } else if (b7 instanceof Number) {
                obj2 = (Serializable) eVar.b();
            } else {
                if (b7 == null) {
                    obj2 = null;
                } else {
                    Object b8 = eVar.b();
                    System.out.println((Object) ("Warning: Unexpected priority type: " + (b8 != null ? b8.getClass().getSimpleName() : null) + ", value: " + eVar + ".priority"));
                    obj2 = eVar.b().toString();
                }
            }
            Task a02 = f6.a0(obj2);
            Intrinsics.c(a02, "setPriority(...)");
            s sVar = new s();
            a02.c(new Ag.b(17, sVar, cVar));
            new Handler(Looper.getMainLooper()).postDelayed(new Ch.b(sVar, a02, cVar, 12), 3000L);
        } catch (Exception e10) {
            System.out.println((Object) C.p("Firebase Database setPriority error: ", e10.getMessage()));
            e10.printStackTrace();
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void t(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabaseReferenceRequest");
        ai.e eVar = (ai.e) obj3;
        Xh.c cVar = new Xh.c(j10, 14);
        try {
            m.b(bVar).f(eVar.a()).Y().n(eVar.c());
            Result.Companion companion = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    private final void u(Object obj, J j10) {
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
        ai.b bVar = (ai.b) obj2;
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabaseReferenceRequest");
        ai.e eVar = (ai.e) obj3;
        i iVar = new i(j10, 0);
        try {
            Ve.a Y10 = m.b(bVar).f(eVar.a()).Y();
            Object c2 = eVar.c();
            Object b7 = eVar.b();
            Y10.o(c2, b7 instanceof String ? (String) b7 : null);
            Result.Companion companion = Result.INSTANCE;
            iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } catch (Exception e10) {
            Result.Companion companion2 = Result.INSTANCE;
            iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
        }
    }

    @Override // gb.f
    public Object apply(Object obj) {
        Vd.a.f17010b.getClass();
        return Sd.c.f15087a.j((U0) obj).getBytes(Charset.forName(Constants.ENCODING));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:253:0x058b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:287:0x0616. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:58:0x024d. Please report as an issue. */
    @Override // Sh.b
    public void d(Object obj, J j10) {
        Object obj2;
        Object obj3;
        String str;
        A6.c T7;
        A6.c e10;
        A6.c n;
        Object obj4;
        Object obj5;
        Object obj6;
        String str2;
        Object obj7;
        Object obj8;
        String str3;
        String str4;
        A6.c T10;
        int intValue;
        int intValue2;
        int i10 = this.f12436a;
        String str5 = "path";
        String str6 = "orderByChild";
        String str7 = "orderByValue";
        String str8 = "orderBy";
        Object obj9 = "key";
        Object obj10 = AppMeasurementSdk.ConditionalUserProperty.VALUE;
        Object obj11 = "orderByKey";
        switch (i10) {
            case 8:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj12 = list.get(0);
                Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar = (ai.b) obj12;
                Object obj13 = list.get(1);
                Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) obj13;
                Xh.c cVar = new Xh.c(j10, 17);
                try {
                    m.b(bVar).f(str9).Y().g();
                    Result.Companion companion = Result.INSTANCE;
                    cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    return;
                } catch (Exception e11) {
                    Result.Companion companion2 = Result.INSTANCE;
                    cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e11))));
                    return;
                }
            case 9:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj14 = ((List) obj).get(0);
                Intrinsics.b(obj14, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar2 = (ai.b) obj14;
                i iVar = new i(j10, 1);
                try {
                    m.b(bVar2).h();
                    Result.Companion companion3 = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    return;
                } catch (Exception e12) {
                    Result.Companion companion4 = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e12))));
                    return;
                }
            case 10:
                Object obj15 = "path";
                Object obj16 = obj11;
                Object obj17 = "orderByChild";
                Object obj18 = "orderByValue";
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj19 = list2.get(0);
                Intrinsics.b(obj19, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar3 = (ai.b) obj19;
                Object obj20 = list2.get(1);
                Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.QueryRequest");
                q qVar = (q) obj20;
                Xh.c cVar2 = new Xh.c(j10, 28);
                try {
                    A6.c f6 = m.b(bVar3).f(qVar.b());
                    Iterator it = qVar.a().iterator();
                    while (it.hasNext()) {
                        Map map = (Map) it.next();
                        Object obj21 = map.get("type");
                        Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                        String str10 = (String) obj21;
                        q qVar2 = qVar;
                        int hashCode = str10.hashCode();
                        Iterator it2 = it;
                        if (hashCode == -1349119146) {
                            obj2 = obj18;
                            if (str10.equals("cursor")) {
                                Object obj22 = map.get("name");
                                Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.String");
                                String str11 = (String) obj22;
                                switch (str11.hashCode()) {
                                    case -1897186251:
                                        obj3 = obj16;
                                        obj18 = obj2;
                                        str = str8;
                                        if (str11.equals("startAt")) {
                                            Object obj23 = map.get(obj10);
                                            String str12 = (String) map.get(obj9);
                                            T7 = obj23 instanceof Boolean ? str12 == null ? f6.T(((Boolean) obj23).booleanValue()) : f6.S(str12, ((Boolean) obj23).booleanValue()) : obj23 instanceof Number ? str12 == null ? f6.N(((Number) obj23).doubleValue()) : f6.O(((Number) obj23).doubleValue(), str12) : str12 == null ? f6.P(String.valueOf(obj23)) : f6.Q(String.valueOf(obj23), str12);
                                            f6 = T7;
                                        }
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                        break;
                                    case -1601257830:
                                        obj3 = obj16;
                                        obj18 = obj2;
                                        str = str8;
                                        if (!str11.equals("startAfter")) {
                                            qVar = qVar2;
                                            it = it2;
                                            str8 = str;
                                            break;
                                        } else {
                                            Object obj24 = map.get(obj10);
                                            String str13 = (String) map.get(obj9);
                                            T7 = obj24 instanceof Boolean ? str13 == null ? f6.M(((Boolean) obj24).booleanValue()) : f6.L(str13, ((Boolean) obj24).booleanValue()) : obj24 instanceof Number ? str13 == null ? f6.H(((Number) obj24).doubleValue()) : f6.I(((Number) obj24).doubleValue(), str13) : str13 == null ? f6.J(String.valueOf(obj24)) : f6.K(String.valueOf(obj24), str13);
                                            f6 = T7;
                                            qVar = qVar2;
                                            it = it2;
                                            str8 = str;
                                        }
                                    case 96650862:
                                        obj3 = obj16;
                                        obj18 = obj2;
                                        if (str11.equals("endAt")) {
                                            Object obj25 = map.get(obj10);
                                            String str14 = (String) map.get(obj9);
                                            if (!(obj25 instanceof Boolean)) {
                                                if (!(obj25 instanceof Number)) {
                                                    str = str8;
                                                    T7 = str14 == null ? f6.g(String.valueOf(obj25)) : f6.h(String.valueOf(obj25), str14);
                                                } else if (str14 == null) {
                                                    e10 = f6.e(((Number) obj25).doubleValue());
                                                } else {
                                                    str = str8;
                                                    T7 = f6.f(((Number) obj25).doubleValue(), str14);
                                                }
                                                f6 = T7;
                                                qVar = qVar2;
                                                it = it2;
                                                str8 = str;
                                                break;
                                            } else {
                                                e10 = str14 == null ? f6.k(((Boolean) obj25).booleanValue()) : f6.j(str14, ((Boolean) obj25).booleanValue());
                                            }
                                            f6 = e10;
                                        }
                                        str = str8;
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                    case 1108304954:
                                        if (!str11.equals("endBefore")) {
                                            break;
                                        } else {
                                            Object obj26 = map.get(obj10);
                                            String str15 = (String) map.get(obj9);
                                            if (obj26 instanceof Boolean) {
                                                n = str15 == null ? f6.q(((Boolean) obj26).booleanValue()) : f6.p(str15, ((Boolean) obj26).booleanValue());
                                                obj3 = obj16;
                                                obj18 = obj2;
                                            } else if (!(obj26 instanceof Number)) {
                                                obj3 = obj16;
                                                obj18 = obj2;
                                                n = str15 == null ? f6.n(String.valueOf(obj26)) : f6.o(String.valueOf(obj26), str15);
                                            } else if (str15 == null) {
                                                obj3 = obj16;
                                                obj18 = obj2;
                                                n = f6.l(((Number) obj26).doubleValue());
                                            } else {
                                                obj3 = obj16;
                                                obj18 = obj2;
                                                n = f6.m(((Number) obj26).doubleValue(), str15);
                                            }
                                            f6 = n;
                                            qVar = qVar2;
                                            it = it2;
                                            break;
                                        }
                                    default:
                                        obj3 = obj16;
                                        obj18 = obj2;
                                        qVar = qVar2;
                                        it = it2;
                                        break;
                                }
                            }
                            obj3 = obj16;
                            obj18 = obj2;
                            str = str8;
                            qVar = qVar2;
                            it = it2;
                            str8 = str;
                        } else if (hashCode != -1207110587) {
                            if (hashCode == 102976443) {
                                if (str10.equals("limit")) {
                                    Object obj27 = map.get("name");
                                    Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                                    String str16 = (String) obj27;
                                    if (Intrinsics.areEqual(str16, "limitToFirst")) {
                                        Object obj28 = map.get("limit");
                                        Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Number");
                                        f6 = f6.x(((Number) obj28).intValue());
                                    } else if (Intrinsics.areEqual(str16, "limitToLast")) {
                                        Object obj29 = map.get("limit");
                                        Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.Number");
                                        f6 = f6.y(((Number) obj29).intValue());
                                    }
                                }
                                obj3 = obj16;
                                str = str8;
                                qVar = qVar2;
                                it = it2;
                                str8 = str;
                            }
                            qVar = qVar2;
                            it = it2;
                        } else if (str10.equals(str8)) {
                            Object obj30 = map.get("name");
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            String str17 = (String) obj30;
                            switch (str17.hashCode()) {
                                case -626148087:
                                    obj4 = obj17;
                                    obj5 = obj18;
                                    if (!str17.equals("orderByPriority")) {
                                        obj3 = obj16;
                                        obj18 = obj5;
                                        str = str8;
                                        obj17 = obj4;
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                        break;
                                    } else {
                                        f6 = f6.B();
                                        qVar = qVar2;
                                        obj18 = obj5;
                                        obj17 = obj4;
                                        it = it2;
                                        break;
                                    }
                                case 729747418:
                                    obj4 = obj17;
                                    obj5 = obj18;
                                    if (!str17.equals(obj16)) {
                                        obj3 = obj16;
                                        obj18 = obj5;
                                        str = str8;
                                        obj17 = obj4;
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                        break;
                                    } else {
                                        f6 = f6.A();
                                        qVar = qVar2;
                                        obj18 = obj5;
                                        obj17 = obj4;
                                        it = it2;
                                        break;
                                    }
                                case 1200288727:
                                    obj4 = obj17;
                                    obj5 = obj18;
                                    if (!str17.equals(obj4)) {
                                        obj3 = obj16;
                                        obj18 = obj5;
                                        str = str8;
                                        obj17 = obj4;
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                        break;
                                    } else {
                                        Object obj31 = obj15;
                                        Object obj32 = map.get(obj31);
                                        Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                                        f6 = f6.z((String) obj32);
                                        obj15 = obj31;
                                        obj18 = obj5;
                                        obj17 = obj4;
                                        qVar = qVar2;
                                        it = it2;
                                        break;
                                    }
                                case 1217630252:
                                    obj2 = obj18;
                                    if (!str17.equals(obj2)) {
                                        obj3 = obj16;
                                        obj18 = obj2;
                                        str = str8;
                                        qVar = qVar2;
                                        it = it2;
                                        str8 = str;
                                        break;
                                    } else {
                                        f6 = f6.C();
                                        qVar = qVar2;
                                        obj18 = obj2;
                                        it = it2;
                                        break;
                                    }
                                default:
                                    obj4 = obj17;
                                    obj5 = obj18;
                                    qVar = qVar2;
                                    obj18 = obj5;
                                    obj17 = obj4;
                                    it = it2;
                                    break;
                            }
                        } else {
                            obj3 = obj16;
                            str = str8;
                            qVar = qVar2;
                            it = it2;
                            str8 = str;
                        }
                        obj16 = obj3;
                    }
                    Boolean c2 = qVar.c();
                    f6.w(c2 != null ? c2.booleanValue() : false);
                    Result.Companion companion5 = Result.INSTANCE;
                    cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    return;
                } catch (Exception e13) {
                    Result.Companion companion6 = Result.INSTANCE;
                    cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e13))));
                    return;
                }
            case 11:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj33 = list3.get(0);
                Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar4 = (ai.b) obj33;
                Object obj34 = list3.get(1);
                Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.QueryRequest");
                q qVar3 = (q) obj34;
                Xh.c cVar3 = new Xh.c(j10, 21);
                try {
                    A6.c f10 = m.b(bVar4).f(qVar3.b());
                    Iterator it3 = qVar3.a().iterator();
                    while (it3.hasNext()) {
                        Map map2 = (Map) it3.next();
                        Object obj35 = map2.get("type");
                        Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                        String str18 = (String) obj35;
                        int hashCode2 = str18.hashCode();
                        Iterator it4 = it3;
                        if (hashCode2 == -1349119146) {
                            obj6 = obj11;
                            if (str18.equals("cursor")) {
                                Object obj36 = map2.get("name");
                                Intrinsics.b(obj36, "null cannot be cast to non-null type kotlin.String");
                                String str19 = (String) obj36;
                                switch (str19.hashCode()) {
                                    case -1897186251:
                                        str2 = str5;
                                        obj11 = obj6;
                                        obj7 = obj9;
                                        obj8 = obj10;
                                        str3 = str6;
                                        str4 = str7;
                                        if (str19.equals("startAt")) {
                                            Object obj37 = map2.get(obj8);
                                            String str20 = (String) map2.get(obj7);
                                            T10 = obj37 instanceof Boolean ? str20 == null ? f10.T(((Boolean) obj37).booleanValue()) : f10.S(str20, ((Boolean) obj37).booleanValue()) : obj37 instanceof Number ? str20 == null ? f10.N(((Number) obj37).doubleValue()) : f10.O(((Number) obj37).doubleValue(), str20) : str20 == null ? f10.P(String.valueOf(obj37)) : f10.Q(String.valueOf(obj37), str20);
                                            f10 = T10;
                                            break;
                                        }
                                        break;
                                    case -1601257830:
                                        str2 = str5;
                                        obj11 = obj6;
                                        obj7 = obj9;
                                        obj8 = obj10;
                                        str3 = str6;
                                        str4 = str7;
                                        if (!str19.equals("startAfter")) {
                                            break;
                                        } else {
                                            Object obj38 = map2.get(obj8);
                                            String str21 = (String) map2.get(obj7);
                                            T10 = obj38 instanceof Boolean ? str21 == null ? f10.M(((Boolean) obj38).booleanValue()) : f10.L(str21, ((Boolean) obj38).booleanValue()) : obj38 instanceof Number ? str21 == null ? f10.H(((Number) obj38).doubleValue()) : f10.I(((Number) obj38).doubleValue(), str21) : str21 == null ? f10.J(String.valueOf(obj38)) : f10.K(String.valueOf(obj38), str21);
                                            f10 = T10;
                                            break;
                                        }
                                    case 96650862:
                                        str2 = str5;
                                        obj11 = obj6;
                                        obj7 = obj9;
                                        obj8 = obj10;
                                        str3 = str6;
                                        str4 = str7;
                                        if (!str19.equals("endAt")) {
                                            break;
                                        } else {
                                            Object obj39 = map2.get(obj8);
                                            String str22 = (String) map2.get(obj7);
                                            T10 = obj39 instanceof Boolean ? str22 == null ? f10.k(((Boolean) obj39).booleanValue()) : f10.j(str22, ((Boolean) obj39).booleanValue()) : obj39 instanceof Number ? str22 == null ? f10.e(((Number) obj39).doubleValue()) : f10.f(((Number) obj39).doubleValue(), str22) : str22 == null ? f10.g(String.valueOf(obj39)) : f10.h(String.valueOf(obj39), str22);
                                            f10 = T10;
                                            break;
                                        }
                                    case 1108304954:
                                        if (!str19.equals("endBefore")) {
                                            break;
                                        } else {
                                            obj8 = obj10;
                                            Object obj40 = map2.get(obj8);
                                            str2 = str5;
                                            obj7 = obj9;
                                            String str23 = (String) map2.get(obj7);
                                            obj11 = obj6;
                                            if (obj40 instanceof Boolean) {
                                                T10 = str23 == null ? f10.q(((Boolean) obj40).booleanValue()) : f10.p(str23, ((Boolean) obj40).booleanValue());
                                                str3 = str6;
                                                str4 = str7;
                                            } else if (!(obj40 instanceof Number)) {
                                                str3 = str6;
                                                str4 = str7;
                                                T10 = str23 == null ? f10.n(String.valueOf(obj40)) : f10.o(String.valueOf(obj40), str23);
                                            } else if (str23 == null) {
                                                str3 = str6;
                                                str4 = str7;
                                                T10 = f10.l(((Number) obj40).doubleValue());
                                            } else {
                                                str3 = str6;
                                                str4 = str7;
                                                T10 = f10.m(((Number) obj40).doubleValue(), str23);
                                            }
                                            f10 = T10;
                                            break;
                                        }
                                    default:
                                        str2 = str5;
                                        obj11 = obj6;
                                        obj7 = obj9;
                                        obj8 = obj10;
                                        str3 = str6;
                                        str4 = str7;
                                        break;
                                }
                            }
                            str2 = str5;
                            obj11 = obj6;
                            obj7 = obj9;
                            obj8 = obj10;
                            str3 = str6;
                            str4 = str7;
                        } else if (hashCode2 != -1207110587) {
                            if (hashCode2 == 102976443) {
                                if (str18.equals("limit")) {
                                    Object obj41 = map2.get("name");
                                    Intrinsics.b(obj41, "null cannot be cast to non-null type kotlin.String");
                                    String str24 = (String) obj41;
                                    if (Intrinsics.areEqual(str24, "limitToFirst")) {
                                        Object obj42 = map2.get("limit");
                                        if (obj42 instanceof Integer) {
                                            intValue = ((Number) obj42).intValue();
                                        } else {
                                            if (!(obj42 instanceof Number)) {
                                                throw new IllegalArgumentException("Invalid limit value: " + obj42);
                                            }
                                            intValue = ((Number) obj42).intValue();
                                        }
                                        f10 = f10.x(intValue);
                                    } else if (Intrinsics.areEqual(str24, "limitToLast")) {
                                        Object obj43 = map2.get("limit");
                                        if (obj43 instanceof Integer) {
                                            intValue2 = ((Number) obj43).intValue();
                                        } else {
                                            if (!(obj43 instanceof Number)) {
                                                throw new IllegalArgumentException("Invalid limit value: " + obj43);
                                            }
                                            intValue2 = ((Number) obj43).intValue();
                                        }
                                        f10 = f10.y(intValue2);
                                    }
                                }
                                str2 = str5;
                                obj7 = obj9;
                                obj8 = obj10;
                                str3 = str6;
                                str4 = str7;
                            }
                            it3 = it4;
                        } else {
                            if (str18.equals("orderBy")) {
                                Object obj44 = map2.get("name");
                                Intrinsics.b(obj44, "null cannot be cast to non-null type kotlin.String");
                                String str25 = (String) obj44;
                                switch (str25.hashCode()) {
                                    case -626148087:
                                        obj6 = obj11;
                                        if (!str25.equals("orderByPriority")) {
                                            str2 = str5;
                                            obj11 = obj6;
                                            obj7 = obj9;
                                            obj8 = obj10;
                                            str3 = str6;
                                            str4 = str7;
                                            break;
                                        } else {
                                            f10 = f10.B();
                                            it3 = it4;
                                            obj11 = obj6;
                                            break;
                                        }
                                    case 729747418:
                                        obj6 = obj11;
                                        if (!str25.equals(obj6)) {
                                            str2 = str5;
                                            obj11 = obj6;
                                            obj7 = obj9;
                                            obj8 = obj10;
                                            str3 = str6;
                                            str4 = str7;
                                            break;
                                        } else {
                                            f10 = f10.A();
                                            it3 = it4;
                                            obj11 = obj6;
                                            break;
                                        }
                                    case 1200288727:
                                        if (!str25.equals(str6)) {
                                            break;
                                        } else {
                                            Object obj45 = map2.get(str5);
                                            Intrinsics.b(obj45, "null cannot be cast to non-null type kotlin.String");
                                            f10 = f10.z((String) obj45);
                                            it3 = it4;
                                            break;
                                        }
                                    case 1217630252:
                                        if (!str25.equals(str7)) {
                                            break;
                                        } else {
                                            f10 = f10.C();
                                            it3 = it4;
                                            break;
                                        }
                                    default:
                                        obj6 = obj11;
                                        it3 = it4;
                                        obj11 = obj6;
                                        break;
                                }
                            }
                            str2 = str5;
                            obj7 = obj9;
                            obj8 = obj10;
                            str3 = str6;
                            str4 = str7;
                        }
                        it3 = it4;
                        str6 = str3;
                        str7 = str4;
                        obj10 = obj8;
                        obj9 = obj7;
                        str5 = str2;
                    }
                    C4881q s6 = f10.s();
                    s6.c(new j(9, cVar3));
                    Intrinsics.checkNotNull(s6);
                    return;
                } catch (Exception e14) {
                    Result.Companion companion7 = Result.INSTANCE;
                    cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e14))));
                    return;
                }
            case 12:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list4 = (List) obj;
                Object obj46 = list4.get(0);
                Intrinsics.b(obj46, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar5 = (ai.b) obj46;
                Object obj47 = list4.get(1);
                Intrinsics.b(obj47, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj47).booleanValue();
                Xh.c cVar4 = new Xh.c(j10, 22);
                try {
                    m.b(bVar5).m(booleanValue);
                    Result.Companion companion8 = Result.INSTANCE;
                    cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    return;
                } catch (Exception e15) {
                    Result.Companion companion9 = Result.INSTANCE;
                    cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e15))));
                    return;
                }
            case 13:
                k(obj, j10);
                return;
            case 14:
                l(obj, j10);
                return;
            case 15:
                m(obj, j10);
                return;
            case 16:
                n(obj, j10);
                return;
            case 17:
                j(obj, j10);
                return;
            case 18:
                p(obj, j10);
                return;
            case 19:
                q(obj, j10);
                return;
            case 20:
                r(obj, j10);
                return;
            case 21:
                o(obj, j10);
                return;
            case 22:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list5 = (List) obj;
                Object obj48 = list5.get(0);
                Intrinsics.b(obj48, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                Object obj49 = list5.get(1);
                Intrinsics.b(obj49, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.UpdateRequest");
                t tVar = (t) obj49;
                m.b((ai.b) obj48).f(tVar.a()).e0(tVar.b()).c(new j(10, new Xh.c(j10, 27)));
                return;
            case 23:
                s(obj, j10);
                return;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                t(obj, j10);
                return;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                u(obj, j10);
                return;
            default:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list6 = (List) obj;
                Object obj50 = list6.get(0);
                Intrinsics.b(obj50, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                ai.b bVar6 = (ai.b) obj50;
                Object obj51 = list6.get(1);
                Intrinsics.b(obj51, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.UpdateRequest");
                t tVar2 = (t) obj51;
                Xh.c cVar5 = new Xh.c(j10, 24);
                try {
                    m.b(bVar6).f(tVar2.a()).Y().p(tVar2.b());
                    Result.Companion companion10 = Result.INSTANCE;
                    cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    return;
                } catch (Exception e16) {
                    Result.Companion companion11 = Result.INSTANCE;
                    cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e16))));
                    return;
                }
        }
    }

    @Override // Na.InterfaceC0620p
    public void e(boolean z5) {
        File[] listFiles;
        switch (this.f12436a) {
            case 0:
                if (z5) {
                    synchronized (Ra.a.f13924b) {
                        try {
                            HashSet hashSet = o.f58431a;
                            if (E.a()) {
                                C5200d.q();
                            }
                            if (Ra.a.f13925c != null) {
                                Log.w("Ra.a", "Already enabled!");
                            } else {
                                Ra.a aVar = new Ra.a(Thread.getDefaultUncaughtExceptionHandler());
                                Ra.a.f13925c = aVar;
                                Thread.setDefaultUncaughtExceptionHandler(aVar);
                            }
                        } finally {
                        }
                    }
                    C0622s c0622s = C0622s.f10707a;
                    if (C0622s.b(EnumC0621q.CrashShield)) {
                        za.f.f59094b = true;
                        if (E.a() && !y.j0()) {
                            File z6 = k.z();
                            if (z6 == null) {
                                listFiles = new File[0];
                            } else {
                                listFiles = z6.listFiles(new M(5));
                                if (listFiles == null) {
                                    listFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            int length = listFiles.length;
                            int i10 = 0;
                            while (i10 < length) {
                                File file = listFiles[i10];
                                i10++;
                                c z10 = AbstractC2205j0.z(file);
                                if (z10.c()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", z10.toString());
                                        String str = v.f58450j;
                                        arrayList.add(C4415t.l(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{o.b()}, 1)), jSONObject, new Qa.b(2, z10)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                x xVar = new x(arrayList);
                                String str2 = v.f58450j;
                                A0.I(xVar);
                                new w(xVar).executeOnExecutor(o.c(), new Void[0]);
                            }
                        }
                        int i11 = Sa.a.f15072a;
                    }
                    C0622s c0622s2 = C0622s.f10707a;
                    C0622s.b(EnumC0621q.ThreadCheck);
                    return;
                }
                return;
            case 1:
                if (z5) {
                    Qb.a.k();
                    return;
                }
                return;
            default:
                if (z5) {
                    AtomicBoolean atomicBoolean = Qa.c.f12808a;
                    synchronized (Qa.c.class) {
                        try {
                            if (Qa.c.f12808a.getAndSet(true)) {
                                return;
                            }
                            HashSet hashSet2 = o.f58431a;
                            if (E.a()) {
                                Qa.c.a();
                            }
                            Qa.a.f12803b.scheduleWithFixedDelay(Qa.a.f12805d, 0L, ServiceStarter.ERROR_UNKNOWN, TimeUnit.MILLISECONDS);
                            return;
                        } finally {
                        }
                    }
                }
                return;
        }
    }

    @Override // Id.e
    public Object g(Id.v vVar) {
        Yd.i lambda$getComponents$0;
        lambda$getComponents$0 = DatabaseRegistrar.lambda$getComponents$0(vVar);
        return lambda$getComponents$0;
    }

    public /* synthetic */ d(m mVar, int i10) {
        this.f12436a = i10;
    }
}
