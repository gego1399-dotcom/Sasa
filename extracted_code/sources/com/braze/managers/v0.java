package com.braze.managers;

import B.I;
import Rh.C;
import Rj.InterfaceC0848d;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.q1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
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
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f24778a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24779b;

    /* renamed from: c, reason: collision with root package name */
    public final q1 f24780c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.Map] */
    public v0(Context context, String apiKey) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f24778a = reentrantLock;
        ArrayList arrayList = new ArrayList();
        this.f24779b = arrayList;
        q1 q1Var = new q1(context, apiKey);
        this.f24780c = q1Var;
        reentrantLock.lock();
        try {
            arrayList.clear();
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.l0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object readData = q1Var.readData(dataStoreKey, "");
                    Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) readData;
                    if (StringsKt.G1(str)) {
                        linkedHashMap = new LinkedHashMap();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        boolean G1 = StringsKt.G1(str);
                        kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                        if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                            try {
                                kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                                InterfaceC0848d b7 = xVar.b(Long.class);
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
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) s0.f24769a, 6, (Object) null);
                                    }
                                    q10 = q5;
                                }
                                Object a2 = AbstractC5236d.f57785d.a(str, q10);
                                Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                                tVar = (Map) a2;
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.g(str), 4, (Object) null);
                            }
                        }
                        linkedHashMap = A.c(kotlin.collections.y.A(tVar));
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.m0(dataStoreKey), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                this.f24779b.add(new com.braze.models.push.a((String) entry.getKey(), ((Number) entry.getValue()).longValue()));
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(List list) {
        return "Re-adding PDEs to storage: " + list;
    }

    public final void b(ArrayList events) {
        Intrinsics.d(events, "events");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.e(1, events), 7, (Object) null);
        ReentrantLock reentrantLock = this.f24778a;
        reentrantLock.lock();
        try {
            this.f24779b.addAll(events);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0190 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #5 {all -> 0x004c, blocks: (B:6:0x0020, B:8:0x0030, B:9:0x017d, B:11:0x0190, B:12:0x01f7, B:18:0x01ad, B:20:0x01af, B:21:0x01d6, B:26:0x01c5, B:29:0x01dd, B:31:0x004f, B:33:0x0063, B:34:0x006f, B:37:0x007b, B:40:0x008d, B:42:0x00a1, B:43:0x011f, B:44:0x00b0, B:46:0x00bc, B:48:0x00c7, B:50:0x00d3, B:51:0x00dd, B:53:0x00e9, B:54:0x00f3, B:56:0x00ff, B:57:0x0109, B:59:0x0115, B:60:0x012f, B:63:0x0138, B:68:0x0140, B:71:0x0155, B:74:0x015e), top: B:5:0x0020, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.v0.a(java.lang.String):void");
    }

    public static final String b(String str) {
        return C.p("Adding push campaign to storage with uid ", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.Map] */
    public final void a(ArrayList events) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str;
        Intrinsics.d(events, "events");
        ReentrantLock reentrantLock = this.f24778a;
        reentrantLock.lock();
        try {
            q1 q1Var = this.f24780c;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.l0(dataStoreKey), 12, (Object) null);
                linkedHashMap = new LinkedHashMap();
            } else {
                try {
                    Object readData = q1Var.readData(dataStoreKey, "");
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
                                InterfaceC0848d b7 = xVar.b(Long.class);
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
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) u0.f24775a, 6, (Object) null);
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
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.m0(dataStoreKey), 8, (Object) null);
                    linkedHashMap = new LinkedHashMap();
                }
            }
            Map map = linkedHashMap;
            Iterator it = events.iterator();
            while (it.hasNext()) {
                com.braze.models.push.a aVar = (com.braze.models.push.a) it.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(20, aVar), 7, (Object) null);
                map.remove(aVar.f());
            }
            q1 q1Var2 = this.f24780c;
            DataStoreKey dataStoreKey2 = DataStoreKey.PUSH_DELIVERY_EVENTS;
            if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.r0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        C5235c c5235c = AbstractC5236d.f57785d;
                        c5235c.getClass();
                        str = c5235c.b(map, new Q(wl.y0.f57262a, V.f57177a));
                    } catch (Exception e12) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                        str = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
                    }
                    q1Var2.writeData(dataStoreKey2, str);
                } catch (Exception e13) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new com.braze.storage.s0(dataStoreKey2), 8, (Object) null);
                }
            }
            this.f24779b.removeAll(events);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(com.braze.models.push.a aVar) {
        return C.p("Clearing PDE from storage with uid ", aVar.f());
    }
}
