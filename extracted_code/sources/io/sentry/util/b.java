package io.sentry.util;

import com.google.firebase.messaging.ServiceStarter;
import io.sentry.ILogger;
import io.sentry.ISerializer;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class b {
    public static boolean a(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        ISerializer serializer = sentryOptions.getSerializer();
        ILogger logger = sentryOptions.getLogger();
        Charset charset = e.f49596a;
        long j10 = 0;
        if (sentryEvent != null) {
            try {
                d dVar = new d();
                serializer.b(sentryEvent, dVar);
                j10 = dVar.f49595a;
            } catch (Throwable th2) {
                logger.j(SentryLevel.ERROR, "Could not calculate size of serializable", th2);
            }
        }
        return j10 <= SentryOptions.MAX_EVENT_SIZE_BYTES;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:2:0x0000, B:7:0x0007, B:9:0x000e, B:12:0x0049, B:14:0x004f, B:16:0x0055, B:17:0x006c, B:21:0x0073, B:23:0x007c, B:31:0x003a, B:26:0x002e), top: B:1:0x0000, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.SentryEvent b(io.sentry.SentryEvent r6, io.sentry.Hint r7, io.sentry.SentryOptions r8) {
        /*
            boolean r0 = r8.isEnableEventSizeLimiting()     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L7
            goto Ld
        L7:
            boolean r0 = a(r6, r8)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto Le
        Ld:
            return r6
        Le:
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L46
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.INFO     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "Event %s exceeds %d bytes limit. Reducing size by dropping fields."
            io.sentry.protocol.SentryId r3 = r6.getEventId()     // Catch: java.lang.Throwable -> L46
            r4 = 1048576(0x100000, double:5.180654E-318)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L46
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.lang.Throwable -> L46
            r0.n(r1, r2, r3)     // Catch: java.lang.Throwable -> L46
            io.sentry.SentryOptions$OnOversizedEventCallback r0 = r8.getOnOversizedEvent()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L48
            io.sentry.SentryEvent r7 = r0.execute(r6, r7)     // Catch: java.lang.Throwable -> L39
            boolean r0 = a(r7, r8)     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L49
            return r7
        L39:
            r7 = move-exception
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L46
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "The onOversizedEvent callback threw an exception. It will be ignored and automatic reduction will continue."
            r0.j(r1, r2, r7)     // Catch: java.lang.Throwable -> L46
            goto L48
        L46:
            r7 = move-exception
            goto L90
        L48:
            r7 = r6
        L49:
            java.util.List r0 = r7.getBreadcrumbs()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L6c
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L6c
            r0 = 0
            r7.setBreadcrumbs(r0)     // Catch: java.lang.Throwable -> L46
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L46
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.DEBUG     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "Removed breadcrumbs to reduce size of event %s"
            io.sentry.protocol.SentryId r3 = r7.getEventId()     // Catch: java.lang.Throwable -> L46
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L46
            r0.n(r1, r2, r3)     // Catch: java.lang.Throwable -> L46
        L6c:
            boolean r0 = a(r7, r8)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L73
            goto L8f
        L73:
            c(r7, r8)     // Catch: java.lang.Throwable -> L46
            boolean r0 = a(r7, r8)     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L8f
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L46
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.WARNING     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server."
            io.sentry.protocol.SentryId r3 = r6.getEventId()     // Catch: java.lang.Throwable -> L46
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L46
            r0.n(r1, r2, r3)     // Catch: java.lang.Throwable -> L46
        L8f:
            return r7
        L90:
            io.sentry.ILogger r8 = r8.getLogger()
            io.sentry.SentryLevel r0 = io.sentry.SentryLevel.ERROR
            java.lang.String r1 = "An error occurred while limiting event size. Event will be sent as-is."
            r8.j(r0, r1, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.util.b.b(io.sentry.SentryEvent, io.sentry.Hint, io.sentry.SentryOptions):io.sentry.SentryEvent");
    }

    public static void c(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        List<SentryException> exceptions = sentryEvent.getExceptions();
        if (exceptions != null) {
            Iterator<SentryException> it = exceptions.iterator();
            while (it.hasNext()) {
                t tVar = it.next().f49275e;
                if (tVar != null) {
                    d(tVar, sentryEvent, sentryOptions, "Truncated exception stack frames of event %s");
                }
            }
        }
        List<u> threads = sentryEvent.getThreads();
        if (threads != null) {
            Iterator<u> it2 = threads.iterator();
            while (it2.hasNext()) {
                t tVar2 = it2.next().f49450i;
                if (tVar2 != null) {
                    d(tVar2, sentryEvent, sentryOptions, "Truncated thread stack frames for event %s");
                }
            }
        }
    }

    public static void d(t tVar, SentryEvent sentryEvent, SentryOptions sentryOptions, String str) {
        List list = tVar.f49437a;
        if (list == null || list.size() <= 500) {
            return;
        }
        ArrayList arrayList = new ArrayList(ServiceStarter.ERROR_UNKNOWN);
        arrayList.addAll(list.subList(0, 250));
        arrayList.addAll(list.subList(list.size() - 250, list.size()));
        tVar.f49437a = arrayList;
        sentryOptions.getLogger().n(SentryLevel.DEBUG, str, sentryEvent.getEventId());
    }
}
