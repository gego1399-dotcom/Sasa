package Xh;

import Em.X;
import I2.a0;
import Od.m;
import Rh.C;
import Rh.J;
import Sh.n;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f18367a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f18368b = LazyKt.lazy(new defpackage.c(7));

    public static n a() {
        return (n) f18368b.getValue();
    }

    public static void b(e eVar, Sh.f binaryMessenger, final l lVar) {
        eVar.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        Object obj = null;
        X x10 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.logEvent", concat), a(), obj, 3);
        if (lVar != null) {
            final int i10 = 3;
            x10.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i11 = i10;
                    int i12 = 7;
                    int i13 = 8;
                    int i14 = 9;
                    int i15 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i11) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i12);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i14, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    Result result = (Result) obj4;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i13);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i15));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i15, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i15);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i12, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i13, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i14);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserId", concat), a(), obj, 3);
        if (lVar != null) {
            final int i11 = 6;
            x11.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i11;
                    int i12 = 7;
                    int i13 = 8;
                    int i14 = 9;
                    int i15 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i12);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i14, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i13);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i15));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i15, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i15);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i12, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i13, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i14);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setUserProperty", concat), a(), obj, 3);
        if (lVar != null) {
            final int i12 = 7;
            x12.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i12;
                    int i122 = 7;
                    int i13 = 8;
                    int i14 = 9;
                    int i15 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i14, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i13);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i15));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i15, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i15);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i13, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i14);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setAnalyticsCollectionEnabled", concat), a(), obj, 3);
        if (lVar != null) {
            final int i13 = 8;
            x13.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i13;
                    int i122 = 7;
                    int i132 = 8;
                    int i14 = 9;
                    int i15 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i14, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i15));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i15, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i15);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i14);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.resetAnalyticsData", concat), a(), obj, 3);
        if (lVar != null) {
            final int i14 = 9;
            x14.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i14;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i15 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i15));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i15, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i15);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setSessionTimeoutDuration", concat), a(), obj, 3);
        if (lVar != null) {
            final int i15 = 10;
            x15.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i15;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i16 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i16));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i16, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i16);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setConsent", concat), a(), obj, 3);
        if (lVar != null) {
            final int i16 = 11;
            x16.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i16;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i17 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i17));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i17);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i17) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i17));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.setDefaultEventParameters", concat), a(), obj, 3);
        if (lVar != null) {
            final int i17 = 0;
            x17.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i17;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i172 = 1;
                    final int i18 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i172));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i18);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i18));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i18) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i172);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i172) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i172));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getAppInstanceId", concat), a(), obj, 3);
        if (lVar != null) {
            final int i18 = 1;
            x18.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i18;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i172 = 1;
                    final int i182 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i172));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i182);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i182));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i182) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i172);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i172) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i172));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.getSessionId", concat), a(), obj, 3);
        if (lVar != null) {
            final int i19 = 2;
            x19.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i19;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i172 = 1;
                    final int i182 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i172));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i182);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i182));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i182) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i172);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i172) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i172));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        X x20 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.initiateOnDeviceConversionMeasurement", concat), a(), obj, 3);
        if (lVar != null) {
            final int i20 = 4;
            x20.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i20;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i172 = 1;
                    final int i182 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i172));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i182);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i182));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i182) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i172);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i172) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i172));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        X x21 = new X(binaryMessenger, C.p("dev.flutter.pigeon.firebase_analytics_platform_interface.FirebaseAnalyticsHostApi.logTransaction", concat), a(), obj, 3);
        if (lVar == null) {
            x21.q(null);
        } else {
            final int i21 = 5;
            x21.q(new Sh.b() { // from class: Xh.b
                @Override // Sh.b
                public final void d(Object obj2, final J j10) {
                    int i112 = i21;
                    int i122 = 7;
                    int i132 = 8;
                    int i142 = 9;
                    int i152 = 5;
                    int i162 = 6;
                    final int i172 = 1;
                    final int i182 = 0;
                    f fVar = lVar;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Map map = (Map) ((List) obj2).get(0);
                            c cVar = new c(j10, 3);
                            l lVar2 = (l) fVar;
                            lVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j(lVar2, map, c4874j));
                            C4881q c4881q = c4874j.f55147a;
                            Intrinsics.c(c4881q, "getTask(...)");
                            c4881q.c(new Ag.b(13, lVar2, cVar));
                            break;
                        case 1:
                            c cVar2 = new c(j10, i122);
                            l lVar3 = (l) fVar;
                            lVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j2, lVar3, i172));
                            C4881q c4881q2 = c4874j2.f55147a;
                            Intrinsics.c(c4881q2, "getTask(...)");
                            c4881q2.c(new Ag.b(11, lVar3, cVar2));
                            break;
                        case 2:
                            c cVar3 = new c(j10, i182);
                            l lVar4 = (l) fVar;
                            lVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(c4874j3, lVar4, i182));
                            C4881q c4881q3 = c4874j3.f55147a;
                            Intrinsics.c(c4881q3, "getTask(...)");
                            c4881q3.c(new Ag.b(i142, lVar4, cVar3));
                            break;
                        case 3:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                            Function1 function1 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i182) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar5 = (l) fVar;
                            lVar5.getClass();
                            C4874j c4874j4 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0((Map) obj3, lVar5, c4874j4, i162));
                            C4881q c4881q4 = c4874j4.f55147a;
                            Intrinsics.c(c4881q4, "getTask(...)");
                            c4881q4.c(new Ca.c(i162, lVar5, function1));
                            break;
                        case 4:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                            c cVar4 = new c(j10, i172);
                            ((l) fVar).getClass();
                            Result.Companion companion = Result.INSTANCE;
                            cVar4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.")))));
                            break;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            c cVar5 = new c(j10, i132);
                            ((l) fVar).getClass();
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("unimplemented", "logTransaction is only available on iOS.")))));
                            break;
                        case 6:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            String str = (String) ((List) obj2).get(0);
                            Function1 function12 = new Function1() { // from class: Xh.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj42) {
                                    Result result = (Result) obj42;
                                    switch (i172) {
                                        case 0:
                                            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j11 = j10;
                                            if (m69exceptionOrNullimpl != null) {
                                                j11.k(A2.k.d0(m69exceptionOrNullimpl));
                                            } else {
                                                j11.k(o.h(null));
                                            }
                                            break;
                                        default:
                                            Throwable m69exceptionOrNullimpl2 = Result.m69exceptionOrNullimpl(result.getValue());
                                            J j12 = j10;
                                            if (m69exceptionOrNullimpl2 != null) {
                                                j12.k(A2.k.d0(m69exceptionOrNullimpl2));
                                            } else {
                                                j12.k(o.h(null));
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            l lVar6 = (l) fVar;
                            lVar6.getClass();
                            C4874j c4874j5 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new a0(lVar6, str, c4874j5, i152));
                            C4881q c4881q5 = c4874j5.f55147a;
                            Intrinsics.c(c4881q5, "getTask(...)");
                            c4881q5.c(new Ca.c(i152, lVar6, function12));
                            break;
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj6 = list.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) list.get(1);
                            c cVar6 = new c(j10, i152);
                            l lVar7 = (l) fVar;
                            lVar7.getClass();
                            C4874j c4874j6 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) lVar7, obj6, (Object) str2, (Object) c4874j6, 5));
                            C4881q c4881q6 = c4874j6.f55147a;
                            Intrinsics.c(c4881q6, "getTask(...)");
                            c4881q6.c(new Ag.b(i122, lVar7, cVar6));
                            break;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj7).booleanValue();
                            c cVar7 = new c(j10, 4);
                            l lVar8 = (l) fVar;
                            lVar8.getClass();
                            C4874j c4874j7 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Fh.a(lVar8, booleanValue, c4874j7, i172));
                            C4881q c4881q7 = c4874j7.f55147a;
                            Intrinsics.c(c4881q7, "getTask(...)");
                            c4881q7.c(new Ag.b(i132, lVar8, cVar7));
                            break;
                        case 9:
                            c cVar8 = new c(j10, 2);
                            l lVar9 = (l) fVar;
                            lVar9.getClass();
                            C4874j c4874j8 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new i(lVar9, c4874j8));
                            C4881q c4881q8 = c4874j8.f55147a;
                            Intrinsics.c(c4881q8, "getTask(...)");
                            c4881q8.c(new Ag.b(14, lVar9, cVar8));
                            break;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj8).longValue();
                            c cVar9 = new c(j10, i142);
                            l lVar10 = (l) fVar;
                            lVar10.getClass();
                            C4874j c4874j9 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new m(1, longValue, lVar10, c4874j9));
                            C4881q c4881q9 = c4874j9.f55147a;
                            Intrinsics.c(c4881q9, "getTask(...)");
                            c4881q9.c(new Ag.b(10, lVar10, cVar9));
                            break;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean?>");
                            c cVar10 = new c(j10, i162);
                            l lVar11 = (l) fVar;
                            lVar11.getClass();
                            C4874j c4874j10 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new j((Map) obj9, lVar11, c4874j10));
                            C4881q c4881q10 = c4874j10.f55147a;
                            Intrinsics.c(c4881q10, "getTask(...)");
                            c4881q10.c(new Ag.b(12, lVar11, cVar10));
                            break;
                    }
                }
            });
        }
    }
}
