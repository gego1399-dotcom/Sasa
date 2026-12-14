package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.firebase.messaging.C2637g;
import io.sentry.Attachment;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/* loaded from: classes4.dex */
public final class H0 implements K {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48171a;

    /* renamed from: b, reason: collision with root package name */
    public final R6.p f48172b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f48173c;

    public H0(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f48171a = sentryAndroidOptions;
        this.f48172b = new R6.p(sentryAndroidOptions);
        this.f48173c = context;
    }

    @Override // io.sentry.android.core.K
    public final Long a() {
        return io.sentry.android.core.cache.b.z(this.f48171a, "last_tombstone_report", "Tombstone");
    }

    @Override // io.sentry.android.core.K
    public final String b() {
        return "Tombstone";
    }

    @Override // io.sentry.android.core.K
    public final boolean c() {
        return this.f48171a.isReportHistoricalTombstones();
    }

    @Override // io.sentry.android.core.K
    public final C2637g d(ApplicationExitInfo applicationExitInfo, boolean z5) {
        SentryAndroidOptions sentryAndroidOptions = this.f48171a;
        try {
            boolean isAttachRawTombstone = sentryAndroidOptions.isAttachRawTombstone();
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "No tombstone InputStream available for ApplicationExitInfo from %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())));
                    if (traceInputStream == null) {
                        return null;
                    }
                    traceInputStream.close();
                    return null;
                }
                byte[] G5 = isAttachRawTombstone ? Rj.J.G(traceInputStream) : null;
                io.sentry.android.core.internal.tombstone.c cVar = new io.sentry.android.core.internal.tombstone.c(isAttachRawTombstone ? new ByteArrayInputStream(G5) : traceInputStream, sentryAndroidOptions.getInAppIncludes(), sentryAndroidOptions.getInAppExcludes(), this.f48173c.getApplicationInfo().nativeLibraryDir);
                try {
                    SentryEvent a2 = cVar.a();
                    cVar.close();
                    traceInputStream.close();
                    long timestamp = applicationExitInfo.getTimestamp();
                    a2.setTimestamp(new Date(timestamp));
                    G0 g02 = new G0(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp, z5);
                    Hint e10 = io.sentry.util.a.e(g02);
                    if (G5 != null) {
                        e10.setTombstone(new Attachment(G5, "tombstone.pb", "application/x-protobuf"));
                    }
                    try {
                        SentryEvent f6 = f(timestamp, a2, e10);
                        if (f6 != null) {
                            a2 = f6;
                        }
                    } catch (Throwable th2) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Failed to merge native event with tombstone, continuing without merge: %s", th2.getMessage());
                    }
                    return new C2637g(a2, e10, g02, 8);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Failed to parse tombstone from %s: %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())), th3.getMessage());
            return null;
        }
    }

    @Override // io.sentry.android.core.K
    public final int e() {
        return 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x0125, code lost:
    
        r12.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0294 A[EDGE_INSN: B:122:0x0294->B:17:0x0294 BREAK  A[LOOP:0: B:5:0x01bb->B:121:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x01c1  */
    /* JADX WARN: Type inference failed for: r5v14, types: [dc.i0] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.SentryEvent f(long r22, io.sentry.SentryEvent r24, io.sentry.Hint r25) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.H0.f(long, io.sentry.SentryEvent, io.sentry.Hint):io.sentry.SentryEvent");
    }
}
