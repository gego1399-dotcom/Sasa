package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.Session;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* renamed from: io.sentry.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC3888u0 implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f49581c = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f49582a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f49583b;

    public RunnableC3888u0(IScopes iScopes, SentryOptions sentryOptions) {
        this.f49582a = sentryOptions;
        this.f49583b = iScopes;
    }

    public final Date a(File file) {
        SentryOptions sentryOptions = this.f49582a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f49581c));
            try {
                String readLine = bufferedReader.readLine();
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", readLine);
                Date z5 = Vb.c.z(readLine);
                bufferedReader.close();
                return z5;
            } finally {
            }
        } catch (IOException e10) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error reading the crash marker file.", e10);
            return null;
        } catch (IllegalArgumentException e11) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, e11, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SentryOptions sentryOptions = this.f49582a;
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof io.sentry.cache.c) && !((io.sentry.cache.c) envelopeDiskCache).x()) {
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        int i10 = io.sentry.cache.c.f49021j;
        File file = new File(cacheDirPath, "previous_session.json");
        ISerializer serializer = sentryOptions.getSerializer();
        if (file.exists()) {
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f49581c));
                try {
                    Session session = (Session) serializer.d(bufferedReader, Session.class);
                    if (session == null) {
                        sentryOptions.getLogger().n(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        File file2 = new File(sentryOptions.getCacheDirPath(), ".sentry-native/last_crash");
                        Session.State state = session.f47985g;
                        Session.State state2 = Session.State.Crashed;
                        if (state == state2) {
                            M0 m02 = M0.f47856d;
                            AutoClosableReentrantLock autoClosableReentrantLock = m02.f47859c;
                            autoClosableReentrantLock.a();
                            try {
                                m02.f47857a = false;
                                m02.f47858b = null;
                                autoClosableReentrantLock.close();
                                m02.a(true);
                            } finally {
                            }
                        } else if (file2.exists()) {
                            sentryOptions.getLogger().n(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date a2 = a(file2);
                            session.c(state2, null, true, null);
                            session.b(a2);
                        } else if (session.n == null) {
                            session.b(new Date());
                        }
                        if (file2.exists() && !file2.delete()) {
                            sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file2.getAbsolutePath());
                        }
                        this.f49583b.captureEnvelope(new SentryEnvelope(null, sentryOptions.getSdkVersion(), V0.e(serializer, session)));
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Error processing previous session.", th2);
            }
            if (file.delete()) {
                return;
            }
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
