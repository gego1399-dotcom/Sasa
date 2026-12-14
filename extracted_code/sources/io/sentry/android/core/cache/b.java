package io.sentry.android.core.cache;

import A.B;
import O4.C0649p;
import android.os.SystemClock;
import androidx.appcompat.widget.C1243n0;
import com.huawei.hms.adapter.internal.AvailableCode;
import io.sentry.G1;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.A;
import io.sentry.android.core.G0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.e;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.core.performance.h;
import io.sentry.cache.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: l, reason: collision with root package name */
    public static final List f48338l = Arrays.asList(new a(A.class, "ANR", "last_anr_report", new C1243n0(28)), new a(G0.class, "Tombstone", "last_tombstone_report", new C1243n0(29)));

    /* renamed from: k, reason: collision with root package name */
    public final e f48339k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(io.sentry.android.core.SentryAndroidOptions r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.getCacheDirPath()
            java.lang.String r1 = "cacheDirPath must not be null"
            io.sentry.util.a.p(r0, r1)
            int r1 = r3.getMaxCacheItems()
            r2.<init>(r3, r0, r1)
            io.sentry.android.core.internal.util.e r3 = io.sentry.android.core.internal.util.e.f48520a
            r2.f48339k = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.cache.b.<init>(io.sentry.android.core.SentryAndroidOptions):void");
    }

    public static Long z(SentryOptions sentryOptions, String str, String str2) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        io.sentry.util.a.p(cacheDirPath, "Cache dir path should be set for getting " + str2 + "s reported");
        File file = new File(cacheDirPath, str);
        try {
            String o3 = io.sentry.util.a.o(file);
            if (o3 != null && !o3.equals("null")) {
                return Long.valueOf(Long.parseLong(o3.trim()));
            }
            return null;
        } catch (Throwable th2) {
            if (th2 instanceof FileNotFoundException) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, B.m("Last ", str2, " marker does not exist. %s."), file.getAbsolutePath());
                return null;
            }
            sentryOptions.getLogger().j(SentryLevel.ERROR, B.m("Error reading last ", str2, " marker"), th2);
            return null;
        }
    }

    public final boolean A(SentryEnvelope sentryEnvelope, Hint hint) {
        Long valueOf;
        boolean w6 = w(sentryEnvelope, hint);
        SentryOptions sentryOptions = this.f49016a;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        TimeSpan timeSpan = h.c().f48606e;
        if (G1.class.isInstance(hint.get("sentry:typeCheckHint")) && timeSpan.e()) {
            this.f48339k.getClass();
            long uptimeMillis = SystemClock.uptimeMillis() - timeSpan.f48586c;
            if (uptimeMillis <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.n(sentryLevel, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(uptimeMillis));
                String outboxPath = sentryOptions.getOutboxPath();
                if (outboxPath == null) {
                    sentryOptions.getLogger().n(sentryLevel, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
                } else {
                    File file = new File(outboxPath);
                    if (io.sentry.util.a.d(file)) {
                        try {
                            new File(file, "startup_crash").createNewFile();
                        } catch (Throwable th2) {
                            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", th2);
                        }
                    } else {
                        sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to create outbox dir %s", outboxPath);
                    }
                }
            }
        }
        for (a aVar : f48338l) {
            Class cls = aVar.f48334a;
            C0649p c0649p = new C0649p(aVar, sentryAndroidOptions, this);
            Object obj = hint.get("sentry:typeCheckHint");
            if (cls.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                a aVar2 = (a) c0649p.f11144a;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) c0649p.f11145b;
                b bVar = (b) c0649p.f11146c;
                switch (aVar2.f48337d.f20567a) {
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        valueOf = Long.valueOf(((A) obj).f48069d);
                        break;
                    default:
                        valueOf = Long.valueOf(((G0) obj).f48168d);
                        break;
                }
                ILogger logger2 = sentryAndroidOptions2.getLogger();
                SentryLevel sentryLevel2 = SentryLevel.DEBUG;
                String str = aVar2.f48335b;
                logger2.n(sentryLevel2, "Writing last reported %s marker with timestamp %d", str, valueOf);
                String str2 = aVar2.f48336c;
                SentryOptions sentryOptions2 = bVar.f49016a;
                String cacheDirPath = sentryOptions2.getCacheDirPath();
                if (cacheDirPath == null) {
                    sentryOptions2.getLogger().n(sentryLevel2, B.m("Cache dir path is null, the ", str, " marker will not be written"), new Object[0]);
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, str2));
                        try {
                            fileOutputStream.write(String.valueOf(valueOf).getBytes(io.sentry.cache.a.f49015e));
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        sentryOptions2.getLogger().j(SentryLevel.ERROR, B.m("Error writing the ", str, " marker to the disk"), th5);
                    }
                }
            }
        }
        return w6;
    }

    @Override // io.sentry.cache.c, io.sentry.cache.IEnvelopeCache
    public final void o0(SentryEnvelope sentryEnvelope, Hint hint) {
        A(sentryEnvelope, hint);
    }

    @Override // io.sentry.cache.c, io.sentry.cache.IEnvelopeCache
    public final boolean t0(SentryEnvelope sentryEnvelope, Hint hint) {
        return A(sentryEnvelope, hint);
    }
}
