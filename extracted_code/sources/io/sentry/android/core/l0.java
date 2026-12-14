package io.sentry.android.core;

import io.sentry.B1;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SpanId;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class l0 implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final Ud.c f48568a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f48569b;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f48570c = new AutoClosableReentrantLock();

    public l0(SentryAndroidOptions sentryAndroidOptions, Ud.c cVar) {
        this.f48569b = sentryAndroidOptions;
        this.f48568a = cVar;
    }

    public static void d(io.sentry.android.core.performance.h hVar, SentryTransaction sentryTransaction) {
        SpanId spanId;
        if (hVar.f48602a != io.sentry.android.core.performance.g.COLD) {
            return;
        }
        Contexts contexts = sentryTransaction.getContexts();
        ArrayList arrayList = sentryTransaction.f49281d;
        z1 j10 = contexts.j();
        if (j10 == null) {
            return;
        }
        SentryId sentryId = j10.f49704a;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                spanId = null;
                break;
            }
            io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
            if (qVar.f49411f.contentEquals("app.start.cold")) {
                spanId = qVar.f49409d;
                break;
            }
        }
        if (spanId == null && "app.start".equals(j10.f49708e)) {
            spanId = j10.f49705b;
        }
        boolean equals = "app.start".equals(j10.f49708e);
        TimeSpan timeSpan = new TimeSpan();
        TimeSpan timeSpan2 = hVar.f48605d;
        long j11 = timeSpan2.f48585b;
        long j12 = timeSpan2.f48586c;
        long j13 = io.sentry.android.core.performance.h.f48600y;
        timeSpan.f48584a = "Process Initialization";
        timeSpan.f48585b = j11;
        timeSpan.f48586c = j12;
        timeSpan.f48587d = j13;
        if (timeSpan.e() && Math.abs(timeSpan.a()) <= 10000) {
            arrayList.add(h(timeSpan, spanId, sentryId, "process.load", equals));
        }
        ArrayList arrayList2 = new ArrayList(hVar.f48608g.values());
        Collections.sort(arrayList2);
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(h((TimeSpan) it2.next(), spanId, sentryId, "contentprovider.load", equals));
            }
        }
        TimeSpan timeSpan3 = hVar.f48607f;
        if (timeSpan3.f()) {
            arrayList.add(h(timeSpan3, spanId, sentryId, "application.load", equals));
        }
    }

    public static boolean e(SentryTransaction sentryTransaction) {
        Iterator it = sentryTransaction.f49281d.iterator();
        while (it.hasNext()) {
            io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
            if (qVar.f49411f.contentEquals("app.start.cold") || qVar.f49411f.contentEquals("app.start.warm")) {
                return true;
            }
        }
        z1 j10 = sentryTransaction.getContexts().j();
        return j10 != null && j10.f49708e.equals("app.start");
    }

    public static void f(SentryTransaction sentryTransaction, String str) {
        z1 j10 = sentryTransaction.getContexts().j();
        if (j10 == null) {
            return;
        }
        j10.f49713j.put("app.vitals.start.type", str);
        Object obj = j10.f49713j.get("app.vitals.start.screen");
        Iterator it = sentryTransaction.f49281d.iterator();
        while (it.hasNext()) {
            io.sentry.protocol.q qVar = (io.sentry.protocol.q) it.next();
            Map map = qVar.f49416k;
            if (map == null) {
                map = new ConcurrentHashMap();
                qVar.f49416k = map;
            }
            map.put("app.vitals.start.type", str);
            if (obj != null) {
                map.put("app.vitals.start.screen", obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0039 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(io.sentry.protocol.SentryTransaction r11) {
        /*
            java.util.ArrayList r11 = r11.f49281d
            java.util.Iterator r0 = r11.iterator()
            r1 = 0
            r2 = r1
        L8:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r0.next()
            io.sentry.protocol.q r3 = (io.sentry.protocol.q) r3
            java.lang.String r4 = "ui.load.initial_display"
            java.lang.String r5 = r3.f49411f
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L20
            r1 = r3
            goto L2b
        L20:
            java.lang.String r4 = "ui.load.full_display"
            java.lang.String r5 = r3.f49411f
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2b
            r2 = r3
        L2b:
            if (r1 == 0) goto L8
            if (r2 == 0) goto L8
        L2f:
            if (r1 != 0) goto L35
            if (r2 != 0) goto L35
            goto Lc7
        L35:
            java.util.Iterator r11 = r11.iterator()
        L39:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r11.next()
            io.sentry.protocol.q r0 = (io.sentry.protocol.q) r0
            if (r0 == r1) goto L39
            if (r0 != r2) goto L4a
            goto L39
        L4a:
            java.util.Map r3 = r0.f49416k
            java.lang.Double r4 = r0.f49406a
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L65
            java.lang.String r7 = "thread.name"
            java.lang.Object r3 = r3.get(r7)
            if (r3 == 0) goto L65
            java.lang.String r7 = "main"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L63
            goto L65
        L63:
            r3 = r5
            goto L66
        L65:
            r3 = r6
        L66:
            if (r1 == 0) goto L86
            double r7 = r4.doubleValue()
            java.lang.Double r9 = r1.f49406a
            double r9 = r9.doubleValue()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L86
            java.lang.Double r9 = r1.f49407b
            if (r9 == 0) goto L82
            double r9 = r9.doubleValue()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 > 0) goto L86
        L82:
            if (r3 == 0) goto L86
            r3 = r6
            goto L87
        L86:
            r3 = r5
        L87:
            if (r2 == 0) goto La4
            double r7 = r4.doubleValue()
            java.lang.Double r4 = r2.f49406a
            double r9 = r4.doubleValue()
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 < 0) goto La4
            java.lang.Double r4 = r2.f49407b
            if (r4 == 0) goto La3
            double r9 = r4.doubleValue()
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 > 0) goto La4
        La3:
            r5 = r6
        La4:
            if (r3 != 0) goto La8
            if (r5 == 0) goto L39
        La8:
            java.util.Map r4 = r0.f49416k
            if (r4 != 0) goto Lb3
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            r0.f49416k = r4
        Lb3:
            if (r3 == 0) goto Lbc
            java.lang.String r0 = "ui.contributes_to_ttid"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4.put(r0, r3)
        Lbc:
            if (r5 == 0) goto L39
            java.lang.String r0 = "ui.contributes_to_ttfd"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4.put(r0, r3)
            goto L39
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.l0.g(io.sentry.protocol.SentryTransaction):void");
    }

    public static io.sentry.protocol.q h(TimeSpan timeSpan, SpanId spanId, SentryId sentryId, String str, boolean z5) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("thread.id", Long.valueOf(io.sentry.android.core.internal.util.f.f48522b));
        hashMap.put("thread.name", "main");
        if (!z5) {
            Boolean bool = Boolean.TRUE;
            hashMap.put("ui.contributes_to_ttid", bool);
            hashMap.put("ui.contributes_to_ttfd", bool);
        }
        return new io.sentry.protocol.q(Double.valueOf(timeSpan.f48585b / 1000.0d), Double.valueOf(timeSpan.b() / 1000.0d), sentryId, new SpanId(), spanId, str, timeSpan.f48584a, B1.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), hashMap);
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent b(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d A[Catch: all -> 0x0038, TryCatch #5 {all -> 0x0038, blocks: (B:3:0x000b, B:8:0x0015, B:11:0x0021, B:13:0x002c, B:18:0x0041, B:21:0x004e, B:24:0x0056, B:26:0x005e, B:29:0x006c, B:34:0x0082, B:36:0x0089, B:40:0x0096, B:43:0x00ad, B:45:0x00b3, B:52:0x00ec, B:55:0x0107, B:57:0x010a, B:61:0x0127, B:62:0x0143, B:64:0x014d, B:65:0x0159, B:68:0x0164, B:70:0x0168, B:71:0x016d, B:74:0x0180, B:76:0x018a, B:80:0x019d, B:83:0x01b1, B:85:0x01ab, B:95:0x01bf, B:94:0x01bc, B:108:0x0135, B:107:0x0132, B:110:0x00cd, B:116:0x00a8, B:126:0x00de, B:125:0x00db, B:142:0x0142, B:141:0x013f, B:143:0x0065, B:144:0x0068, B:103:0x012d, B:38:0x0090, B:112:0x009b, B:115:0x00a4, B:78:0x0197, B:84:0x01a2, B:31:0x0079, B:121:0x00d6, B:90:0x01b7, B:60:0x0123, B:137:0x013a), top: B:2:0x000b, inners: #0, #1, #2, #4, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0168 A[Catch: all -> 0x0038, TryCatch #5 {all -> 0x0038, blocks: (B:3:0x000b, B:8:0x0015, B:11:0x0021, B:13:0x002c, B:18:0x0041, B:21:0x004e, B:24:0x0056, B:26:0x005e, B:29:0x006c, B:34:0x0082, B:36:0x0089, B:40:0x0096, B:43:0x00ad, B:45:0x00b3, B:52:0x00ec, B:55:0x0107, B:57:0x010a, B:61:0x0127, B:62:0x0143, B:64:0x014d, B:65:0x0159, B:68:0x0164, B:70:0x0168, B:71:0x016d, B:74:0x0180, B:76:0x018a, B:80:0x019d, B:83:0x01b1, B:85:0x01ab, B:95:0x01bf, B:94:0x01bc, B:108:0x0135, B:107:0x0132, B:110:0x00cd, B:116:0x00a8, B:126:0x00de, B:125:0x00db, B:142:0x0142, B:141:0x013f, B:143:0x0065, B:144:0x0068, B:103:0x012d, B:38:0x0090, B:112:0x009b, B:115:0x00a4, B:78:0x0197, B:84:0x01a2, B:31:0x0079, B:121:0x00d6, B:90:0x01b7, B:60:0x0123, B:137:0x013a), top: B:2:0x000b, inners: #0, #1, #2, #4, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0162  */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.protocol.SentryTransaction c(io.sentry.protocol.SentryTransaction r18, io.sentry.Hint r19) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.l0.c(io.sentry.protocol.SentryTransaction, io.sentry.Hint):io.sentry.protocol.SentryTransaction");
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 9000L;
    }
}
