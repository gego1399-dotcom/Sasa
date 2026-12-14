package com.braze.storage;

import A.B;
import Rj.InterfaceC0848d;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import wl.C5132E;
import wl.C5152h;
import wl.C5174x;
import wl.N;
import wl.Q;
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f25287b = TimeUnit.DAYS.toSeconds(45);

    /* renamed from: a, reason: collision with root package name */
    public final t1 f25288a;

    public v1(Context context, String str, String str2) {
        Intrinsics.d(context, "context");
        this.f25288a = new t1(context, str2, str);
        b();
    }

    public static final String b(String str) {
        return B.m("Push dedupe id ", str, " has already been seen. Returning false.");
    }

    public static final String c() {
        return "Push dedupe id is blank. Returning true.";
    }

    public final boolean a(String pushId) {
        String str;
        Intrinsics.d(pushId, "pushId");
        if (StringsKt.G1(pushId)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(8), 7, (Object) null);
            return true;
        }
        if (a().containsKey(pushId)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(pushId, 10), 7, (Object) null);
            return false;
        }
        b();
        LinkedHashMap A9 = kotlin.collections.y.A(a());
        A9.put(pushId, Long.valueOf(DateTimeUtils.nowInSeconds()));
        t1 t1Var = this.f25288a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey), 12, (Object) null);
            return true;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(A9, new Q(wl.y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            t1Var.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new s0(dataStoreKey), 8, (Object) null);
        }
        return true;
    }

    public final void b() {
        String str;
        long nowInSeconds = DateTimeUtils.nowInSeconds() - f25287b;
        LinkedHashMap A9 = kotlin.collections.y.A(a());
        Iterator it = A9.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((Number) entry.getValue()).longValue() < nowInSeconds) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new H5.d(entry, nowInSeconds), 6, (Object) null);
                it.remove();
            }
        }
        t1 t1Var = this.f25288a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(A9, new Q(wl.y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            t1Var.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new s0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(Map.Entry entry, long j10) {
        return "Evicting push id key " + entry.getKey() + " based on cutoff: " + j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.Map] */
    public final Map a() {
        DataStoreUtils dataStoreUtils;
        Exception exc;
        kotlin.jvm.internal.x xVar;
        InterfaceC0848d b7;
        Q q5;
        Q q10;
        t1 t1Var = this.f25288a;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_ID_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new l0(dataStoreKey), 12, (Object) null);
            return new LinkedHashMap();
        }
        try {
            Object readData = t1Var.readData(dataStoreKey, "");
            Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
            String str = (String) readData;
            if (StringsKt.G1(str)) {
                return new LinkedHashMap();
            }
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            boolean G1 = StringsKt.G1(str);
            kotlin.collections.t tVar = kotlin.collections.t.f50853a;
            if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                try {
                    xVar = kotlin.jvm.internal.w.f50902a;
                    b7 = xVar.b(Long.class);
                } catch (Exception e10) {
                    e = e10;
                    dataStoreUtils = dataStoreUtils2;
                }
                try {
                    if (Intrinsics.areEqual(b7, xVar.b(String.class))) {
                        wl.y0 y0Var = wl.y0.f57262a;
                        q10 = new Q(y0Var, y0Var);
                    } else {
                        if (Intrinsics.areEqual(b7, xVar.b(Long.TYPE))) {
                            q5 = new Q(wl.y0.f57262a, V.f57177a);
                        } else if (Intrinsics.areEqual(b7, xVar.b(Boolean.TYPE))) {
                            q5 = new Q(wl.y0.f57262a, C5152h.f57205a);
                        } else if (Intrinsics.areEqual(b7, xVar.b(Integer.TYPE))) {
                            q5 = new Q(wl.y0.f57262a, N.f57167a);
                        } else if (Intrinsics.areEqual(b7, xVar.b(Double.TYPE))) {
                            q5 = new Q(wl.y0.f57262a, C5174x.f57256a);
                        } else if (Intrinsics.areEqual(b7, xVar.b(Float.TYPE))) {
                            q5 = new Q(wl.y0.f57262a, C5132E.f57142a);
                        } else {
                            dataStoreUtils = dataStoreUtils2;
                            try {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) u1.f25284a, 6, (Object) null);
                            } catch (Exception e11) {
                                e = e11;
                                exc = e;
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) exc, false, (Function0) new com.braze.support.g(str), 4, (Object) null);
                                return A.c(kotlin.collections.y.A(tVar));
                            }
                        }
                        q10 = q5;
                    }
                    Object a2 = AbstractC5236d.f57785d.a(str, q10);
                    Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                    tVar = (Map) a2;
                } catch (Exception e12) {
                    exc = e12;
                    dataStoreUtils = dataStoreUtils2;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) exc, false, (Function0) new com.braze.support.g(str), 4, (Object) null);
                    return A.c(kotlin.collections.y.A(tVar));
                }
            }
            return A.c(kotlin.collections.y.A(tVar));
        } catch (Exception e13) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new m0(dataStoreKey), 8, (Object) null);
            return new LinkedHashMap();
        }
    }
}
