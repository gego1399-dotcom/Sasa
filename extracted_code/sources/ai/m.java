package ai;

import Em.X;
import Rh.J;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;
import tc.C4881q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lai/m;", "Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;", "LOh/b;", "Lai/k;", "<init>", "()V", "firebase_database_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class m implements FlutterFirebasePlugin, Oh.b, k {

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f19969g = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f19970a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f19971b;

    /* renamed from: c, reason: collision with root package name */
    public Sh.f f19972c;

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorService f19973d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f19974e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f19975f;

    public m() {
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.c(newCachedThreadPool, "newCachedThreadPool(...)");
        this.f19973d = newCachedThreadPool;
        this.f19974e = new LinkedHashMap();
        this.f19975f = new LinkedHashMap();
    }

    public static Yd.h b(b bVar) {
        FirebaseApp e10 = FirebaseApp.e(bVar.a());
        Yd.h d7 = bVar.b() != null ? Yd.h.d(e10, bVar.b()) : Yd.h.c(e10);
        Intrinsics.checkNotNull(d7);
        try {
            Boolean d8 = bVar.c().d();
            if (d8 != null) {
                d7.k(d8.booleanValue() ? 1 : 5);
            }
            String b7 = bVar.c().b();
            Long c2 = bVar.c().c();
            if (b7 != null && c2 != null) {
                d7.n((int) c2.longValue(), b7);
            }
            Boolean e11 = bVar.c().e();
            if (e11 != null) {
                d7.m(e11.booleanValue());
            }
            Long a2 = bVar.c().a();
            if (a2 != null) {
                d7.l(a2.longValue());
            }
        } catch (Yd.d unused) {
        }
        return d7;
    }

    public final void a() {
        HashMap hashMap = this.f19970a;
        for (Map.Entry entry : hashMap.entrySet()) {
            Sh.j jVar = (Sh.j) entry.getKey();
            Sh.i iVar = (Sh.i) entry.getValue();
            if (iVar != null) {
                iVar.onCancel(null);
            }
            jVar.a(null);
        }
        hashMap.clear();
        f19969g.clear();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        C4874j c4874j = new C4874j();
        this.f19973d.execute(new T2.p(14, this, c4874j));
        C4881q c4881q = c4874j.f55147a;
        Intrinsics.c(c4881q, "getTask(...)");
        return c4881q;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        Intrinsics.d(firebaseApp, "firebaseApp");
        C4874j c4874j = new C4874j();
        this.f19973d.execute(new Xh.h(1, c4874j));
        C4881q c4881q = c4874j.f55147a;
        Intrinsics.c(c4881q, "getTask(...)");
        return c4881q;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_database", this);
        this.f19972c = fVar;
        this.f19971b = new MethodChannel(fVar, "plugins.flutter.io/firebase_database");
        k.f19965h0.getClass();
        int i10 = 3;
        Object obj = null;
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.goOnline", j.a(), obj, i10).q(new Pa.d(this, 17));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.goOffline", j.a(), obj, i10).q(new Pa.d(this, 9));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.setPersistenceEnabled", j.a(), obj, i10).q(new Pa.d(this, 12));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.setPersistenceCacheSizeBytes", j.a(), obj, i10).q(new Pa.d(this, 13));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.setLoggingEnabled", j.a(), obj, i10).q(new Pa.d(this, 14));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.useDatabaseEmulator", j.a(), obj, i10).q(new Pa.d(this, 15));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.ref", j.a(), obj, i10).q(new Pa.d(this, 16));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.refFromURL", j.a(), obj, i10).q(new Pa.d(this, 18));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.purgeOutstandingWrites", j.a(), obj, i10).q(new Pa.d(this, 19));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceSet", j.a(), obj, i10).q(new Pa.d(this, 20));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceSetWithPriority", j.a(), obj, i10).q(new Pa.d(this, 21));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceUpdate", j.a(), obj, i10).q(new Pa.d(this, 22));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceSetPriority", j.a(), obj, i10).q(new Pa.d(this, 23));
        final int i11 = 1;
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceRunTransaction", j.a(), obj, i10).q(new Sh.b(this) { // from class: ai.h

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f19960b;

            {
                this.f19960b = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // Sh.b
            public final void d(Object obj2, J j10) {
                p Q7;
                int i12 = i11;
                int i13 = 12;
                m mVar = this.f19960b;
                switch (i12) {
                    case 0:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj2;
                        Object obj3 = list.get(0);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar = (b) obj3;
                        Object obj4 = list.get(1);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.QueryRequest");
                        q qVar = (q) obj4;
                        Xh.c cVar = new Xh.c(j10, 29);
                        try {
                            A6.c f6 = m.b(bVar).f(qVar.b());
                            for (Map map : qVar.a()) {
                                Object obj5 = map.get("type");
                                Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj5;
                                int hashCode = str.hashCode();
                                if (hashCode == -1349119146) {
                                    if (str.equals("cursor")) {
                                        Object obj6 = map.get("name");
                                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                                        String str2 = (String) obj6;
                                        switch (str2.hashCode()) {
                                            case -1897186251:
                                                if (str2.equals("startAt")) {
                                                    Object obj7 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str3 = (String) map.get("key");
                                                    if (obj7 instanceof Boolean) {
                                                        if (str3 == null) {
                                                            f6 = f6.T(((Boolean) obj7).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.S(str3, ((Boolean) obj7).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj7 instanceof Number) {
                                                        if (str3 == null) {
                                                            f6 = f6.N(((Number) obj7).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.O(((Number) obj7).doubleValue(), str3);
                                                            break;
                                                        }
                                                    } else if (str3 == null) {
                                                        f6 = f6.P(String.valueOf(obj7));
                                                        break;
                                                    } else {
                                                        f6 = f6.Q(String.valueOf(obj7), str3);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case -1601257830:
                                                if (str2.equals("startAfter")) {
                                                    Object obj8 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str4 = (String) map.get("key");
                                                    if (obj8 instanceof Boolean) {
                                                        if (str4 == null) {
                                                            f6 = f6.M(((Boolean) obj8).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.L(str4, ((Boolean) obj8).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj8 instanceof Number) {
                                                        if (str4 == null) {
                                                            f6 = f6.H(((Number) obj8).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.I(((Number) obj8).doubleValue(), str4);
                                                            break;
                                                        }
                                                    } else if (str4 == null) {
                                                        f6 = f6.J(String.valueOf(obj8));
                                                        break;
                                                    } else {
                                                        f6 = f6.K(String.valueOf(obj8), str4);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 96650862:
                                                if (str2.equals("endAt")) {
                                                    Object obj9 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str5 = (String) map.get("key");
                                                    if (obj9 instanceof Boolean) {
                                                        if (str5 == null) {
                                                            f6 = f6.k(((Boolean) obj9).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.j(str5, ((Boolean) obj9).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj9 instanceof Number) {
                                                        if (str5 == null) {
                                                            f6 = f6.e(((Number) obj9).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.f(((Number) obj9).doubleValue(), str5);
                                                            break;
                                                        }
                                                    } else if (str5 == null) {
                                                        f6 = f6.g(String.valueOf(obj9));
                                                        break;
                                                    } else {
                                                        f6 = f6.h(String.valueOf(obj9), str5);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 1108304954:
                                                if (str2.equals("endBefore")) {
                                                    Object obj10 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str6 = (String) map.get("key");
                                                    if (obj10 instanceof Boolean) {
                                                        if (str6 == null) {
                                                            f6 = f6.q(((Boolean) obj10).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.p(str6, ((Boolean) obj10).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj10 instanceof Number) {
                                                        if (str6 == null) {
                                                            f6 = f6.l(((Number) obj10).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.m(((Number) obj10).doubleValue(), str6);
                                                            break;
                                                        }
                                                    } else if (str6 == null) {
                                                        f6 = f6.n(String.valueOf(obj10));
                                                        break;
                                                    } else {
                                                        f6 = f6.o(String.valueOf(obj10), str6);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                        }
                                    }
                                } else if (hashCode != -1207110587) {
                                    if (hashCode == 102976443 && str.equals("limit")) {
                                        Object obj11 = map.get("name");
                                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                                        String str7 = (String) obj11;
                                        if (Intrinsics.areEqual(str7, "limitToFirst")) {
                                            Object obj12 = map.get("limit");
                                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.x(((Number) obj12).intValue());
                                        } else if (Intrinsics.areEqual(str7, "limitToLast")) {
                                            Object obj13 = map.get("limit");
                                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.y(((Number) obj13).intValue());
                                        }
                                    }
                                } else if (str.equals("orderBy")) {
                                    Object obj14 = map.get("name");
                                    Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                                    String str8 = (String) obj14;
                                    switch (str8.hashCode()) {
                                        case -626148087:
                                            if (str8.equals("orderByPriority")) {
                                                f6 = f6.B();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 729747418:
                                            if (str8.equals("orderByKey")) {
                                                f6 = f6.A();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1200288727:
                                            if (str8.equals("orderByChild")) {
                                                Object obj15 = map.get("path");
                                                Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                                                f6 = f6.z((String) obj15);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1217630252:
                                            if (str8.equals("orderByValue")) {
                                                f6 = f6.C();
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                            String str9 = "firebase_database_query_" + System.currentTimeMillis() + "_" + qVar.b().hashCode();
                            Sh.f fVar2 = mVar.f19972c;
                            if (fVar2 == null) {
                                Intrinsics.k("messenger");
                                throw null;
                            }
                            Sh.j jVar = new Sh.j(fVar2, str9);
                            f fVar3 = new f(f6, new W2.o(12, jVar));
                            jVar.a(fVar3);
                            mVar.f19970a.put(jVar, fVar3);
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(str9)));
                            return;
                        } catch (Exception e10) {
                            Result.Companion companion = Result.INSTANCE;
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
                            return;
                        }
                    case 1:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list2 = (List) obj2;
                        Object obj16 = list2.get(0);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar2 = (b) obj16;
                        Object obj17 = list2.get(1);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.TransactionRequest");
                        s sVar = (s) obj17;
                        Xh.c cVar2 = new Xh.c(j10, 18);
                        try {
                            Yd.f f10 = m.b(bVar2).f(sVar.a());
                            mVar.f19974e.put(Long.valueOf(sVar.b()), sVar);
                            f10.Z(new l(mVar, sVar, cVar2));
                            return;
                        } catch (Exception e11) {
                            if (e11 instanceof p) {
                                Q7 = (p) e11;
                            } else {
                                int i14 = p.f19980c;
                                String message = e11.getMessage();
                                if (message == null) {
                                    message = "Unknown transaction error";
                                }
                                Q7 = jc.g.Q(message);
                            }
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new o("firebase_database", Q7.getMessage(), Q7.getF19982b())))));
                            return;
                        }
                    default:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list3 = (List) obj2;
                        Object obj18 = list3.get(0);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        Object obj19 = list3.get(1);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Long");
                        Long l10 = (Long) obj19;
                        Xh.c cVar3 = new Xh.c(j10, i13);
                        try {
                            Map map2 = (Map) mVar.f19975f.get(l10);
                            if (map2 != null) {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(map2)));
                            } else {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(y.q(new Pair("committed", Boolean.FALSE), new Pair("snapshot", z.m(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, null)))))));
                            }
                            return;
                        } catch (Exception e12) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e12))));
                            return;
                        }
                }
            }
        });
        final int i12 = 2;
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.databaseReferenceGetTransactionResult", j.a(), obj, i10).q(new Sh.b(this) { // from class: ai.h

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f19960b;

            {
                this.f19960b = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // Sh.b
            public final void d(Object obj2, J j10) {
                p Q7;
                int i122 = i12;
                int i13 = 12;
                m mVar = this.f19960b;
                switch (i122) {
                    case 0:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj2;
                        Object obj3 = list.get(0);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar = (b) obj3;
                        Object obj4 = list.get(1);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.QueryRequest");
                        q qVar = (q) obj4;
                        Xh.c cVar = new Xh.c(j10, 29);
                        try {
                            A6.c f6 = m.b(bVar).f(qVar.b());
                            for (Map map : qVar.a()) {
                                Object obj5 = map.get("type");
                                Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj5;
                                int hashCode = str.hashCode();
                                if (hashCode == -1349119146) {
                                    if (str.equals("cursor")) {
                                        Object obj6 = map.get("name");
                                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                                        String str2 = (String) obj6;
                                        switch (str2.hashCode()) {
                                            case -1897186251:
                                                if (str2.equals("startAt")) {
                                                    Object obj7 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str3 = (String) map.get("key");
                                                    if (obj7 instanceof Boolean) {
                                                        if (str3 == null) {
                                                            f6 = f6.T(((Boolean) obj7).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.S(str3, ((Boolean) obj7).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj7 instanceof Number) {
                                                        if (str3 == null) {
                                                            f6 = f6.N(((Number) obj7).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.O(((Number) obj7).doubleValue(), str3);
                                                            break;
                                                        }
                                                    } else if (str3 == null) {
                                                        f6 = f6.P(String.valueOf(obj7));
                                                        break;
                                                    } else {
                                                        f6 = f6.Q(String.valueOf(obj7), str3);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case -1601257830:
                                                if (str2.equals("startAfter")) {
                                                    Object obj8 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str4 = (String) map.get("key");
                                                    if (obj8 instanceof Boolean) {
                                                        if (str4 == null) {
                                                            f6 = f6.M(((Boolean) obj8).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.L(str4, ((Boolean) obj8).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj8 instanceof Number) {
                                                        if (str4 == null) {
                                                            f6 = f6.H(((Number) obj8).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.I(((Number) obj8).doubleValue(), str4);
                                                            break;
                                                        }
                                                    } else if (str4 == null) {
                                                        f6 = f6.J(String.valueOf(obj8));
                                                        break;
                                                    } else {
                                                        f6 = f6.K(String.valueOf(obj8), str4);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 96650862:
                                                if (str2.equals("endAt")) {
                                                    Object obj9 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str5 = (String) map.get("key");
                                                    if (obj9 instanceof Boolean) {
                                                        if (str5 == null) {
                                                            f6 = f6.k(((Boolean) obj9).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.j(str5, ((Boolean) obj9).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj9 instanceof Number) {
                                                        if (str5 == null) {
                                                            f6 = f6.e(((Number) obj9).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.f(((Number) obj9).doubleValue(), str5);
                                                            break;
                                                        }
                                                    } else if (str5 == null) {
                                                        f6 = f6.g(String.valueOf(obj9));
                                                        break;
                                                    } else {
                                                        f6 = f6.h(String.valueOf(obj9), str5);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 1108304954:
                                                if (str2.equals("endBefore")) {
                                                    Object obj10 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str6 = (String) map.get("key");
                                                    if (obj10 instanceof Boolean) {
                                                        if (str6 == null) {
                                                            f6 = f6.q(((Boolean) obj10).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.p(str6, ((Boolean) obj10).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj10 instanceof Number) {
                                                        if (str6 == null) {
                                                            f6 = f6.l(((Number) obj10).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.m(((Number) obj10).doubleValue(), str6);
                                                            break;
                                                        }
                                                    } else if (str6 == null) {
                                                        f6 = f6.n(String.valueOf(obj10));
                                                        break;
                                                    } else {
                                                        f6 = f6.o(String.valueOf(obj10), str6);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                        }
                                    }
                                } else if (hashCode != -1207110587) {
                                    if (hashCode == 102976443 && str.equals("limit")) {
                                        Object obj11 = map.get("name");
                                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                                        String str7 = (String) obj11;
                                        if (Intrinsics.areEqual(str7, "limitToFirst")) {
                                            Object obj12 = map.get("limit");
                                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.x(((Number) obj12).intValue());
                                        } else if (Intrinsics.areEqual(str7, "limitToLast")) {
                                            Object obj13 = map.get("limit");
                                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.y(((Number) obj13).intValue());
                                        }
                                    }
                                } else if (str.equals("orderBy")) {
                                    Object obj14 = map.get("name");
                                    Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                                    String str8 = (String) obj14;
                                    switch (str8.hashCode()) {
                                        case -626148087:
                                            if (str8.equals("orderByPriority")) {
                                                f6 = f6.B();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 729747418:
                                            if (str8.equals("orderByKey")) {
                                                f6 = f6.A();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1200288727:
                                            if (str8.equals("orderByChild")) {
                                                Object obj15 = map.get("path");
                                                Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                                                f6 = f6.z((String) obj15);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1217630252:
                                            if (str8.equals("orderByValue")) {
                                                f6 = f6.C();
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                            String str9 = "firebase_database_query_" + System.currentTimeMillis() + "_" + qVar.b().hashCode();
                            Sh.f fVar2 = mVar.f19972c;
                            if (fVar2 == null) {
                                Intrinsics.k("messenger");
                                throw null;
                            }
                            Sh.j jVar = new Sh.j(fVar2, str9);
                            f fVar3 = new f(f6, new W2.o(12, jVar));
                            jVar.a(fVar3);
                            mVar.f19970a.put(jVar, fVar3);
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(str9)));
                            return;
                        } catch (Exception e10) {
                            Result.Companion companion = Result.INSTANCE;
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
                            return;
                        }
                    case 1:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list2 = (List) obj2;
                        Object obj16 = list2.get(0);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar2 = (b) obj16;
                        Object obj17 = list2.get(1);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.TransactionRequest");
                        s sVar = (s) obj17;
                        Xh.c cVar2 = new Xh.c(j10, 18);
                        try {
                            Yd.f f10 = m.b(bVar2).f(sVar.a());
                            mVar.f19974e.put(Long.valueOf(sVar.b()), sVar);
                            f10.Z(new l(mVar, sVar, cVar2));
                            return;
                        } catch (Exception e11) {
                            if (e11 instanceof p) {
                                Q7 = (p) e11;
                            } else {
                                int i14 = p.f19980c;
                                String message = e11.getMessage();
                                if (message == null) {
                                    message = "Unknown transaction error";
                                }
                                Q7 = jc.g.Q(message);
                            }
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new o("firebase_database", Q7.getMessage(), Q7.getF19982b())))));
                            return;
                        }
                    default:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list3 = (List) obj2;
                        Object obj18 = list3.get(0);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        Object obj19 = list3.get(1);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Long");
                        Long l10 = (Long) obj19;
                        Xh.c cVar3 = new Xh.c(j10, i13);
                        try {
                            Map map2 = (Map) mVar.f19975f.get(l10);
                            if (map2 != null) {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(map2)));
                            } else {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(y.q(new Pair("committed", Boolean.FALSE), new Pair("snapshot", z.m(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, null)))))));
                            }
                            return;
                        } catch (Exception e12) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e12))));
                            return;
                        }
                }
            }
        });
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.onDisconnectSet", j.a(), obj, i10).q(new Pa.d(this, 24));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.onDisconnectSetWithPriority", j.a(), obj, i10).q(new Pa.d(this, 25));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.onDisconnectUpdate", j.a(), obj, i10).q(new Pa.d(this, 26));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.onDisconnectCancel", j.a(), obj, i10).q(new Pa.d(this, 8));
        final int i13 = 0;
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.queryObserve", j.a(), obj, i10).q(new Sh.b(this) { // from class: ai.h

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f19960b;

            {
                this.f19960b = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // Sh.b
            public final void d(Object obj2, J j10) {
                p Q7;
                int i122 = i13;
                int i132 = 12;
                m mVar = this.f19960b;
                switch (i122) {
                    case 0:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj2;
                        Object obj3 = list.get(0);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar = (b) obj3;
                        Object obj4 = list.get(1);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.QueryRequest");
                        q qVar = (q) obj4;
                        Xh.c cVar = new Xh.c(j10, 29);
                        try {
                            A6.c f6 = m.b(bVar).f(qVar.b());
                            for (Map map : qVar.a()) {
                                Object obj5 = map.get("type");
                                Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj5;
                                int hashCode = str.hashCode();
                                if (hashCode == -1349119146) {
                                    if (str.equals("cursor")) {
                                        Object obj6 = map.get("name");
                                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                                        String str2 = (String) obj6;
                                        switch (str2.hashCode()) {
                                            case -1897186251:
                                                if (str2.equals("startAt")) {
                                                    Object obj7 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str3 = (String) map.get("key");
                                                    if (obj7 instanceof Boolean) {
                                                        if (str3 == null) {
                                                            f6 = f6.T(((Boolean) obj7).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.S(str3, ((Boolean) obj7).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj7 instanceof Number) {
                                                        if (str3 == null) {
                                                            f6 = f6.N(((Number) obj7).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.O(((Number) obj7).doubleValue(), str3);
                                                            break;
                                                        }
                                                    } else if (str3 == null) {
                                                        f6 = f6.P(String.valueOf(obj7));
                                                        break;
                                                    } else {
                                                        f6 = f6.Q(String.valueOf(obj7), str3);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case -1601257830:
                                                if (str2.equals("startAfter")) {
                                                    Object obj8 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str4 = (String) map.get("key");
                                                    if (obj8 instanceof Boolean) {
                                                        if (str4 == null) {
                                                            f6 = f6.M(((Boolean) obj8).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.L(str4, ((Boolean) obj8).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj8 instanceof Number) {
                                                        if (str4 == null) {
                                                            f6 = f6.H(((Number) obj8).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.I(((Number) obj8).doubleValue(), str4);
                                                            break;
                                                        }
                                                    } else if (str4 == null) {
                                                        f6 = f6.J(String.valueOf(obj8));
                                                        break;
                                                    } else {
                                                        f6 = f6.K(String.valueOf(obj8), str4);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 96650862:
                                                if (str2.equals("endAt")) {
                                                    Object obj9 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str5 = (String) map.get("key");
                                                    if (obj9 instanceof Boolean) {
                                                        if (str5 == null) {
                                                            f6 = f6.k(((Boolean) obj9).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.j(str5, ((Boolean) obj9).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj9 instanceof Number) {
                                                        if (str5 == null) {
                                                            f6 = f6.e(((Number) obj9).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.f(((Number) obj9).doubleValue(), str5);
                                                            break;
                                                        }
                                                    } else if (str5 == null) {
                                                        f6 = f6.g(String.valueOf(obj9));
                                                        break;
                                                    } else {
                                                        f6 = f6.h(String.valueOf(obj9), str5);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 1108304954:
                                                if (str2.equals("endBefore")) {
                                                    Object obj10 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                                    String str6 = (String) map.get("key");
                                                    if (obj10 instanceof Boolean) {
                                                        if (str6 == null) {
                                                            f6 = f6.q(((Boolean) obj10).booleanValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.p(str6, ((Boolean) obj10).booleanValue());
                                                            break;
                                                        }
                                                    } else if (obj10 instanceof Number) {
                                                        if (str6 == null) {
                                                            f6 = f6.l(((Number) obj10).doubleValue());
                                                            break;
                                                        } else {
                                                            f6 = f6.m(((Number) obj10).doubleValue(), str6);
                                                            break;
                                                        }
                                                    } else if (str6 == null) {
                                                        f6 = f6.n(String.valueOf(obj10));
                                                        break;
                                                    } else {
                                                        f6 = f6.o(String.valueOf(obj10), str6);
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                        }
                                    }
                                } else if (hashCode != -1207110587) {
                                    if (hashCode == 102976443 && str.equals("limit")) {
                                        Object obj11 = map.get("name");
                                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                                        String str7 = (String) obj11;
                                        if (Intrinsics.areEqual(str7, "limitToFirst")) {
                                            Object obj12 = map.get("limit");
                                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.x(((Number) obj12).intValue());
                                        } else if (Intrinsics.areEqual(str7, "limitToLast")) {
                                            Object obj13 = map.get("limit");
                                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Number");
                                            f6 = f6.y(((Number) obj13).intValue());
                                        }
                                    }
                                } else if (str.equals("orderBy")) {
                                    Object obj14 = map.get("name");
                                    Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                                    String str8 = (String) obj14;
                                    switch (str8.hashCode()) {
                                        case -626148087:
                                            if (str8.equals("orderByPriority")) {
                                                f6 = f6.B();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 729747418:
                                            if (str8.equals("orderByKey")) {
                                                f6 = f6.A();
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1200288727:
                                            if (str8.equals("orderByChild")) {
                                                Object obj15 = map.get("path");
                                                Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                                                f6 = f6.z((String) obj15);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 1217630252:
                                            if (str8.equals("orderByValue")) {
                                                f6 = f6.C();
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                            }
                            String str9 = "firebase_database_query_" + System.currentTimeMillis() + "_" + qVar.b().hashCode();
                            Sh.f fVar2 = mVar.f19972c;
                            if (fVar2 == null) {
                                Intrinsics.k("messenger");
                                throw null;
                            }
                            Sh.j jVar = new Sh.j(fVar2, str9);
                            f fVar3 = new f(f6, new W2.o(12, jVar));
                            jVar.a(fVar3);
                            mVar.f19970a.put(jVar, fVar3);
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(str9)));
                            return;
                        } catch (Exception e10) {
                            Result.Companion companion = Result.INSTANCE;
                            cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e10))));
                            return;
                        }
                    case 1:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list2 = (List) obj2;
                        Object obj16 = list2.get(0);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        b bVar2 = (b) obj16;
                        Object obj17 = list2.get(1);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.TransactionRequest");
                        s sVar = (s) obj17;
                        Xh.c cVar2 = new Xh.c(j10, 18);
                        try {
                            Yd.f f10 = m.b(bVar2).f(sVar.a());
                            mVar.f19974e.put(Long.valueOf(sVar.b()), sVar);
                            f10.Z(new l(mVar, sVar, cVar2));
                            return;
                        } catch (Exception e11) {
                            if (e11 instanceof p) {
                                Q7 = (p) e11;
                            } else {
                                int i14 = p.f19980c;
                                String message = e11.getMessage();
                                if (message == null) {
                                    message = "Unknown transaction error";
                                }
                                Q7 = jc.g.Q(message);
                            }
                            Result.Companion companion2 = Result.INSTANCE;
                            cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new o("firebase_database", Q7.getMessage(), Q7.getF19982b())))));
                            return;
                        }
                    default:
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list3 = (List) obj2;
                        Object obj18 = list3.get(0);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonFirebaseApp");
                        Object obj19 = list3.get(1);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Long");
                        Long l10 = (Long) obj19;
                        Xh.c cVar3 = new Xh.c(j10, i132);
                        try {
                            Map map2 = (Map) mVar.f19975f.get(l10);
                            if (map2 != null) {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(map2)));
                            } else {
                                cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(y.q(new Pair("committed", Boolean.FALSE), new Pair("snapshot", z.m(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, null)))))));
                            }
                            return;
                        } catch (Exception e12) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e12))));
                            return;
                        }
                }
            }
        });
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.queryKeepSynced", j.a(), obj, i10).q(new Pa.d(this, 10));
        new X(fVar, "dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseHostApi.queryGet", j.a(), obj, i10).q(new Pa.d(this, 11));
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f19971b;
        if (methodChannel == null) {
            Intrinsics.k("methodChannel");
            throw null;
        }
        methodChannel.b(null);
        a();
    }
}
