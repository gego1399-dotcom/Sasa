package com.braze.storage;

import Rj.InterfaceC0848d;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import wl.C5132E;
import wl.C5152h;
import wl.C5174x;
import wl.N;
import wl.Q;
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class q2 {

    /* renamed from: a, reason: collision with root package name */
    public final m2 f25261a;

    public q2(Context context, String userId, String apiKey) {
        Intrinsics.d(context, "context");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(apiKey, "apiKey");
        this.f25261a = new m2(context, userId, apiKey);
    }

    public static final String a() {
        return "No stored open session in storage.";
    }

    public static final String b() {
        return "Could not create new mutable session for open session.";
    }

    public static final String d() {
        return "Failed to set end time to now for session json data";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.Map] */
    public final com.braze.models.p c() {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str = "";
        m2 m2Var = this.f25261a;
        DataStoreKey dataStoreKey = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (!m2Var.contains(dataStoreKey)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.l(3), 7, (Object) null);
            return null;
        }
        try {
            String readString = this.f25261a.readString(dataStoreKey, "");
            m2 m2Var2 = this.f25261a;
            DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new l0(dataStoreKey2), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object readData = m2Var2.readData(dataStoreKey2, "");
                    Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) readData;
                    if (StringsKt.G1(str2)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        boolean G1 = StringsKt.G1(str2);
                        kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                        if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str2).toString(), "null")) {
                            try {
                                kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                                InterfaceC0848d b7 = xVar.b(String.class);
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
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) o2.f25236a, 6, (Object) null);
                                    }
                                    q10 = q5;
                                }
                                Object a2 = AbstractC5236d.f57785d.a(str2, q10);
                                Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                                tVar = (Map) a2;
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.g(str2), 4, (Object) null);
                            }
                        }
                        linkedHashMap = A.c(kotlin.collections.y.A(tVar));
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new m0(dataStoreKey2), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            String str3 = (String) linkedHashMap.get(readString);
            if (str3 != null) {
                str = str3;
            }
            return new com.braze.models.p(new JSONObject(str));
        } catch (JSONException e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new b6.l(4), 4, (Object) null);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Map] */
    public final void a(com.braze.models.p session) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str;
        Intrinsics.d(session, "session");
        String qVar = session.f().toString();
        JSONObject jsonKey = session.getJsonKey();
        a(jsonKey);
        m2 m2Var = this.f25261a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new l0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object readData = m2Var.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) readData;
                if (StringsKt.G1(str2)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    boolean G1 = StringsKt.G1(str2);
                    kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                    if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str2).toString(), "null")) {
                        try {
                            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                            InterfaceC0848d b7 = xVar.b(String.class);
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) p2.f25249a, 6, (Object) null);
                                }
                                q10 = q5;
                            }
                            Object a2 = AbstractC5236d.f57785d.a(str2, q10);
                            Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                            tVar = (Map) a2;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.g(str2), 4, (Object) null);
                        }
                    }
                    linkedHashMap = A.c(kotlin.collections.y.A(tVar));
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new m0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        LinkedHashMap A9 = kotlin.collections.y.A(linkedHashMap);
        A9.put(qVar, jsonKey.toString());
        m2 m2Var2 = this.f25261a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    wl.y0 y0Var2 = wl.y0.f57262a;
                    str = c5235c.b(A9, new Q(y0Var2, y0Var2));
                } catch (Exception e12) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = "{}";
                }
                m2Var2.writeData(dataStoreKey2, str);
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new s0(dataStoreKey2), 8, (Object) null);
            }
        }
        if (!session.h()) {
            this.f25261a.writeData(DataStoreKey.CURRENT_OPEN_SESSION_ID, qVar);
            return;
        }
        m2 m2Var3 = this.f25261a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (Intrinsics.areEqual(m2Var3.readString(dataStoreKey3, ""), qVar)) {
            this.f25261a.clearData(dataStoreKey3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Map] */
    public final void a(String sessionId) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str;
        Intrinsics.d(sessionId, "sessionId");
        m2 m2Var = this.f25261a;
        DataStoreKey dataStoreKey = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new l0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object readData = m2Var.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) readData;
                if (StringsKt.G1(str2)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    boolean G1 = StringsKt.G1(str2);
                    kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                    if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str2).toString(), "null")) {
                        try {
                            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                            InterfaceC0848d b7 = xVar.b(String.class);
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) n2.f25229a, 6, (Object) null);
                                }
                                q10 = q5;
                            }
                            Object a2 = AbstractC5236d.f57785d.a(str2, q10);
                            Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                            tVar = (Map) a2;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.g(str2), 4, (Object) null);
                        }
                    }
                    linkedHashMap = A.c(kotlin.collections.y.A(tVar));
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new m0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        LinkedHashMap A9 = kotlin.collections.y.A(linkedHashMap);
        A9.remove(sessionId);
        m2 m2Var2 = this.f25261a;
        DataStoreKey dataStoreKey2 = DataStoreKey.SESSION_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey2), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    wl.y0 y0Var2 = wl.y0.f57262a;
                    str = c5235c.b(A9, new Q(y0Var2, y0Var2));
                } catch (Exception e12) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = "{}";
                }
                m2Var2.writeData(dataStoreKey2, str);
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new s0(dataStoreKey2), 8, (Object) null);
            }
        }
        m2 m2Var3 = this.f25261a;
        DataStoreKey dataStoreKey3 = DataStoreKey.CURRENT_OPEN_SESSION_ID;
        if (Intrinsics.areEqual(sessionId, m2Var3.readString(dataStoreKey3, null))) {
            this.f25261a.clearData(dataStoreKey3);
        }
    }

    public final void a(JSONObject jsonObject) {
        Intrinsics.d(jsonObject, "jsonObject");
        if (jsonObject.has("end_time")) {
            return;
        }
        try {
            jsonObject.put("end_time", DateTimeUtils.nowInSecondsPrecise());
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.n(2), 4, (Object) null);
        }
    }
}
