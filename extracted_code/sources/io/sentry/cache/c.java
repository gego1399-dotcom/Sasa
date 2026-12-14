package io.sentry.cache;

import Na.M;
import androidx.room.I;
import io.sentry.Hint;
import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c extends a implements IEnvelopeCache {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f49021j = 0;

    /* renamed from: f, reason: collision with root package name */
    public final CountDownLatch f49022f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakHashMap f49023g;

    /* renamed from: h, reason: collision with root package name */
    public final AutoClosableReentrantLock f49024h;

    /* renamed from: i, reason: collision with root package name */
    public final AutoClosableReentrantLock f49025i;

    public c(SentryOptions sentryOptions, String str, int i10) {
        super(sentryOptions, str, i10);
        this.f49023g = new WeakHashMap();
        this.f49024h = new AutoClosableReentrantLock();
        this.f49025i = new AutoClosableReentrantLock();
        this.f49022f = new CountDownLatch(1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        SentryOptions sentryOptions = this.f49016a;
        File[] r5 = r();
        ArrayList arrayList = new ArrayList(r5.length);
        for (File file : r5) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(((ISerializer) this.f49017b.a()).a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e10) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Error while reading cached envelope from file " + file.getAbsolutePath(), e10);
            }
        }
        return arrayList.iterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void k(SentryEnvelope sentryEnvelope) {
        io.sentry.util.a.p(sentryEnvelope, "Envelope is required.");
        File s6 = s(sentryEnvelope);
        boolean delete = s6.delete();
        SentryOptions sentryOptions = this.f49016a;
        if (delete) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Discarding envelope from cache: %s", s6.getAbsolutePath());
        } else {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Envelope was not cached or could not be deleted: %s", s6.getAbsolutePath());
        }
    }

    public void o0(SentryEnvelope sentryEnvelope, Hint hint) {
        w(sentryEnvelope, hint);
    }

    public final File[] r() {
        Wd.a aVar = this.f49018c;
        File file = aVar.f17976a;
        if (file.isDirectory() && file.canWrite() && file.canRead()) {
            File[] listFiles = aVar.f17976a.listFiles(new M(7));
            if (listFiles != null) {
                return listFiles;
            }
        } else {
            this.f49016a.getLogger().n(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", file.getAbsolutePath());
        }
        return new File[0];
    }

    public final File s(SentryEnvelope sentryEnvelope) {
        String str;
        WeakHashMap weakHashMap = this.f49023g;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49024h;
        autoClosableReentrantLock.a();
        try {
            if (weakHashMap.containsKey(sentryEnvelope)) {
                str = (String) weakHashMap.get(sentryEnvelope);
            } else {
                String concat = I.e1().concat(".envelope");
                weakHashMap.put(sentryEnvelope, concat);
                str = concat;
            }
            File file = new File(this.f49018c.f17976a, str);
            autoClosableReentrantLock.close();
            return file;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void t(File file, File file2) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49025i;
        autoClosableReentrantLock.a();
        try {
            if (!file.exists()) {
                autoClosableReentrantLock.close();
                return;
            }
            boolean exists = file2.exists();
            SentryOptions sentryOptions = this.f49016a;
            if (exists) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Previous session file already exists, deleting it.", new Object[0]);
                if (!file2.delete()) {
                    sentryOptions.getLogger().n(SentryLevel.WARNING, "Unable to delete previous session file: %s", file2);
                }
            }
            sentryOptions.getLogger().n(SentryLevel.INFO, "Moving current session to previous session.", new Object[0]);
            try {
                if (!file.renameTo(file2)) {
                    sentryOptions.getLogger().n(SentryLevel.WARNING, "Unable to move current session to previous session.", new Object[0]);
                }
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "Error moving current session to previous session.", th2);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public boolean t0(SentryEnvelope sentryEnvelope, Hint hint) {
        return w(sentryEnvelope, hint);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x021a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x023f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(io.sentry.SentryEnvelope r28, io.sentry.Hint r29) {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.cache.c.w(io.sentry.SentryEnvelope, io.sentry.Hint):boolean");
    }

    public final boolean x() {
        SentryOptions sentryOptions = this.f49016a;
        try {
            return this.f49022f.await(sentryOptions.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    public final void y(File file, Session session) {
        String str = session.f47983e;
        SentryOptions sentryOptions = this.f49016a;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, a.f49015e));
                try {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", str);
                    ((ISerializer) this.f49017b.a()).b(session, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Error writing Session to offline storage: %s", str);
        }
    }
}
