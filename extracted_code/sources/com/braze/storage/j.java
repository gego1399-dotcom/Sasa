package com.braze.storage;

import A.B;
import B5.C0182h;
import Rh.C;
import Rj.InterfaceC0848d;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final b1 f25200a;

    public j(Context context, String str, String str2) {
        Intrinsics.d(context, "context");
        this.f25200a = new b1(context, str, str2);
    }

    public static final String a(String str, String str2) {
        return B.o("Could not create BrazeEvent from [serialized event string=", str, ", unique identifier=", str2, "] ... Deleting!");
    }

    public static final String c(com.braze.models.k kVar) {
        return C.p("Adding event to storage with uid ", ((com.braze.models.outgoing.event.b) kVar).e());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:62|63|(2:97|98)(3:65|(1:67)(2:82|(1:84)(2:85|(1:87)(2:88|(1:90)(4:91|92|93|(5:95|70|71|72|73)(2:96|78)))))|68)|69|70|71|72|73) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0367 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection b() {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.storage.j.b():java.util.Collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.braze.models.k r23) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.storage.j.a(com.braze.models.k):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Map] */
    public final void a(Set events) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str;
        Intrinsics.d(events, "events");
        b1 b1Var = this.f25200a;
        DataStoreKey dataStoreKey = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new l0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object readData = b1Var.readData(dataStoreKey, "");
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
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) h.f25185a, 6, (Object) null);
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
        Map map = linkedHashMap;
        Iterator it = events.iterator();
        while (it.hasNext()) {
            String e12 = ((com.braze.models.outgoing.event.b) ((com.braze.models.k) it.next())).e();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0182h(e12, 20), 7, (Object) null);
            map.remove(e12);
        }
        b1 b1Var2 = this.f25200a;
        DataStoreKey dataStoreKey2 = DataStoreKey.EVENT_STORAGE_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey2), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                wl.y0 y0Var2 = wl.y0.f57262a;
                str = c5235c.b(map, new Q(y0Var2, y0Var2));
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            b1Var2.writeData(dataStoreKey2, str);
        } catch (Exception e14) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e14, false, (Function0) new s0(dataStoreKey2), 8, (Object) null);
        }
    }

    public static final String a(String str) {
        return C.p("Deleting event from storage with uid ", str);
    }
}
